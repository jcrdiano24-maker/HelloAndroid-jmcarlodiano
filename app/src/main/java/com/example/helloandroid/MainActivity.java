package com.example.helloandroid;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

public class MainActivity extends AppCompatActivity {

    private TextView textMessage;
    private Button btnClick;
    private Button btnReset;
    private int clickCount = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        textMessage = findViewById(R.id.textMessage);
        btnClick = findViewById(R.id.btnClick);
        btnReset = findViewById(R.id.btnReset);

        btnClick.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                clickCount++;
                textMessage.setText("Clicked " + clickCount + " time(s)!");
                textMessage.setTextColor(getResources().getColor(android.R.color.holo_blue_dark));
            }
        });

        btnReset.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                clickCount = 0;
                textMessage.setText(R.string.welcome_to_android_development);
                textMessage.setTextColor(getResources().getColor(android.R.color.black));
            }
        });
    }
}
