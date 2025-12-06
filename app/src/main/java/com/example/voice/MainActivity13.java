package com.example.voice;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

import java.util.HashMap;
import java.util.Map;

public class MainActivity13 extends AppCompatActivity {

    private EditText usernameEt, pinEt;
    private Button signUpBtn;
    private DatabaseReference usersRef;
    TextView t3;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main13);

        usernameEt = findViewById(R.id.usernameEt);
        pinEt = findViewById(R.id.pinEt);
        signUpBtn = findViewById(R.id.signUpBtn);

        usersRef = FirebaseDatabase.getInstance().getReference("users");
t3=findViewById(R.id.loginRedirect);
        t3.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent=new Intent(MainActivity13.this, MainActivity11.class);
                startActivity(intent);
            }
        });

        signUpBtn.setOnClickListener(v -> registerUser());
    }

    private void registerUser() {
        String username = usernameEt.getText().toString().trim();
        String pin = pinEt.getText().toString().trim();

        if (username.isEmpty() || pin.isEmpty()) {
            Toast.makeText(this, "Fill all fields", Toast.LENGTH_SHORT).show();
            return;
        }

        String userId = usersRef.push().getKey();
        Map<String, Object> userData = new HashMap<>();
        userData.put("username", username);
        userData.put("pin", pin);

        usersRef.child(userId).setValue(userData)
                .addOnSuccessListener(unused -> {
                    Toast.makeText(this, "Account created", Toast.LENGTH_SHORT).show();
                    finish(); // optional: return to login after signup
                })
                .addOnFailureListener(e ->
                        Toast.makeText(this, "Error: " + e.getMessage(), Toast.LENGTH_SHORT).show()
                );
    }
}
