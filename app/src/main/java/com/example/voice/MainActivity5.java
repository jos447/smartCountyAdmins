package com.example.voice;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity5 extends AppCompatActivity {
Button login;
TextView t1;
EditText e1,e2;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main5);

        login=findViewById(R.id.loginBtn);
        e1=findViewById(R.id.usernameEt);
        t1=findViewById(R.id.signupRedirect);
        t1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Toast.makeText(MainActivity5.this, "contact admins", Toast.LENGTH_SHORT).show();
            }
        });
        e2=findViewById(R.id.pinEt);
        login.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String username=e1.getText().toString().trim().toLowerCase();
                String password= e2.getText().toString().trim();
                if(username.equals("gold")&&password.equals("4444") ){
                    Intent intent=new Intent(MainActivity5.this,MainActivity.class);
                    e1.setText("");
                    e2.setText("");
                    startActivity(intent);
                } else if (username.equals("jose")&&password.equals("2156")) {
                    Intent intent=new Intent(MainActivity5.this,MainActivity.class);
                    e1.setText("");
                    e2.setText("");
                    startActivity(intent);

                }
                else  if (username.isEmpty() || password.isEmpty()) {
                    Toast.makeText(MainActivity5.this, "Please enter username and PIN", Toast.LENGTH_SHORT).show();
                    return;
                }
                else {
                    Toast.makeText(MainActivity5.this, "Incorect Details", Toast.LENGTH_SHORT).show();
                    e1.setText("");
                    e2.setText("");
                }
            }

        });
    }
}