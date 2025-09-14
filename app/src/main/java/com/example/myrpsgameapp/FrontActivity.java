package com.example.myrpsgameapp;


import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class FrontActivity extends AppCompatActivity{

    @Override
    protected void onCreate(Bundle savedInstanceState){
        super.onCreate(savedInstanceState);

        // 1. XML ko Java se connect karna
        setContentView(R.layout.activity_front);

        // 2. XML ke Button ko Java me pakadna
        Button startButton =findViewById(R.id.btn_start);

        startButton.setOnClickListener(new View.OnClickListener(){
            public void onClick(View v){
                // Jab button click hoga, to MainActivity open hoga
                Intent intent = new Intent(FrontActivity.this,MainActivity.class);
                startActivity(intent);

            }
        });
    }

}

