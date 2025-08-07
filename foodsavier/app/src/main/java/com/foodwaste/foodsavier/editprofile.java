package com.foodwaste.foodsavier;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.provider.MediaStore;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Toast;

import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.firestore.DocumentReference;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.storage.FirebaseStorage;
import com.google.firebase.storage.StorageReference;
import com.squareup.picasso.Picasso;

import java.util.HashMap;
import java.util.Map;

public class editprofile extends AppCompatActivity {

    EditText Name,Email,Mobile,Address;
    ImageView Profile;
    Button save;
    FirebaseAuth auth;
    FirebaseFirestore stor;
    FirebaseUser user;
    StorageReference ref;




    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_editprofile);

        Name= findViewById(R.id.Name1);
        Email= findViewById(R.id.Email);
        Mobile = findViewById(R.id.Mobile);
        Address= findViewById(R.id.Address);
        save = findViewById(R.id.save);
        Profile = findViewById(R.id.profile);
        user= auth.getCurrentUser();
        auth= FirebaseAuth.getInstance();
        stor= FirebaseFirestore.getInstance();
        ref= FirebaseStorage.getInstance().getReference();




        Intent data= getIntent();

        String eName =data.getStringExtra("name");
        String eEmail =data.getStringExtra("email");
        String eMobile =data.getStringExtra("mobile");
        String eAddress =data.getStringExtra("address");

        Name.setText(eName);
        Email.setText(eEmail);
        Mobile.setText(eMobile);
        Address.setText(eAddress);

        Profile.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if(Name.getText().toString().isEmpty()||Email.getText().toString().isEmpty()||Mobile.getText().toString().isEmpty()||Address.getText().toString().isEmpty() ){
                    Toast.makeText(editprofile.this, "one or more fields are empty", Toast.LENGTH_SHORT).show();
                }
                String email = Email.getText().toString();
                user.updateEmail(email).addOnSuccessListener(new OnSuccessListener<Void>() {
                    @Override
                    public void onSuccess(Void unused) {
                        DocumentReference docref = stor.collection("user").document(user.getUid());
                        Map<String, Object> edited = new HashMap<>();
                        edited.put("email", Email);
                        edited.put("name", Name);
                        edited.put("mobile", Mobile);
                        edited.put("address", Address);
                        docref.update(edited).addOnSuccessListener(new OnSuccessListener<Void>() {
                            @Override
                            public void onSuccess(Void unused) {
                                Toast.makeText(editprofile.this, "Profile updated", Toast.LENGTH_SHORT).show();
                                Intent intent = new Intent(editprofile.this, profile.class);
                                startActivity(intent);
                                finish();
                            }
                        });
                    Toast.makeText(editprofile.this ,"Email is changed", Toast.LENGTH_SHORT).show();
                    }
                }).addOnFailureListener(new OnFailureListener() {
                    @Override
                    public void onFailure(@NonNull Exception e) {
                        Toast.makeText(editprofile.this, "e", Toast.LENGTH_SHORT).show();
                    }
                });
            }
        });




    }
}