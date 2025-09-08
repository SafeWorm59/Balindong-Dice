package com.example.diceroller;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.Random;
import android.graphics.Color;
import android.graphics.PorterDuff;

public class MainActivity extends AppCompatActivity {
    ImageView dice1, dice2;
    TextView diceResult;
    Random rand;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        dice1 = findViewById(R.id.diceImage1);
        dice2 = findViewById(R.id.diceImage2);
        diceResult = findViewById(R.id.diceResult);
        rand = new Random();

        myButtonListenerMethod();
    }

    public void myButtonListenerMethod() {
        Button button = findViewById(R.id.rollButton);
        button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                rollDiceWithAnimation(dice1);
                rollDiceWithAnimation(dice2);

                int roll1 = rand.nextInt(6) + 1;
                int roll2 = rand.nextInt(6) + 1;

                updateDiceImage(dice1, roll1);
                updateDiceImage(dice2, roll2);

                // Apply random colors
                int[] colors = {
                        Color.RED, Color.BLUE, Color.GREEN,
                        Color.MAGENTA, Color.CYAN, Color.YELLOW
                };

                int color1 = colors[rand.nextInt(colors.length)];
                int color2 = colors[rand.nextInt(colors.length)];

                // Ensure dice 1 and dice 2 don’t have the same color
                while (color1 == color2) {
                    color2 = colors[rand.nextInt(colors.length)];
                }

                setDiceColor(dice1, color1);
                setDiceColor(dice2, color2);

                diceResult.setText("You rolled " + roll1 + " + " + roll2 + " = " + (roll1 + roll2));
            }
        });
    }

    private void rollDiceWithAnimation(ImageView dice) {
        Animation rollAnim = AnimationUtils.loadAnimation(this, R.anim.shake); // use roll.xml instead of shake.xml
        dice.startAnimation(rollAnim);
    }

    private void updateDiceImage(ImageView dice, int rollResult) {
        switch (rollResult) {
            case 1:
                dice.setImageResource(R.drawable.dice1);
                break;
            case 2:
                dice.setImageResource(R.drawable.dice2);
                break;
            case 3:
                dice.setImageResource(R.drawable.dice3);
                break;
            case 4:
                dice.setImageResource(R.drawable.dice4);
                break;
            case 5:
                dice.setImageResource(R.drawable.dice5);
                break;
            case 6:
                dice.setImageResource(R.drawable.dice6);
                break;
        }
    }

    private void setDiceColor(ImageView dice, int color) {
        dice.setColorFilter(color, PorterDuff.Mode.MULTIPLY);
    }

}
