package com.example.thisisexample;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    private Button btnregistrer,btnlogin;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        vincular();
        setBtnRegistrer();
        setBtnLogin();
    }
    private void vincular(){
        btnregistrer=(Button)findViewById(R.id.btnregistrer);
        btnlogin=(Button)findViewById(R.id.btnlogin);
    }
    protected void setBtnRegistrer(){
        btnregistrer.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, Register.class);
            startActivity(intent);
        });
    }
    protected void setBtnLogin(){
        btnlogin.setOnClickListener(v -> {
            Intent intent2 = new Intent(MainActivity.this, Login.class);
            startActivity(intent2);
        });
    }
}