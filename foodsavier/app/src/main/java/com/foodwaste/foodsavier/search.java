package com.foodwaste.foodsavier;

import static android.content.ContentValues.TAG;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.app.ProgressDialog;
import android.os.Bundle;
import android.util.Log;
import android.widget.TextView;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.CollectionReference;
import com.google.firebase.firestore.DocumentChange;
import com.google.firebase.firestore.EventListener;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.FirebaseFirestoreException;
import com.google.firebase.firestore.QueryDocumentSnapshot;
import com.google.firebase.firestore.QuerySnapshot;

import java.util.ArrayList;

public class search extends AppCompatActivity {

    RecyclerView recyclerView;
    ArrayList<user> userArrayList;
    MyAdapter myAdapter;
    FirebaseFirestore db;
    ProgressDialog progressDialog;
    CollectionReference notebookref;
    FirebaseAuth fAuth;
    private TextView textViewData;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_search);



        db = FirebaseFirestore.getInstance();

        notebookref = db.collection("users");


        EventChangeListener();

    }

    private void EventChangeListener() {
        notebookref.get()
                .addOnCompleteListener(new OnCompleteListener<QuerySnapshot>() {
                    @Override
                    public void onComplete(@NonNull Task<QuerySnapshot> task) {
                        if (task.isSuccessful()) {
                            String data="";
                            for (QueryDocumentSnapshot document : task.getResult()) {
                                Log.d(TAG, document.getId() + " => " + document.getData());//
                                if (document.contains("foodname") && document.contains("quantity") && document.contains("donarname") && document.contains("mobile") && document.contains("address")&& document.contains("userid")) {

                                    String fname = (String) document.get("foodname");
                                    String quantity = (String) document.get("quantity");
                                    String donar = (String) document.get("donarname");
                                    String mobile = (String) document.get("mobile");
                                    String address = (String) document.get("address");



                                    data += "Food Name: " + fname + "\nQuantity: " + quantity + "\nDonar name: " + donar + "\nmobile no: " + mobile + "\nAddress:  "+ address+ "\n\n";

                                    textViewData=findViewById(R.id.data);
                                    textViewData.setText(data);
                                }
                            }

                        } else {
                            Log.d(TAG, "Error fetching data: ", task.getException());
                        }
                    }
                });
    }

}