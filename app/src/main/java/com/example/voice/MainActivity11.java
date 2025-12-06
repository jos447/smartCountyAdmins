package com.example.voice;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

public class MainActivity11 extends AppCompatActivity {
    private EditText usernameEt, pinEt;
    TextView t2;
    private Button loginBtn;
    private DatabaseReference usersRef;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main11);

        usernameEt = findViewById(R.id.usernameEt);
        pinEt = findViewById(R.id.pinEt);
        loginBtn = findViewById(R.id.loginBtn);
t2=findViewById(R.id.signupRedirect);
t2.setOnClickListener(new View.OnClickListener() {
    @Override
    public void onClick(View view) {
        Intent intent=new Intent(MainActivity11.this, MainActivity13.class);
        startActivity(intent);
    }
});
        usersRef = FirebaseDatabase.getInstance().getReference("users");

        loginBtn.setOnClickListener(v -> checkLogin());
    }

    private void checkLogin() {
        String username = usernameEt.getText().toString().trim();
        String pin = pinEt.getText().toString().trim();

        if (username.isEmpty() || pin.isEmpty()) {
            Toast.makeText(this, "Enter both fields", Toast.LENGTH_SHORT).show();
            return;
        }

        usersRef.addListenerForSingleValueEvent(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                boolean success = false;

                for (DataSnapshot ds : snapshot.getChildren()) {
                    String dbUser = ds.child("username").getValue(String.class);
                    String dbPin = ds.child("pin").getValue(String.class);

                    if (dbUser != null && dbUser.equals(username) && dbPin.equals(pin)) {
                        success = true;
                        break;
                    }
                }

                if (success) {
                    Toast.makeText(MainActivity11.this, "Login success", Toast.LENGTH_SHORT).show();
                    Intent i = new Intent(MainActivity11.this, MainActivity12.class);
                    i.putExtra("username", username);
                    startActivity(i);
                    finish();
                } else {
                    Toast.makeText(MainActivity11.this, "Invalid credentials", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {
                Toast.makeText(MainActivity11.this, "Error: " + error.getMessage(), Toast.LENGTH_SHORT).show();
            }
        });
    }
}