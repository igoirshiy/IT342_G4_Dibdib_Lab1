package com.example.dibdibmobile

import io.github.jan.supabase.createSupabaseClient
import io.github.jan.supabase.gotrue.Auth
import io.github.jan.supabase.postgrest.Postgrest

object SupabaseClient {
    private const val SUPABASE_URL = "https://upknlccealpiaxjnbrga.supabase.co"
    private const val SUPABASE_ANON_KEY = "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJpc3MiOiJzdXBhYmFzZSIsInJlZiI6InVwa25sY2NlYWxwaWF4am5icmdhIiwicm9sZSI6ImFub24iLCJpYXQiOjE3NzIyNjM4MTksImV4cCI6MjA4NzgzOTgxOX0.qn30K5NN2UgTiYLRAfXygUh47VRqlCZa7-wnHevumFA"

    val client = createSupabaseClient(
        supabaseUrl = SUPABASE_URL,
        supabaseKey = SUPABASE_ANON_KEY
    ) {
        install(Auth)
        install(Postgrest)
    }
}
