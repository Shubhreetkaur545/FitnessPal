package com.example.healthapp;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;

public class SecondActivity extends AppCompatActivity {

    int[] newArray;





    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_second);
        Toolbar toolbar = findViewById(R.id.toolBar);
        setSupportActionBar(toolbar);

        newArray = new int[]{
                R.id.mountain_pose,R.id.rocket_pose,R.id.jump_pose,R.id.burpees_pose,R.id.dumbell_pose,
                R.id.shoulder_pose,R.id.squatjumps_pose,R.id.bycycle_pose,R.id.spot_pose,R.id.squats_pose,

        };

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
            Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse("https://play.google.com/store/apps/details?id=homeworkout.homeworkouts.noequipment&hl=en&gl=US"));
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





    public void Imagebuttonclicked(View view) {
        for(int i = 0;i<newArray.length;i++){

            if(view.getId()==newArray[i]){

                int value = i+1;
                Log.i("FIRST",String.valueOf(value));
                Intent intent = new Intent(SecondActivity.this,ThirdActivity.class);
                intent.putExtra("value",String.valueOf(value));
                startActivity(intent);

            }



        }




    }
}