package com.example.nonotepad;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.res.ResourcesCompat;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Typeface;
import android.os.Bundle;
import android.preference.PreferenceManager;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.EditText;
import android.widget.Toast;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
public class MainActivity extends AppCompatActivity {
    private final static String FILENAME = "sample.txt";
    private EditText mEditText;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        mEditText = findViewById(R.id.editText);
    }
    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.main_menu, menu);
        return true;
    }
    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        int id = item.getItemId();
        if (id == R.id.action_open) {
            openFile(FILENAME);
            return true;
        }
        if (id == R.id.action_save) {
            saveFile(FILENAME);
            return true;
        }
        if (id == R.id.action_settings) {
            Intent intent = new Intent();
            intent.setClass(this, SettingsActivity.class);
            startActivity(intent);
            return true;
        }
        return false;
    }
    @Override
    public void onResume() {
        super.onResume();
        SharedPreferences prefs = PreferenceManager.getDefaultSharedPreferences(this);
        // 1. Автооткрытие файла
        boolean isOpenMode =
                prefs.getBoolean(getString(R.string.pref_openmode), false);
        if (isOpenMode) {
            openFile(FILENAME);
        }
        // 2. Размер шрифта
        try {
            float fSize =
                    Float.parseFloat(prefs.getString(getString(R.string.pref_size), "20"));
            mEditText.setTextSize(fSize);
        } catch (NumberFormatException e) {
            mEditText.setTextSize(20);
        }
        // 3. Выбор гарнитуры (Шрифта)
        String fontType =
                prefs.getString(getString(R.string.pref_font_family), "default");
        Typeface baseTypeface;
        // изначально - стандартный шрифт
        baseTypeface = Typeface.DEFAULT;

        // 4. Начертание (Жирный/Курсив)
        String regular = prefs.getString(getString(R.string.pref_style), "");
        int style = Typeface.NORMAL;
        if (regular.contains("Полужирный")) {
            style += Typeface.BOLD;
        }
        if (regular.contains("Курсив")) {
            style += Typeface.ITALIC;
        }
        // Применяем выбранный шрифт вместе со стилем
        mEditText.setTypeface(baseTypeface, style);
    }
    private void openFile(String fileName) {
        try {
            InputStream inputStream = openFileInput(fileName);
            if (inputStream != null) {
                InputStreamReader isr = new InputStreamReader(inputStream);
                BufferedReader reader = new BufferedReader(isr);
                String line;
                StringBuilder builder = new StringBuilder();
                while ((line = reader.readLine()) != null) {
                    builder.append(line).append("\n");
                }
                inputStream.close();
                mEditText.setText(builder.toString());
            }
        } catch (Throwable t) {
            Toast.makeText(getApplicationContext(), "Ошибка: " +
                    t.toString(), Toast.LENGTH_LONG).show();
        }
    }
    private void saveFile(String fileName) {
        try {
            OutputStream outputStream = openFileOutput(fileName, 0);
            OutputStreamWriter osw = new OutputStreamWriter(outputStream);
            osw.write(mEditText.getText().toString());
            osw.close();
            Toast.makeText(this, "Файл сохранен", Toast.LENGTH_SHORT).show();
        } catch (Throwable t) {
            Toast.makeText(getApplicationContext(), "Ошибка: " +
                    t.toString(), Toast.LENGTH_LONG).show();
        }
    }
}