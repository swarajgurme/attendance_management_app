package com.example.myapplication;
import java.util.Locale;
import androidx.appcompat.app.AppCompatActivity;
import android.widget.Button;
import android.widget.EditText;
import android.speech.tts.TextToSpeech;
import android.view.View;
import android.os.Bundle;

public class MainActivity extends AppCompatActivity
{
    Button b;
    EditText t1;
    TextToSpeech tt;
    public void onCreate(Bundle savedInstanceState)
    {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity);
        b=findViewById(R.id.btn);
        t1=findViewById(R.id.t1);
        tt=new TextToSpeech(this,new TextToSpeech.OnInitListener()
        {
            public void onInit(int status)
            {
               if(status!=TextToSpeech.ERROR)
               {
                   tt.setLanguage(Locale.US);
               }
            }
        });
    }
    public void convert(View view)
    {
        String speaks=t1.getText().toString();
        tt.speak(speaks,TextToSpeech.QUEUE_FLUSH,null);

    }
    public void onPause()
    {
        if(tt==null)
        {
            tt.stop();
            tt.shutdown();
        }
        super.onPause();
    }
}