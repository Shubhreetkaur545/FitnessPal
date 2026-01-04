package com.example.healthapp;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;
import com.google.firebase.firestore.DocumentReference;
import com.google.firebase.firestore.FirebaseFirestore;

import java.util.HashMap;
import java.util.Map;

public class UserprofileActivity extends AppCompatActivity {
    public static final String TAG = "TAG";
    Button savebtn1;

    EditText username,age,gender,weight,height;
    DatabaseReference usersref;



    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_userprofile);
        username = findViewById(R.id.username);
        age = findViewById(R.id.age);
        gender = findViewById(R.id.gender);
        weight = findViewById(R.id.weight);
        height = findViewById(R.id.height);
        savebtn1 = findViewById(R.id.savebtn);
        usersref = FirebaseDatabase.getInstance().getReference().child("users");
        savebtn1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                insertuserdata();

            }
        });
    }

    private void insertuserdata(){
        String uname = username.getText().toString();
        String uage = age.getText().toString();
        String ugender = gender.getText().toString();
        String uweight = weight.getText().toString();
        String uheight = height.getText().toString();
        users users = new users(uname,uage,ugender,uweight,uheight);
        usersref.push().setValue(users);
       Toast.makeText(UserprofileActivity.this,"Data Inserted Successfully",Toast.LENGTH_SHORT).show();

    }






}