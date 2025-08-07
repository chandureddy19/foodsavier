package com.foodwaste.foodsavier;

import static android.content.ContentValues.TAG;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.Toast;

import com.google.android.gms.tasks.OnSuccessListener;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.CollectionReference;
import com.google.firebase.firestore.DocumentReference;
import com.google.firebase.firestore.FirebaseFirestore;

import java.util.HashMap;
import java.util.Map;

public class donate extends AppCompatActivity {


    EditText Fname, Quantity, Uname,Address,Phn,City;
    Button Donate;
    CheckBox CheckBox;
    String Food, userID;
    FirebaseAuth auth;
    FirebaseFirestore db ;

    CollectionReference ref;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_donate);


        Fname= findViewById(R.id.fname);
        Quantity= findViewById(R.id.size);
        Uname= findViewById(R.id.dname);
        Phn= findViewById(R.id.phn);
        Address=findViewById(R.id.dno);
        City=findViewById(R.id.city);
        CheckBox= findViewById(R.id.checkBox);
        Donate = findViewById(R.id.button);
        auth = FirebaseAuth.getInstance();
        db= FirebaseFirestore.getInstance();

        Donate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String fname, qunatity,uname,phn,address,city,checkbox,donate;

                fname= String.valueOf(Fname.getText());
                qunatity= String.valueOf(Quantity.getText());
                uname= String.valueOf(Uname.getText());
                city= String.valueOf(City.getText());
                checkbox= String.valueOf(CheckBox.getText());
                donate= String.valueOf(Donate.getText());
                phn = String.valueOf(Phn.getText());
                address = String.valueOf(Address.getText());

                if (TextUtils.isEmpty(fname)) {
                    Toast.makeText(donate.this, "please enter food name", Toast.LENGTH_SHORT).show();
                    return;
                }
                if (TextUtils.isEmpty(qunatity)) {
                    Toast.makeText(donate.this, "please enter quantity", Toast.LENGTH_SHORT).show();
                    return;
                }
                if (TextUtils.isEmpty(uname)) {
                    Toast.makeText(donate.this, "please enter your name", Toast.LENGTH_SHORT).show();
                    return;
                }
                if (TextUtils.isEmpty(phn)) {
                    Toast.makeText(donate.this, "please enter mobile no", Toast.LENGTH_SHORT).show();
                    return;
                }
                if (TextUtils.isEmpty(address)) {
                    Toast.makeText(donate.this, "please enter address", Toast.LENGTH_SHORT).show();
                    return;
                }
                if (TextUtils.isEmpty(city)) {
                    Toast.makeText(donate.this, "please enter city", Toast.LENGTH_SHORT).show();
                    return;
                }

                if (TextUtils.isEmpty(donate)) {
                    Toast.makeText(donate.this, "please enter name", Toast.LENGTH_SHORT).show();
                    return;
                }



                userID= auth.getCurrentUser().getUid();
                CollectionReference documentReference= db.collection("users");
                Map<String, Object> user= new HashMap<>();
                user.put("foodname", fname);
                user.put("quantity", qunatity);
                user.put("donarname", uname);
                user.put("mobile", phn);
                user.put("address", address);
                user.put("city", city);
                user.put("userid",userID);
                documentReference.add(user).addOnSuccessListener(new OnSuccessListener<DocumentReference>() {

                    @Override
                    public void onSuccess(DocumentReference documentReference1) {
                        Log.d(TAG, "OnSuccess: user profile is created for "+ userID);
                    }
                });

                if(CheckBox.isChecked()) {
                    Toast.makeText(donate.this, "Successfully Donated", Toast.LENGTH_SHORT).show();
                    Intent intent = new Intent(donate.this, success.class);
                    startActivity(intent);
                    finish();
                }
                else {
                    Toast.makeText(donate.this, "click on check box", Toast.LENGTH_SHORT).show();
                }
            }
        });
    }
}