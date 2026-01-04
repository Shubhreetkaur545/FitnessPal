package com.example.healthapp;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;

public class MainActivity extends AppCompatActivity {


    Button button1,button2;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        Toolbar toolbar = findViewById(R.id.toolBar);
        setSupportActionBar(toolbar);
        button1 = findViewById(R.id.startworkout);
        button2 = findViewById(R.id.startyoga);
        button1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this,SecondActivity.class);
                startActivity(intent);
            }
        });
        button2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this,SecondActivity2.class);
                startActivity(intent);
            }
        });


    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.main,menu);
        return  true;
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        int id = item.getItemId();
        if (id== R.id.privacy){
            Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse("https://www.fitnessai.com/privacy"));
            startActivity(intent);
            return true;
        }
        if (id== R.id.terms){
            Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse("https://fitkeeperapp.com/terms-conditions-privacity/"));
            startActivity(intent);
            return true;
        }
        if (id== R.id.rate){
            try{
                startActivity(new Intent(Intent.ACTION_VIEW,Uri.parse("market://details?id=" + getPackageName())));

            }

            catch (Exception ex ){
                startActivity(new Intent(Intent.ACTION_VIEW,Uri.parse("https://play.google.com/store/apps/details?id=" + getPackageName())));

            }
            return true;}

        if (id== R.id.more){
            Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse("https://play.google.com/store/apps/details?id=musclebooster.workout.home.gym.abs.loseweight&hl=en_IN&gl=US"));
            startActivity(intent);
            return true;
        }
        if (id== R.id.share){
            Intent myIntent = new Intent(Intent.ACTION_SEND);
            myIntent.setType("text/plain");
            String sharebody = "Most Effective Fitness App \n Effective Workouts and Nutritional Tips \n Download Now \n" + "https://play.google.com/store/apps/details?id=com.example.healthapp&hl=en";
            String sharehub = "FitnessPal";
            myIntent.putExtra(Intent.EXTRA_SUBJECT,sharehub);
            myIntent.putExtra(Intent.EXTRA_TEXT,sharebody);
            startActivity(Intent.createChooser(myIntent,"share using"));
            return true;
        }
        return true;
    }

    public void cardioworkout(View view) {
        Intent intent = new Intent(MainActivity.this,SecondActivity.class);
        startActivity(intent);
    }

    public void yogaroutine(View view) {
        Intent intent = new Intent(MainActivity.this,SecondActivity2.class);
        startActivity(intent);
    }

    public void food(View view) {
        Intent intent =new Intent(MainActivity.this,FoodActivity.class);
        startActivity(intent);
    }


    public void userprofile(View view) {
        Intent intent = new Intent(MainActivity.this,UserprofileActivity.class);
        startActivity(intent);
    }
}

