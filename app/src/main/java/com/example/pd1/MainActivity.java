package com.example.pd1;

import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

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
    }

    public void onBtnTextChangeClick(View view) {
        TextView tvTextChange = findViewById(R.id.tvTextChange);
        tvTextChange.setText("ButtonClicked");
    }

    public void onBtnChangeColorClick(View view) {
        TextView tvTextChange = findViewById(R.id.tvTextChange);
        tvTextChange.setTextColor(android.graphics.Color.RED);
    }

    public void onBtnChangeBackgroundColorClick(View view) {
        TextView tvTextChange = findViewById(R.id.tvTextChange);
        tvTextChange.setBackgroundColor(Color.GREEN);
    }
}
//comment for revert