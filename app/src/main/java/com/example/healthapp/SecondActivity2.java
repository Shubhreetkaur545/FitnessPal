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

public class SecondActivity2 extends AppCompatActivity {
    int[] newArray2;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_second2);
        Toolbar toolbar = findViewById(R.id.toolBar);
        setSupportActionBar(toolbar);
        newArray2 = new int[]{
                R.id.pose1,R.id.treepose,R.id.cowface,R.id.childpose,R.id.supine,R.id.catpose,R.id.downwarddog,
                R.id.cowpose,R.id.plankpose,R.id.cobrapose,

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

    public void ImageButton(View view) {
        for(int i=0;i<newArray2.length;i++){
            if(view.getId() == newArray2[i] ){
                int value2 = i+1;
                Log.i("FIRST",String.valueOf(value2));
                Intent intent =new Intent(SecondActivity2.this,ThirdActivity2.class);
                intent.putExtra("value2",String.valueOf(value2));
                startActivity(intent);
            }
        }



    }
}