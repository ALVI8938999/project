package com.example.magazinbuvi.data

import java.security.MessageDigest

object HashUtils {
    fun hash(raw: String): String {
        val digest = MessageDigest.getInstance("SHA-256")
        val hashed = digest.digest(raw.toByteArray())
        return hashed.joinToString(separator = "") { byte ->
            ((byte.toInt() and 0xFF) + 0x100).toString(16).substring(1)
        }
    }
}
