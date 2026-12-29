package com.example.lemonade;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.Random;

public class MainActivity extends AppCompatActivity {

    private ImageView lemonImage;
    private TextView actionText;
    private Random random;

    // 1: Tree, 2: Squeeze, 3: Drink, 4: Restart
    private int currentStep = 1;
    private int squeezeCount = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        lemonImage = findViewById(R.id.image_lemon_state);
        actionText = findViewById(R.id.text_action);
        random = new Random();
    }

    public void onLemonImageClick(View view) {
        switch (currentStep) {
            case 1:
                // الانتقال من الشجرة إلى عصر الليمونة بعدد ضغطات عشوائي (من 2 إلى 4)
                currentStep = 2;
                squeezeCount = random.nextInt(3) + 2;
                lemonImage.setImageResource(R.drawable.lemon_squeeze);
                lemonImage.setContentDescription(getString(R.string.tap_lemon_squeeze));
                actionText.setText(R.string.tap_lemon_squeeze);
                break;

            case 2:
                // إنقاص عداد العصر مع كل ضغطة حتى يصل لصفر
                squeezeCount--;
                if (squeezeCount == 0) {
                    currentStep = 3;
                    lemonImage.setImageResource(R.drawable.lemon_drink);
                    lemonImage.setContentDescription(getString(R.string.tap_lemonade_drink));
                    actionText.setText(R.string.tap_lemonade_drink);
                }
                break;

            case 3:
                // الانتقال من شرب العصير إلى الكوب الفارغ
                currentStep = 4;
                lemonImage.setImageResource(R.drawable.lemon_restart);
                lemonImage.setContentDescription(getString(R.string.tap_empty_glass));
                actionText.setText(R.string.tap_empty_glass);
                break;

            case 4:
                // إعادة البدء من شجرة الليمون
                currentStep = 1;
                lemonImage.setImageResource(R.drawable.lemon_tree);
                lemonImage.setContentDescription(getString(R.string.tap_lemon_tree));
                actionText.setText(R.string.tap_lemon_tree);
                break;
        }
    }
}