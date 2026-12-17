package com.example.madpracticals;

import android.app.Activity;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import java.util.ArrayList;


public class MainActivity extends Activity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.practical02);

        EditText number1 = findViewById(R.id.textbox1);
        EditText number2 = findViewById(R.id.textbox2);
        Button addbtn = findViewById(R.id.ClickAddition);
        Button subbtn = findViewById(R.id.ClickSubtraction);
        TextView res = findViewById(R.id.displayText);
        Button histbtn = findViewById(R.id.ClickHistory);
        TextView histtext = findViewById(R.id.displayHistory);
        Button clearbtn = findViewById(R.id.ClickClear);
        Button mulbtn = findViewById(R.id.ClickMultiply);
        Button divbtn = findViewById(R.id.ClickDivide);

        ArrayList<String> hist = new ArrayList<>();

        addbtn.setOnClickListener(v -> {
            String s = "";
            int num1 = Integer.parseInt(number1.getText().toString());
            int num2 = Integer.parseInt(number2.getText().toString());
            s += String.valueOf(num1);
            s += '+';
            s += String.valueOf(num2);
            s += '=';
            int result = num1+num2;
            s += String.valueOf(result);
            res.setText(String.valueOf(result));
            hist.add(s);
        });

        subbtn.setOnClickListener(v -> {
            String s = "";
            int num1 = Integer.parseInt(number1.getText().toString());
            int num2 = Integer.parseInt(number2.getText().toString());
            s += String.valueOf(num1);
            s += '-';
            s += String.valueOf(num2);
            s += '=';
            int result = num1-num2;
            s += String.valueOf(result);
            res.setText(String.valueOf(result));
            hist.add(s);
        });

        mulbtn.setOnClickListener(v -> {
            String s = "";
            int num1 = Integer.parseInt(number1.getText().toString());
            int num2 = Integer.parseInt(number2.getText().toString());
            s += String.valueOf(num1);
            s += '*';
            s += String.valueOf(num2);
            s += '=';
            int result = num1*num2;
            s += String.valueOf(result);
            res.setText(String.valueOf(result));
            hist.add(s);
        });
        divbtn.setOnClickListener(v -> {
            String s = "";
            int num1 = Integer.parseInt(number1.getText().toString());
            int num2 = Integer.parseInt(number2.getText().toString());
            s += String.valueOf(num1);
            s += '/';
            s += String.valueOf(num2);
            s += '=';
            int result = num1/num2;
            s += String.valueOf(result);
            res.setText(String.valueOf(result));
            hist.add(s);
        });

        histbtn.setOnClickListener(v -> {
            String curr = "";
            for(String i : hist){
                curr += i + '\n';
            }
            histtext.setText(curr);
        });

        clearbtn.setOnClickListener(v -> {
            histtext.setText("");
            hist.clear();

        });


    }
}
 