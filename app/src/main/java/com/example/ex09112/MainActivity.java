package com.example.ex09112;

import android.os.Bundle;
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
            double operand1 = Double.parseDouble(etOperand1.getText().toString());
            double operand2 = Double.parseDouble(etOperand2.getText().toString());

            if(id == R.id.miAdd)
            {
                String result = String.valueOf(operand1 + operand2);
                tvResult.setText(String.format(result, "%.2f"));
            }
            else if(id == R.id.miSub)
            {
                String result = String.valueOf(operand1 - operand2);
                tvResult.setText(String.format(result, "%.2f"));
            }
            else if(id == R.id.miMul)
            {
                String result = String.valueOf(operand1 * operand2);
                tvResult.setText(String.format(result, "%.2f"));
            }
            else if(id == R.id.miDiv)
            {
                if(operand2 == 0)
                {
                    Toast.makeText(this, "Divisior cannot be 0!", Toast.LENGTH_SHORT).show();
                }
                else
                {
                    String result = String.valueOf(operand1 / operand2);
                    tvResult.setText(String.format(result, "%.2f"));
                }
            }

        }

        return super.onOptionsItemSelected(item);
    }

//    public String truncate(double n)
//    {
//
//    }
    public boolean validNumber(EditText et)
    {
        String t = et.getText().toString();
        if(t.isEmpty())
        {
            Toast.makeText(this, "Enter a valid number!", Toast.LENGTH_SHORT).show();
            return false;
        }

        int index = 0;
        int len = t.length();

        if(t.charAt(index) == '-')
        {
            if(len == 1)
            {
                Toast.makeText(this, "Enter a valid number!", Toast.LENGTH_SHORT).show();
                return false;
            }
            index++;
        }

        if(t.charAt(index) == '.' || t.charAt(len - 1) == '.')
        {
            Toast.makeText(this, "Enter a valid number!", Toast.LENGTH_SHORT).show();
            return false;
        }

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

        if(countDots > 1)
        {
            Toast.makeText(this, "Enter a valid number!", Toast.LENGTH_SHORT).show();
            return false;
        }

        return true;
    }
}