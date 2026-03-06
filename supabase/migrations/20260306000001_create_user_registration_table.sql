-- Drop the profiles table if it exists
DROP TABLE IF EXISTS public.profiles CASCADE;

-- Create the user_registration table
CREATE TABLE IF NOT EXISTS public.user_registration (
  id uuid REFERENCES auth.users ON DELETE CASCADE NOT NULL PRIMARY KEY,
  updated_at timestamp with time zone,
  username text UNIQUE,
  first_name text,
  last_name text,
  email text,

  CONSTRAINT username_length CHECK (char_length(username) >= 3)
);

-- Set up Row Level Security (RLS)
ALTER TABLE public.user_registration
  ENABLE ROW LEVEL SECURITY;

-- Create policies for user_registration
DO $$
BEGIN
    IF NOT EXISTS (SELECT 1 FROM pg_policies WHERE policyname = 'Registration profiles are viewable by everyone.' AND tablename = 'user_registration') THEN
        CREATE POLICY "Registration profiles are viewable by everyone." ON public.user_registration FOR SELECT USING (true);
    END IF;
    IF NOT EXISTS (SELECT 1 FROM pg_policies WHERE policyname = 'Users can insert their own registration.' AND tablename = 'user_registration') THEN
        CREATE POLICY "Users can insert their own registration." ON public.user_registration FOR INSERT WITH CHECK ((select auth.uid()) = id);
    END IF;
    IF NOT EXISTS (SELECT 1 FROM pg_policies WHERE policyname = 'Users can update own registration.' AND tablename = 'user_registration') THEN
        CREATE POLICY "Users can update own registration." ON public.user_registration FOR UPDATE USING ((select auth.uid()) = id);
    END IF;
END
$$;

-- Update the handle_new_user trigger function
CREATE OR REPLACE FUNCTION public.handle_new_user()
RETURNS trigger AS $$
BEGIN
  INSERT INTO public.user_registration (id, username, first_name, last_name, email)
  VALUES (
    new.id, 
    new.raw_user_meta_data->>'username', 
    new.raw_user_meta_data->>'first_name', 
    new.raw_user_meta_data->>'last_name',
    new.email
  );
  RETURN new;
END;
$$ LANGUAGE plpgsql SECURITY DEFINER;

-- Re-link the trigger
DROP TRIGGER IF EXISTS on_auth_user_created ON auth.users;
CREATE TRIGGER on_auth_user_created
  AFTER INSERT ON auth.users
  FOR EACH ROW EXECUTE PROCEDURE public.handle_new_user();
