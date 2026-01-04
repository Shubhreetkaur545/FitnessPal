package com.example.healthapp;

import androidx.appcompat.app.AppCompatActivity;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

public class ThirdActivity2 extends AppCompatActivity {
    String buttonvalue2;
    Button startbtn2;
    private CountDownTimer countDownTimer2;
    TextView mtextview2;
    private boolean MTimeRunning2;
    private long MTimeLeftinmills2;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_third3);
        Intent intent = getIntent();
        buttonvalue2 =intent.getStringExtra("value2");
        int intvalue2 = Integer.valueOf(buttonvalue2);
        switch(intvalue2){
            case 1:
                setContentView(R.layout.activity_pose1);
                break;
            case 2:
                setContentView(R.layout.activity_treepose);
                break;
            case 3:
                setContentView(R.layout.activity_cowface);
                break;
            case 4:
                setContentView(R.layout.activity_childpose);
                break;
            case 5:
                setContentView(R.layout.activity_supine);
                break;
            case 6:
                setContentView(R.layout.activity_catpose);
                break;
            case 7:
                setContentView(R.layout.activity_downwarddog);
                break;
            case 8:
                setContentView(R.layout.activity_cowpose);
                break;
            case 9:
                setContentView(R.layout.activity_plankpose);
                break;
            case 10:
                setContentView(R.layout.activity_cobrapose);
                break;

        }
        startbtn2 = findViewById(R.id.startbutton);
        mtextview2 = findViewById(R.id.time);
        startbtn2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if(MTimeRunning2){
                    stoptimer2();

                }
                else{
                    startTimer2();

                }
            }
        });

    }
    private void stoptimer2(){
        countDownTimer2.cancel();
        MTimeRunning2 = false;
        startbtn2.setText("START");
    }
    private void startTimer2(){
        final CharSequence value2 = mtextview2.getText();
        String n1 = value2.toString();
        String n2 = n1.substring(0,2);
        String n3 = n1.substring(3,5);
        final int number2 = Integer.valueOf(n2) * 60 + Integer.valueOf(n3);
        MTimeLeftinmills2 = number2 *1000;
        countDownTimer2 = new CountDownTimer(MTimeLeftinmills2,1000) {
            @Override
            public void onTick(long millisUntilFinished) {
                MTimeLeftinmills2 = millisUntilFinished;
                updateTimer2();

            }

            @Override
            public void onFinish() {
                int newvalue2 = Integer.valueOf(buttonvalue2) + 1;
                if(newvalue2 <= 10){
                    Intent intent = new Intent(ThirdActivity2.this,ThirdActivity2.class);
                    intent.addFlags(intent.FLAG_ACTIVITY_CLEAR_TASK);
                    intent.putExtra("value2",String.valueOf(newvalue2));
                    startActivity(intent);

                    }
                else{
                    newvalue2 = 1;
                    Intent intent = new Intent(ThirdActivity2.this,ThirdActivity2.class);
                    intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TASK);
                    intent.putExtra("value2",String.valueOf(newvalue2));
                    startActivity(intent);

                    }

                }
            }.start();
        startbtn2.setText("PAUSE");
        MTimeRunning2 = true;
    }
    private  void updateTimer2(){
        int min =(int) MTimeLeftinmills2/60000;
        int sec =(int) MTimeLeftinmills2%60000 /1000;

        String timeLeftText2 = "";
        if(min <10){
            timeLeftText2 = "0";

        }
        timeLeftText2 =timeLeftText2 + min + ":";
        if(sec<10){
            timeLeftText2 += "0";

        }
        timeLeftText2 +=sec ;
        mtextview2.setText(timeLeftText2);
    }

    /**
     * Called when the activity has detected the user's press of the back
     * key. The {@link #getOnBackPressedDispatcher() OnBackPressedDispatcher} will be given a
     * chance to handle the back button before the default behavior of
     * {@link Activity#onBackPressed()} is invoked.
     *
     * @see #getOnBackPressedDispatcher()
     * @deprecated This method has been deprecated in favor of using the
     * {@link OnBackPressedDispatcher} via {@link #getOnBackPressedDispatcher()}.
     * The OnBackPressedDispatcher controls how back button events are dispatched
     * to one or more {@link OnBackPressedCallback} objects.
     */
    @Override
    public void onBackPressed() {
        super.onBackPressed();
    }
}