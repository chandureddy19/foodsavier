package com.foodwaste.foodsavier;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.google.firebase.firestore.auth.User;

import java.util.ArrayList;

public class MyAdapter extends RecyclerView.Adapter<MyAdapter.MyViewHolder> {


    Context context;
    ArrayList<user> userArrayList;

    public MyAdapter(Context context, ArrayList<user> userArrayList) {
        this.context = context;
        this.userArrayList = userArrayList;
    }

    @NonNull
    @Override
    public MyAdapter.MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {

        View v = LayoutInflater.from(context).inflate(R.layout.item, parent, false);

        return new MyViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull MyViewHolder holder, int position) {

        user user = userArrayList.get(position);
        holder.foodname.setText(user.foodname);
        holder.quantity.setText(user.quantity);
        holder.donar.setText(user.donarname);
        holder.mobile.setText(user.mobile);
        holder.address.setText(user.address);


    }

    @Override
    public int getItemCount() {
        return userArrayList.size();
    }

    public static class MyViewHolder extends RecyclerView.ViewHolder{

        TextView foodname,quantity, donar, mobile,address;

        public MyViewHolder(@NonNull View itemView) {
            super(itemView);

            foodname = itemView.findViewById(R.id.foodname);
            quantity= itemView.findViewById(R.id.quantity);
            donar = itemView.findViewById(R.id.donar);
            mobile= itemView.findViewById(R.id.mobile);
            address= itemView.findViewById(R.id.address);


        }
    }
}
