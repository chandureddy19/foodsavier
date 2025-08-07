package com.foodwaste.foodsavier;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageButton;
import android.widget.TextView;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.firestore.DocumentReference;
import com.google.firebase.firestore.DocumentSnapshot;
import com.google.firebase.firestore.EventListener;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.FirebaseFirestoreException;

public class dashboard extends AppCompatActivity {

ImageButton button;
FirebaseUser user;
FirebaseAuth auth;
FirebaseFirestore db;
CardView Donate, Search, Update, Orders, Pins, Profile;
TextView Name;
String userID;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dashboard);

        Name = findViewById(R.id.Name);
        button= findViewById(R.id.save);
        Donate=findViewById(R.id.Donate);
        Search = findViewById(R.id.Search);
        Update = findViewById(R.id.Update);
        Orders = findViewById(R.id.Orders);
        Pins = findViewById(R.id.Pins);
        Profile = findViewById(R.id.Profile);
        auth= FirebaseAuth.getInstance();
        user= auth.getCurrentUser();
        db= FirebaseFirestore.getInstance();
        userID = auth.getCurrentUser().getUid();

        DocumentReference documentReference= db.collection("users").document(userID);
        documentReference.addSnapshotListener(this, new EventListener<DocumentSnapshot>() {
            @Override
            public void onEvent(@Nullable DocumentSnapshot value, @Nullable FirebaseFirestoreException error) {
                Name.setText( value.getString("name"));
            }
        });


        if(user==null){
            Intent intent = new Intent(dashboard.this, Login.class);
            startActivity(intent);
            finish();
        }



        button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                FirebaseAuth.getInstance().signOut();
                Intent intent = new Intent(dashboard.this, Login.class);
                startActivity(intent);
                finish();
            }
        });
        Donate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(dashboard.this, donate.class);
                startActivity(intent);
                finish();

            }
        });
        Search.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(dashboard.this, search.class);
                startActivity(intent);
                finish();

            }
        });
        Update.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(dashboard.this, update.class);
                startActivity(intent);
                finish();

            }
        });
        Orders.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(dashboard.this, order.class);
                startActivity(intent);
                finish();

            }
        });
        Pins.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(dashboard.this, contactus.class);
                startActivity(intent);
                finish();

            }
        });
        Profile.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(dashboard.this, profile.class);
                startActivity(intent);
                finish();

            }
        });

    }
}