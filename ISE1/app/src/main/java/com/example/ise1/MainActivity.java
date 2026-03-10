package com.example.ise1;

import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.PopupMenu;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        Button btnToast = findViewById(R.id.btnToast);
        if (btnToast != null) {
            btnToast.setOnClickListener(v -> Toast.makeText(this, "Toast message", Toast.LENGTH_SHORT).show());
        }

        Button btnAlert = findViewById(R.id.btnAlert);
        if (btnAlert != null) {
            btnAlert.setOnClickListener(v -> showAlert());
        }

        Button btnPopup = findViewById(R.id.btnPopup);
        if (btnPopup != null) {
            btnPopup.setOnClickListener(this::showPopupMenu);
        }

        setupSpinner();
    }

    private void setupSpinner() {
        Spinner mySpinner = findViewById(R.id.mySpinner);
        if (mySpinner != null) {
            List<String> list = new ArrayList<>();
            list.add("Item 1");
            list.add("Item 2");
            list.add("Item 3");
            list.add("Item 4");

            ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, list);
            adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
            mySpinner.setAdapter(adapter);

            mySpinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
                @Override
                public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                    String selectedItem = parent.getItemAtPosition(position).toString();
                    Toast.makeText(MainActivity.this, "Selected: " + selectedItem, Toast.LENGTH_SHORT).show();
                }

                @Override
                public void onNothingSelected(AdapterView<?> parent) {
                }
            });
        }
    }

    private void showAlert() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Alert Dialog")
                .setMessage("Are you sure you want to close")
                .setPositiveButton("YES", (dialog, which) -> Toast.makeText(MainActivity.this, "Clicked YES", Toast.LENGTH_SHORT).show())
                .setNegativeButton("NO", (dialog, which) -> {
                    Toast.makeText(MainActivity.this, "Clicked NO", Toast.LENGTH_SHORT).show();
                    dialog.dismiss();
                })
                .setNeutralButton("CANCEL", (dialog, which) -> Toast.makeText(MainActivity.this, "Clicked CANCEL", Toast.LENGTH_SHORT).show())
                .create()
                .show();
    }

    private void showPopupMenu(View view) {
        PopupMenu popup = new PopupMenu(this, view);

        popup.getMenu().add("Option 1");
        popup.getMenu().add("Option 2");
        popup.getMenu().add("Option 3");

        popup.setOnMenuItemClickListener(item -> {
            Toast.makeText(MainActivity.this, "Selected: " + item.getTitle(), Toast.LENGTH_SHORT).show();
            return true;
        });

        popup.show();
    }
}
