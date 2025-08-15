package br.senai.sp.informatica.meusprodutos;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;

import androidx.appcompat.app.AppCompatActivity;

import com.example.meuprimeiroapp.R;

public class SplashScreenActive extends AppCompatActivity {
    private static final int SPLASH_DISPLAY_LENGHT = 3000; //CONSTANTE, É O TEMPO DE EXIBIÇÃO DA SPLASH
    @Override
    protected void onCreate(Bundle saveInstanceState){
        super.onCreate(saveInstanceState);
        setContentView(R.layout.activity_splash_screen);
        new Handler().postDelayed(new Runnable() {
            @Override
            public void run() {
                Intent mainIntent = new Intent(SplashScreenActive.this, HomeActivity.class);
                startActivity(mainIntent);
                finish();
            }
        },SPLASH_DISPLAY_LENGTH);
    }



}
