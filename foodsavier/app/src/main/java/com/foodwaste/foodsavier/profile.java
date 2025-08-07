package com.foodwaste.foodsavier;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.firestore.DocumentReference;
import com.google.firebase.firestore.DocumentSnapshot;
import com.google.firebase.firestore.EventListener;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.FirebaseFirestoreException;

public class profile extends AppCompatActivity {

    TextView Name, Name1, Email, Mobile, Address;
    FirebaseUser user;
    FirebaseAuth auth;
    FirebaseFirestore db;
    String userID;
    Button Button, Edit;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile);

        Name= findViewById(R.id.Name);
        Name1 = findViewById(R.id.Name1);
        Email= findViewById(R.id.Email);
        Mobile = findViewById(R.id.Mobile);
        Address= findViewById(R.id.Address);
        Button = findViewById(R.id.save);
        Edit = findViewById(R.id.edit);

        auth= FirebaseAuth.getInstance();
        user= auth.getCurrentUser();
        db= FirebaseFirestore.getInstance();
        userID = auth.getCurrentUser().getUid();

        DocumentReference documentReference= db.collection("users").document(userID);
        documentReference.addSnapshotListener(this, new EventListener<DocumentSnapshot>() {
            @Override
            public void onEvent(@Nullable DocumentSnapshot value, @Nullable FirebaseFirestoreException error) {
                Name.setText( value.getString("name"));
                Name1.setText( value.getString("name"));
                Email.setText( value.getString("email"));
                Mobile.setText( value.getString("phone"));
                Address.setText( value.getString("address"));
            }
        });


        Button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                FirebaseAuth.getInstance().signOut();
                Intent intent = new Intent(profile.this, Login.class);
                startActivity(intent);
                finish();
            }
        });

        Edit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent i= new Intent(view.getContext(), editprofile.class);
                i.putExtra("name", Name.getText().toString());
                i.putExtra("email", Email.getText().toString());
                i.putExtra("mobile", Mobile.getText().toString());
                i.putExtra("address", Address.getText().toString());
                startActivity(i);

            }
        });


    }
}