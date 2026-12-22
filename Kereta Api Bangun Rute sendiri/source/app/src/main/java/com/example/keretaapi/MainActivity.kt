package com.example.keretaapi

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.bottomnavigation.BottomNavigationView

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val pageTitle = findViewById<TextView>(R.id.pageTitle)
        val bottomNavigation = findViewById<BottomNavigationView>(R.id.bottomNavigation)

        bottomNavigation.setOnItemSelectedListener { item ->
            pageTitle.setText(
                when (item.itemId) {
                    R.id.mainTab -> R.string.main_tab
                    R.id.settingsTab -> R.string.settings_tab
                    R.id.addonsTab -> R.string.addons_tab
                    else -> R.string.main_tab
                },
            )
            true
        }

        savedInstanceState?.getInt(SELECTED_TAB)?.let { selectedTab ->
            bottomNavigation.selectedItemId = selectedTab
        }
    }

    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
        findViewById<BottomNavigationView>(R.id.bottomNavigation).selectedItemId.also {
            outState.putInt(SELECTED_TAB, it)
        }
    }

    private companion object {
        const val SELECTED_TAB = "selected_tab"
    }
}
