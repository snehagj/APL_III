package com.example.menu;

import android.os.Bundle;
import android.view.ContextMenu;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.PopupMenu;
import androidx.appcompat.widget.Toolbar;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    private ListView listView;
    private ArrayList<String> notes;
    private ArrayAdapter<String> adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        // Handle Window Insets for modern edge-to-edge look
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Set up the Toolbar
        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);

        // Initialize ListView and sample data
        listView = findViewById(R.id.listView);
        notes = new ArrayList<>();
        notes.add("Complete Android Project");
        notes.add("Review Menu Documentation");
        notes.add("Design UI for Notes App");
        notes.add("Meeting with Team at 2 PM");
        notes.add("Buy groceries for dinner");

        adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, notes);
        listView.setAdapter(adapter);

        // Register ListView for Context Menu (Triggered by long press)
        registerForContextMenu(listView);

        // Set up Popup Menu on Filter Button click
        Button btnFilter = findViewById(R.id.btn_filter);
        btnFilter.setOnClickListener(this::showPopupMenu);

        // FAB Click handler
        findViewById(R.id.fab_add).setOnClickListener(v -> 
            Toast.makeText(this, "Add Note Clicked", Toast.LENGTH_SHORT).show()
        );
    }

    // --- 1. Options Menu (Appears in the Toolbar) ---
    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.main_menu, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        int id = item.getItemId();
        if (id == R.id.action_search) {
            Toast.makeText(this, "Search active", Toast.LENGTH_SHORT).show();
            return true;
        } else if (id == R.id.action_settings) {
            Toast.makeText(this, "Settings opened", Toast.LENGTH_SHORT).show();
            return true;
        } else if (id == R.id.action_about) {
            Toast.makeText(this, "QuickNotes v1.0 - Menu Demo", Toast.LENGTH_LONG).show();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }

    // --- 2. Context Menu (Appears on Long Press of List Items) ---
    @Override
    public void onCreateContextMenu(ContextMenu menu, View v, ContextMenu.ContextMenuInfo menuInfo) {
        super.onCreateContextMenu(menu, v, menuInfo);
        getMenuInflater().inflate(R.menu.context_menu, menu);
        menu.setHeaderTitle("Select Action");
    }

    @Override
    public boolean onContextItemSelected(MenuItem item) {
        AdapterView.AdapterContextMenuInfo info = (AdapterView.AdapterContextMenuInfo) item.getMenuInfo();
        if (info == null) return false;
        
        String selectedNote = notes.get(info.position);
        int id = item.getItemId();
        
        if (id == R.id.ctx_edit) {
            Toast.makeText(this, "Edit: " + selectedNote, Toast.LENGTH_SHORT).show();
            return true;
        } else if (id == R.id.ctx_delete) {
            notes.remove(info.position);
            adapter.notifyDataSetChanged();
            Toast.makeText(this, "Deleted: " + selectedNote, Toast.LENGTH_SHORT).show();
            return true;
        } else if (id == R.id.ctx_share) {
            Toast.makeText(this, "Sharing: " + selectedNote, Toast.LENGTH_SHORT).show();
            return true;
        }
        return super.onContextItemSelected(item);
    }

    // --- 3. Popup Menu (Triggered by a specific Button) ---
    private void showPopupMenu(View view) {
        PopupMenu popup = new PopupMenu(this, view);
        popup.getMenuInflater().inflate(R.menu.popup_menu, popup.getMenu());

        popup.setOnMenuItemClickListener(item -> {
            int id = item.getItemId();
            if (id == R.id.pop_all) {
                Toast.makeText(this, "Showing All Notes", Toast.LENGTH_SHORT).show();
                return true;
            } else if (id == R.id.pop_important) {
                Toast.makeText(this, "Filtered: Important", Toast.LENGTH_SHORT).show();
                return true;
            } else if (id == R.id.pop_archived) {
                Toast.makeText(this, "Filtered: Archived", Toast.LENGTH_SHORT).show();
                return true;
            }
            return false;
        });
        popup.show();
    }
}