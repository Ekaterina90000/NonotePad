package com.example.nonotepad;

import android.os.Bundle;
import android.preference.PreferenceActivity;

// Наследуемся строго от PreferenceActivity, а не от MainActivity
public class SettingsActivity extends PreferenceActivity {
    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // Теперь метод станет доступен
        addPreferencesFromResource(R.xml.preferences);
    }
}

