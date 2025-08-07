package com.foodwaste.foodsavier;

import static android.content.ContentValues.TAG;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.FirebaseApp;
import com.google.firebase.auth.AuthResult;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.firestore.DocumentReference;
import com.google.firebase.firestore.FirebaseFirestore;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

public class Signup extends AppCompatActivity {

    EditText Name, Email, Pass, Phn, Address;
    Button Signup;
    TextView Tvsignin;
    FirebaseAuth auth;
    FirebaseFirestore db ;
    String userID;

    public void onStart() {
        super.onStart();
        // Check if user is signed in (non-null) and update UI accordingly.
        FirebaseUser currentUser = auth.getCurrentUser();
        if(currentUser != null){
            Intent intent = new Intent(Signup.this, dashboard.class);
            startActivity(intent);
        }
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_signup);

        Name = findViewById(R.id.Name);
        Email = findViewById(R.id.Email);
        Pass = findViewById(R.id.Pass);
        Phn = findViewById(R.id.Phn);
        Address= findViewById(R.id.Address);
        Signup = findViewById(R.id.Signup);
        Tvsignin = findViewById(R.id.Tvsignin);
        auth = FirebaseAuth.getInstance();
        db= FirebaseFirestore.getInstance();

        Signup.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String name, email, pass, phn, address;
                name = String.valueOf(Name.getText());
                email = String.valueOf(Email.getText());
                pass = String.valueOf(Pass.getText());
                phn = String.valueOf(Phn.getText());
                address = String.valueOf(Address.getText());

                if (TextUtils.isEmpty(name)) {
                    Toast.makeText(Signup.this, "please enter name", Toast.LENGTH_SHORT).show();
                    return;
                }
                if (TextUtils.isEmpty(email)) {
                    Toast.makeText(Signup.this, "please enter email", Toast.LENGTH_SHORT).show();
                    return;
                }
                if (TextUtils.isEmpty(phn)) {
                    Toast.makeText(Signup.this, "please enter phone number", Toast.LENGTH_SHORT).show();
                    return;
                }
                if (TextUtils.isEmpty(pass)) {
                    Toast.makeText(Signup.this, "please enter password", Toast.LENGTH_SHORT).show();
                    return;
                }

                if (TextUtils.isEmpty(address)) {
                    Toast.makeText(Signup.this, "please enter address", Toast.LENGTH_SHORT).show();
                    return;
                }


                auth.createUserWithEmailAndPassword(email, pass)
                        .addOnCompleteListener((task) -> {
                                if (task.isSuccessful()) {

                                   userID= Objects.requireNonNull(auth.getCurrentUser()).getUid();
                                    DocumentReference documentReference= db.collection("users").document(userID);
                                    Map<String, Object> user= new HashMap<>();
                                    user.put("name", name);
                                    user.put("email", email);
                                    user.put("phone", phn);
                                    user.put("password", pass);
                                    user.put("address", address);
                                    documentReference.set(user).addOnSuccessListener(new OnSuccessListener<Void>() {

                                        @Override
                                        public void onSuccess(Void unused) {
                                            Log.d(TAG, "OnSuccess: user profile is created for "+ userID);
                                        }
                                    });
                                    Toast.makeText(Signup.this, "Successfully registered", Toast.LENGTH_SHORT).show();
                                    Intent intent = new Intent(Signup.this, dashboard.class);
                                    startActivity(intent);
                                    finish();


                                } else {
                                    Toast.makeText(Signup.this, "failed", Toast.LENGTH_SHORT).show();

                                }


                        });



            }
        });


        Tvsignin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(Signup.this, Login.class);
                startActivity(intent);
                finish();
            }
        });

    }
}