-- Rename the table
ALTER TABLE public.profiles RENAME TO user_registration;

-- Add email column if it doesn't exist
ALTER TABLE public.user_registration ADD COLUMN IF NOT EXISTS email text;

-- Update the handle_new_user function to target the new table name and include email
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
