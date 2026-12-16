package com.example.ex09112;

import android.os.Bundle;
import android.util.Log;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

import java.math.BigDecimal;
import java.math.RoundingMode;


public class MainActivity extends AppCompatActivity {
EditText etOperand1;
EditText etOperand2;
TextView tvResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etOperand1 = findViewById(R.id.etOperand1);
        etOperand2 = findViewById(R.id.etOperand2);
        tvResult = findViewById(R.id.tvResult);
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.main,menu);
        return super.onCreateOptionsMenu(menu);
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        int id = item.getItemId();

        if(id == R.id.miC)
        {
            etOperand1.setText("");
            etOperand2.setText("");
            tvResult.setText("");
        }
        else if(validNumber(etOperand1) && validNumber(etOperand2))
        {
            // numbers already validated
            double operand1 = Double.parseDouble(etOperand1.getText().toString());
            double operand2 = Double.parseDouble(etOperand2.getText().toString());

            if(id == R.id.miAdd)
            {
                double result = operand1+operand2;
                tvResult.setText(truncate(result));
            }
            else if(id == R.id.miSub)
            {
                double result = operand1-operand2;
                tvResult.setText(truncate(result));
            }
            else if(id == R.id.miMul)
            {
                double result = operand1*operand2;
                tvResult.setText(truncate(result));
            }
            else if(id == R.id.miDiv)
            {
                if(operand2 == 0)
                {
                    Toast.makeText(this, "Divisor cannot be 0!", Toast.LENGTH_SHORT).show();
                }
                else
                {
                    double result = operand1/operand2;
                    tvResult.setText(truncate(result));
                }
            }

        }

        return super.onOptionsItemSelected(item);
    }

    private String truncate(double n)
    {
        Log.i("MainActivity", ""+n);
        BigDecimal bd = BigDecimal.valueOf(n).stripTrailingZeros();

        // if it has 5 digits or fewer, no need to format
        if(bd.precision() <= 5)
        {
            return String.valueOf(n);
        }


        // calculates the remaining digits / exponent for the final string.
        // precision - total number of significant (value) digits
        // scale - number of digits after the decimal point
        // precision - scale - 1 = the power of 10 of the first significant digit
        // precision - scale - 1 - 4 = account for 4 more digits since the limit is 5 significant digits
        int exponent = (bd.precision() - bd.scale() - 1) - 4;

        // truncate everything but the first 5 digits by moving the decimal point to where the 5 significant digits end
        // setScale - take the rest of the digits off (no digits after the decimal point)
        BigDecimal significand = bd.movePointLeft(exponent).setScale(0, RoundingMode.DOWN);
        return String.format("%s*10^%d", significand.toPlainString(), exponent);
    }

    private boolean validNumber(EditText et)
    {
        String t = et.getText().toString();

        // check for no input
        if(t.isEmpty())
        {
            Toast.makeText(this, "Enter a valid number!", Toast.LENGTH_SHORT).show();
            return false;
        }

        int index = 0;
        int len = t.length();

        // account for signed numbers
        if(t.charAt(index) == '-')
        {
            if(len == 1) // a standalone '-' is not a valid number
            {
                Toast.makeText(this, "Enter a valid number!", Toast.LENGTH_SHORT).show();
                return false;
            }
            index++; // if the first character is a minus (signed number), validate the number starting from the next character
        }

        // check if the number starts or ends with a decimal dot, as this is not valid input
        if(t.charAt(index) == '.' || t.charAt(len - 1) == '.')
        {
            Toast.makeText(this, "Enter a valid number!", Toast.LENGTH_SHORT).show();
            return false;
        }

        // check that the input only contains digits and up to ONE decimal dot between them
        int countDots = 0;
        char c = ' ';
        for(int i = index; i < len; i++)
        {
            c = t.charAt(i);
            if(c == '.')
            {
                countDots++;
            }
            else if(c < '0' || c > '9')
            {
                Toast.makeText(this, "Enter a valid number!", Toast.LENGTH_SHORT).show();
                return false;
            }
        }

        // there should only be no dots or one dot
        if(countDots > 1)
        {
            Toast.makeText(this, "Enter a valid number!", Toast.LENGTH_SHORT).show();
            return false;
        }

        return true;
    }
}