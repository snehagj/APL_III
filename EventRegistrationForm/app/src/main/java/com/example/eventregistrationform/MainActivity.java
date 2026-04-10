package com.example.eventregistrationform;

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

    EditText etName, etEmail, etPRN;
    RadioGroup radioGroup;
    CheckBox checkCoding, checkPoster, checkQuiz;
    ToggleButton toggleWorkshop;
    Button btnSubmit;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etName = findViewById(R.id.etName);
        etEmail = findViewById(R.id.etEmail);
        etPRN = findViewById(R.id.etPRN);

        radioGroup = findViewById(R.id.radioGroup);

        checkCoding = findViewById(R.id.checkCoding);
        checkPoster = findViewById(R.id.checkPoster);
        checkQuiz = findViewById(R.id.checkQuiz);

        toggleWorkshop = findViewById(R.id.toggleWorkshop);

        btnSubmit = findViewById(R.id.btnSubmit);

        btnSubmit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                String name = etName.getText().toString().trim();
                String email = etEmail.getText().toString().trim();
                String prn = etPRN.getText().toString().trim();

                if(name.isEmpty() || email.isEmpty() || prn.isEmpty()){
                    Toast.makeText(MainActivity.this,"Please fill all details",Toast.LENGTH_SHORT).show();
                    return;
                }

                // Gender
                int selectedId = radioGroup.getCheckedRadioButtonId();
                String gender = "Not selected";

                if(selectedId != -1){
                    RadioButton rb = findViewById(selectedId);
                    gender = rb.getText().toString();
                }

                // Events
                StringBuilder events = new StringBuilder();

                if(checkCoding.isChecked())
                    events.append("Coding ");

                if(checkPoster.isChecked())
                    events.append("Poster ");

                if(checkQuiz.isChecked())
                    events.append("Quiz ");

                String eventsList = events.toString().trim();
                if(eventsList.isEmpty())
                    eventsList = "None";

                // Workshop toggle
                String workshop = toggleWorkshop.isChecked() ?
                        "Workshop: Participating" :
                        "Workshop: Not Participating";

                String result =
                        "Event Registration Successful\n\n"+
                                "Name: "+name+
                                "\nPRN: "+prn+
                                "\nEmail: "+email+
                                "\nGender: "+gender+
                                "\nEvents: "+eventsList+
                                "\n"+workshop;

                Toast.makeText(MainActivity.this,result,Toast.LENGTH_LONG).show();
            }
        });
    }
}