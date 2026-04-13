package com.example.lr7_java;

import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.PopupMenu;

public class MainActivity extends AppCompatActivity {

    private TextView textView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        textView = findViewById(R.id.textView);
        Button btnPopup = findViewById(R.id.btnPopup);

        btnPopup.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                PopupMenu popup = new PopupMenu(MainActivity.this, v);
                popup.getMenuInflater().inflate(R.menu.popupmenu, popup.getMenu());
                popup.setOnMenuItemClickListener(item -> {
                    textView.setText("Popup: " + item.getTitle());
                    return true;
                });
                popup.show();
            }
        });
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_main, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        int id = item.getItemId();
        if (id == R.id.action_lang1) {
            textView.setText("Вы выбрали Java!");
            return true;
        } else if (id == R.id.action_lang2) {
            textView.setText("Вы выбрали Kotlin!");
            return true;
        } else if (id == R.id.action_lang3) {
            textView.setText("Вы выбрали Python!");
            return true;
        } else if (id == R.id.action_settings) {
            textView.setText("Настройки");
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
    public void onAddMenuClick(View view) {
        PopupMenu popupMenu = new PopupMenu(this, view);
        // Добавляем пункты программно
        // параметры: groupId, itemId, order, title
        popupMenu.getMenu().add(1, 101, 1, "Динамический пункт 1");
        popupMenu.getMenu().add(1, 102, 2, "Динамический пункт 2");
        popupMenu.show();
    }
}