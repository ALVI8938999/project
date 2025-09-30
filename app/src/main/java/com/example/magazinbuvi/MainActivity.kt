package com.example.magazinbuvi

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import com.example.magazinbuvi.data.local.db.MagazinbuviDatabase
import com.example.magazinbuvi.data.local.preferences.SessionPreferences
import com.example.magazinbuvi.data.repository.AppRepository
import com.example.magazinbuvi.ui.AppViewModel
import com.example.magazinbuvi.ui.AppViewModelFactory
import com.example.magazinbuvi.ui.MagazinbuviApp
import com.example.magazinbuvi.ui.theme.MagazinbuviTheme

class MainActivity : ComponentActivity() {

    private val database by lazy { MagazinbuviDatabase.build(applicationContext) }
    private val repository by lazy { AppRepository(database, SessionPreferences(applicationContext)) }
    private val appViewModel: AppViewModel by viewModels { AppViewModelFactory(repository) }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MagazinbuviTheme {
                MagazinbuviApp(appViewModel)
            }
        }
    }
}
