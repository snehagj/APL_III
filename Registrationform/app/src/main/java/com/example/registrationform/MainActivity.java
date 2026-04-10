package com.example.registrationform;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Toast;
import android.widget.ToggleButton;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private EditText etName, etEmail;
    private RadioGroup radioGroup;
    private CheckBox checkJava, checkPython, checkAndroid;
    private ToggleButton toggleNotify;
    private Button btnSubmit;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Initialize views
        etName = findViewById(R.id.etName);
        etEmail = findViewById(R.id.etEmail);
        radioGroup = findViewById(R.id.radioGroup);
        checkJava = findViewById(R.id.checkJava);
        checkPython = findViewById(R.id.checkPython);
        checkAndroid = findViewById(R.id.checkAndroid);
        toggleNotify = findViewById(R.id.toggleNotify);
        btnSubmit = findViewById(R.id.btnSubmit);

        btnSubmit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String name = etName.getText().toString().trim();
                String email = etEmail.getText().toString().trim();

                if (name.isEmpty() || email.isEmpty()) {
                    Toast.makeText(MainActivity.this, "Please enter name and email", Toast.LENGTH_SHORT).show();
                    return;
                }

                // Gender selection
                int selectedId = radioGroup.getCheckedRadioButtonId();
                String gender = "Not selected";
                if (selectedId != -1) {
                    RadioButton selectedRadioButton = findViewById(selectedId);
                    gender = selectedRadioButton.getText().toString();
                }

                // Skills selection
                StringBuilder skills = new StringBuilder();
                if (checkJava.isChecked()) skills.append("Java ");
                if (checkPython.isChecked()) skills.append("Python ");
                if (checkAndroid.isChecked()) skills.append("Android ");

                String skillsText = skills.toString().trim();
                if (skillsText.isEmpty()) skillsText = "None";

                // Notification status
                String notifyStatus = toggleNotify.isChecked() ? "Notifications: ON" : "Notifications: OFF";

                // Final result
                String result = "Name: " + name +
                        "\nEmail: " + email +
                        "\nGender: " + gender +
                        "\nSkills: " + skillsText +
                        "\n" + notifyStatus;

                Toast.makeText(MainActivity.this, result, Toast.LENGTH_LONG).show();
            }
        });
    }
}
