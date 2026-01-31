package com.example.myapplication;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

public class MainActivity extends AppCompatActivity {

    private TextView tvResult;

    // Toán tử đang chọn
    private Button selectedOp = null;

    // Biến tính toán
    private double firstNumber = 0;
    private String operator = "";
    private boolean isNewInput = true;   // để ghi đè số cũ khi nhập số mới

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        tvResult = findViewById(R.id.tvResult);


        int[] numberIds = {
                R.id.btn0, R.id.btn1, R.id.btn2, R.id.btn3, R.id.btn4,
                R.id.btn5, R.id.btn6, R.id.btn7, R.id.btn8, R.id.btn9
        };

        View.OnClickListener numberClick = v -> {
            Button b = (Button) v;
            String digit = b.getText().toString();

            if (isNewInput || tvResult.getText().toString().equals("0")) {
                tvResult.setText(digit);
                isNewInput = false;
            } else {
                tvResult.append(digit);
            }
        };

        for (int id : numberIds) {
            findViewById(id).setOnClickListener(numberClick);
        }


        findViewById(R.id.btnDot).setOnClickListener(v -> {
            if (!tvResult.getText().toString().contains(".")) {
                tvResult.append(".");
            }
        });

        findViewById(R.id.btnC).setOnClickListener(v -> {
            tvResult.setText("0");
            isNewInput = true;
        });



        findViewById(R.id.btnAC).setOnClickListener(v -> {
            tvResult.setText("0");
            firstNumber = 0;
            operator = "";
            isNewInput = true;
            clearOperatorUI();
        });


        findViewById(R.id.btnSign).setOnClickListener(v -> {
            double value = Double.parseDouble(tvResult.getText().toString());
            value = -value;
            tvResult.setText(removeZero(value));
        });


        findViewById(R.id.btnPercent).setOnClickListener(v -> {
            double value = Double.parseDouble(tvResult.getText().toString());
            value = value / 100.0;
            tvResult.setText(removeZero(value));
        });


        setOperatorButton(R.id.btnPlus, "+");
        setOperatorButton(R.id.btnMinus, "-");
        setOperatorButton(R.id.btnMul, "×");
        setOperatorButton(R.id.btnDiv, "÷");

        // =
        findViewById(R.id.btnEquals).setOnClickListener(v -> calculateResult());
    }

    private void setOperatorButton(int btnId, String op) {
        Button btn = findViewById(btnId);

        btn.setOnClickListener(v -> {
            highlightOperator(btn);

            firstNumber = Double.parseDouble(tvResult.getText().toString());
            operator = op;
            isNewInput = true;
        });
    }


    private void highlightOperator(Button btn) {
        clearOperatorUI();

        selectedOp = btn;


        btn.setBackgroundColor(0xFFFFFFFF);   // nền trắng
        btn.setTextColor(0xFFFF9500);         // cam
    }

    private void clearOperatorUI() {
        if (selectedOp != null) {
            // trả lại màu cam
            selectedOp.setBackgroundColor(0xFFFF9500);
            selectedOp.setTextColor(0xFFFFFFFF);
        }
        selectedOp = null;
    }


    private void calculateResult() {
        if (operator.isEmpty()) return;

        double secondNumber = Double.parseDouble(tvResult.getText().toString());
        double result = 0;

        switch (operator) {
            case "+":
                result = firstNumber + secondNumber;
                break;
            case "-":
                result = firstNumber - secondNumber;
                break;
            case "×":
                result = firstNumber * secondNumber;
                break;
            case "÷":
                if (secondNumber == 0) {
                    tvResult.setText("Error");
                    return;
                }
                result = firstNumber / secondNumber;
                break;
        }

        tvResult.setText(removeZero(result));
        operator = "";
        clearOperatorUI();
        isNewInput = true;
    }


    private String removeZero(double value) {
        if (value == (long) value)
            return String.valueOf((long) value);
        return String.valueOf(value);
    }
}
