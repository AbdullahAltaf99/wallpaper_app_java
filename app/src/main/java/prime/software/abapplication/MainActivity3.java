package prime.software.abapplication;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AppCompatDelegate;

public class MainActivity3 extends AppCompatActivity {

    private SharedPreferences sharedPreferences;
    private RadioButton darkModeRadioButton, lightModeRadioButton;
    private RadioGroup themeRadioGroup;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main3);

        lightModeRadioButton = findViewById(R.id.lightModeRadioButton);
        darkModeRadioButton = findViewById(R.id.darkModeRadioButton);
        themeRadioGroup = findViewById(R.id.themeRadioGroup);

        sharedPreferences = getSharedPreferences("AppSettings", Context.MODE_PRIVATE);
        final SharedPreferences.Editor editor = sharedPreferences.edit();

        // Load saved theme mode
        String themeMode = sharedPreferences.getString("ThemeMode", "Light");
        if ("Light".equals(themeMode)) {
            lightModeRadioButton.setChecked(true);
        } else if ("Dark".equals(themeMode)) {
            darkModeRadioButton.setChecked(true);
        }

        themeRadioGroup.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(RadioGroup group, int checkedId) {
                if (checkedId == R.id.lightModeRadioButton) {
                    AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO);
                    editor.putString("ThemeMode", "Light");
                } else if (checkedId == R.id.darkModeRadioButton) {
                    AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_YES);
                    editor.putString("ThemeMode", "Dark");
                }
                editor.apply();
            }
        });
    }
}
