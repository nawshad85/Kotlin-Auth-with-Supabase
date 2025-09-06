package com.example.learnauth.data.network

import io.github.jan.supabase.auth.Auth
import io.github.jan.supabase.createSupabaseClient
import io.github.jan.supabase.postgrest.Postgrest
import io.github.jan.supabase.realtime.Realtime

object SupabaseClient {
    val client = createSupabaseClient(
        supabaseUrl = "https://lsntuzjiyhmcduaskptt.supabase.co",
        supabaseKey = "sb_secret_ecB8uk7MFENpt81ckLfMvA_CmQDo0Km"
    ) {
        install(Postgrest)
        install(Auth)
        install(Realtime)
    }
}