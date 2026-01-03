package com.example.calculation;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private EditText editTextFirstNumber;
    private EditText editTextSecondNumber;
    private TextView textViewOperation;
    private TextView textViewResult;
    private String currentOperation = "+";
    private boolean isFirstNumberActive = true;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        editTextFirstNumber = findViewById(R.id.editTextFirstNumber);
        editTextSecondNumber = findViewById(R.id.editTextSecondNumber);
        textViewOperation = findViewById(R.id.textViewOperation);
        textViewResult = findViewById(R.id.textViewResult);

        editTextFirstNumber.setOnFocusChangeListener(new View.OnFocusChangeListener() {
            @Override
            public void onFocusChange(View v, boolean hasFocus) {
                if (hasFocus) isFirstNumberActive = true;
            }
        });

        editTextSecondNumber.setOnFocusChangeListener(new View.OnFocusChangeListener() {
            @Override
            public void onFocusChange(View v, boolean hasFocus) {
                if (hasFocus) isFirstNumberActive = false;
            }
        });

        setupNumberButtons();
        setupOperationButtons();
        setupActionButtons();
    }

    private void setupNumberButtons() {
        int[] numberButtonIds = {
                R.id.button0, R.id.button1, R.id.button2, R.id.button3, R.id.button4,
                R.id.button5, R.id.button6, R.id.button7, R.id.button8, R.id.button9
        };

        for (int i = 0; i < numberButtonIds.length; i++) {
            Button button = findViewById(numberButtonIds[i]);
            final String number = String.valueOf(i);
            button.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    appendNumber(number);
                }
            });
        }

        Button buttonDot = findViewById(R.id.buttonDot);
        buttonDot.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                appendNumber(".");
            }
        });
    }

    private void setupOperationButtons() {
        Button buttonPlus = findViewById(R.id.buttonPlus);
        buttonPlus.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                currentOperation = "+";
                textViewOperation.setText(currentOperation);
            }
        });

        Button buttonMinus = findViewById(R.id.buttonMinus);
        buttonMinus.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                currentOperation = "-";
                textViewOperation.setText(currentOperation);
            }
        });

        Button buttonMultiply = findViewById(R.id.buttonMultiply);
        buttonMultiply.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                currentOperation = "×";
                textViewOperation.setText(currentOperation);
            }
        });

        Button buttonDivide = findViewById(R.id.buttonDivide);
        buttonDivide.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                currentOperation = "÷";
                textViewOperation.setText(currentOperation);
            }
        });
    }

    private void setupActionButtons() {
        Button buttonEquals = findViewById(R.id.buttonEquals);
        buttonEquals.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calculateResult();
            }
        });

        Button buttonClear = findViewById(R.id.buttonClear);
        buttonClear.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                clearAll();
            }
        });
    }

    private void appendNumber(String number) {
        if (isFirstNumberActive) {
            String currentText = editTextFirstNumber.getText().toString();
            editTextFirstNumber.setText(currentText + number);
        } else {
            String currentText = editTextSecondNumber.getText().toString();
            editTextSecondNumber.setText(currentText + number);
        }
    }

    private void calculateResult() {
        String strNum1 = editTextFirstNumber.getText().toString();
        String strNum2 = editTextSecondNumber.getText().toString();

        if (strNum1.isEmpty() || strNum2.isEmpty()) {
            textViewResult.setText("Ошибка: введите оба числа");
            return;
        }

        try {
            double num1 = Double.parseDouble(strNum1);
            double num2 = Double.parseDouble(strNum2);
            double result = 0;

            switch (currentOperation) {
                case "+":
                    result = num1 + num2;
                    break;
                case "-":
                    result = num1 - num2;
                    break;
                case "×":
                    result = num1 * num2;
                    break;
                case "÷":
                    if (num2 == 0) {
                        textViewResult.setText("Ошибка: деление на ноль");
                        return;
                    }
                    result = num1 / num2;
                    break;
            }

            textViewResult.setText("Результат: " + result);
        } catch (NumberFormatException e) {
            textViewResult.setText("Ошибка: неверный формат числа");
        }
    }

    private void clearAll() {
        editTextFirstNumber.setText("");
        editTextSecondNumber.setText("");
        textViewResult.setText("Результат: ");
        currentOperation = "+";
        textViewOperation.setText(currentOperation);
    }
}