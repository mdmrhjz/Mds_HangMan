package com.mds.hangman;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.Objects;

public class EndActivity extends Dialog {

    private String endMessage;
    GameActivity parentActivity;
    TextView gameEndStatus;
    Button playAgainBtn;

    public EndActivity(@NonNull Context context, String endMessage, GameActivity parentActivity) {
        super(context);
        this.endMessage = endMessage;
        this.parentActivity = parentActivity;
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_end);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        Objects.requireNonNull(getWindow()).addFlags(android.view.WindowManager.LayoutParams.FLAG_DIM_BEHIND);
        getWindow().setDimAmount(0.6f);

        Objects.requireNonNull(getWindow()).setBackgroundDrawableResource(android.R.color.transparent);

        gameEndStatus = findViewById(R.id.gameEndStatus);
        gameEndStatus.setText(endMessage);

        playAgainBtn = findViewById(R.id.playAgainBtn);
        playAgainBtn.setOnClickListener(v -> {
            parentActivity.initializeTheGame();
            dismiss();
        });
    }
}