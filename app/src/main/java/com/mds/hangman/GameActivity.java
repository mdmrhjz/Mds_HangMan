package com.mds.hangman;

import android.os.Bundle;
import android.text.InputFilter;
import android.text.Spanned;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.mds.hangman.HangMan.Crypt;
import com.mds.hangman.HangMan.Utils;

public class GameActivity extends AppCompatActivity {

    EditText inputTextGame;
    TextView dashTextGame;
    TextView triesLeftGame;
    TextView lettersUsedTextView;
    TextView gameStatus;
    Button submitBtnGame;
    private String currentInputValue;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_game);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        inputTextGame = findViewById(R.id.inputTextGame);
        dashTextGame = findViewById(R.id.dashTextGame);
        triesLeftGame = findViewById(R.id.triesLeftGame);
        submitBtnGame = findViewById(R.id.submitBtnGame);
        lettersUsedTextView = findViewById(R.id.lettersUsedTextView);
        gameStatus = findViewById(R.id.gameStatus);

        initializeTheGame();

        inputTextGame.setFilters(new InputFilter[]{
                new InputFilter.LengthFilter(1),
                new InputFilter() {
                    @Override
                    public CharSequence filter(CharSequence source, int start, int end, Spanned dest, int dstart, int dend) {
                        if (source.length() == 0 || source == null) {
                            return null;
                        }

                        char c = source.charAt(0);
                        if (Character.isLetter(c)) {
                            return Character.isLowerCase(c) ? String.valueOf(Character.toUpperCase(c)) : null;
                        }

                        return "";
                    }
                }
        });

        submitBtnGame.setOnClickListener(v -> {
            // Reset Guessed Word String
            if (!inputTextGame.getText().toString().isEmpty()) {
                // Get current Input Value
                currentInputValue = inputTextGame.getText().toString();

                // Operate using the value
                String message = Utils.performOperation(currentInputValue);
                gameStatus.setText(message);


                // Generate and set new DashedWord & Tries Left
                dashTextGame.setText(Utils.generate_DashedWord_And_GuessedWord());
                triesLeftGame.setText(String.valueOf(Utils.getRemainingAttempts()));

                // Clear the input value after operating on it
                inputTextGame.setText(null);

                // Set used letters
                lettersUsedTextView.setText(Utils.generateGuessedLetters());

                // Disable the button and input text completely, if Won OR Game Over
                if (Utils.getRemainingAttempts() == 0 || Utils.hasWonTheGame()) {
                    submitBtnGame.setEnabled(false);
                    inputTextGame.setText(null);
                    inputTextGame.setEnabled(false);

                    String endMessage = Utils.hasWonTheGame() ? "You Won!" : "You Lost!\n\n The correct Word is: " + Utils.getSecretWord().toUpperCase();
                    EndActivity endActivity = new EndActivity(this, endMessage, this);
                    endActivity.setCancelable(false);
                    endActivity.show();
                }

            } else {
                Toast.makeText(this, "Please input a Character!", Toast.LENGTH_SHORT).show();
            }
        });
    }

    public void initializeTheGame() {
        Utils.resetTheGame();

        gameStatus.setText(null);
        lettersUsedTextView.setText(null);
        dashTextGame.setText(Utils.generate_DashedWord_And_GuessedWord());
        triesLeftGame.setText(String.valueOf(Utils.getRemainingAttempts()));

        inputTextGame.setEnabled(true);
        submitBtnGame.setEnabled(true);
    }
}