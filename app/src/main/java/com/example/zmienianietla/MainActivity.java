package com.example.zmienianietla;

import android.content.Context;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AppCompatDelegate;
import androidx.appcompat.widget.SwitchCompat;
import androidx.core.content.ContextCompat;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

public class MainActivity extends AppCompatActivity {

    public ImageView bgImage;
    public TextView tvText;
    public Button btnChangeText;
    public Button btnChangeColor;
    public Button btnChangeBg;
    public  SwitchCompat switchNight;


    public String[] texts = {
            "dobra",
            "ocena",
            "pięknie",
            "prosze :D"
    };
    public int kit = 0;

    public int[] colorIds = {
            R.color.text_color,
            R.color.text_opt2,
            R.color.text_opt3
    };
    public int kik= 0;
    public int[] tlad = {
            R.drawable.tlo,
            R.drawable.tlo2
    };
    public int kitd = 0;
    public SharedPreferences sharedPreferences;
    public static  final String PREFS_NAME="AppPrefs";
    public static final String KEY_COLOR_INDEX = "color_index";

    public void applyTextColor(){
        int color = ContextCompat.getColor(this,colorIds[kik]);
        tvText.setTextColor(color);
    }


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        bgImage = findViewById(R.id.bgImage);
        tvText = findViewById(R.id.tvText);
        btnChangeText = findViewById(R.id.btnChangeText);
        btnChangeBg = findViewById(R.id.btnChangeBg);
        btnChangeColor = findViewById(R.id.btnChangecolor);
        switchNight = findViewById(R.id.switchNight);
        sharedPreferences = getSharedPreferences(PREFS_NAME,MODE_PRIVATE);
        kik = sharedPreferences.getInt(KEY_COLOR_INDEX,0);
        applyTextColor();
        tvText.setText(texts[kik]);

        int currentNightMode = getResources().getConfiguration().uiMode & Configuration.UI_MODE_NIGHT_MASK;
        switchNight.setChecked(currentNightMode == Configuration.UI_MODE_NIGHT_YES);

        btnChangeText.setOnClickListener(v->{
            kit=(kit+1) % texts.length;
            tvText.setText(texts[kit]);
        });
        btnChangeColor.setOnClickListener(v->{
            kik=(kik+1) % colorIds.length;
            applyTextColor();
            SharedPreferences.Editor ediotr = sharedPreferences.edit();
            ediotr.putInt(KEY_COLOR_INDEX,kik);
            ediotr.apply();

            });
                btnChangeBg.setOnClickListener(v -> {
                    kitd=(kitd+1)%tlad.length;
                    bgImage.setImageResource(tlad[kitd]);
                });

                switchNight.setOnCheckedChangeListener(((buttonView, isChecked) -> {
                    if(isChecked){
                        AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_YES);
                    }else {
                        AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO);
                    }
                }));










        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }



}


