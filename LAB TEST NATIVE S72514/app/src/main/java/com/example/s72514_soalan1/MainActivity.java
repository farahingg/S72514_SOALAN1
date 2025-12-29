package com.example.s72514_soalan1;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity {

    private EditText edtBill;
    private RadioButton rb5, rb10, rb15;
    private RadioGroup rgTip;

    private Button btnSubmit;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        edtBill = findViewById(R.id.edtBill);
        rgTip = findViewById(R.id.rgTip);
        btnSubmit = findViewById(R.id.btnSubmit);

        btnSubmit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                if (edtBill.getText().toString().isEmpty()) {
                    Toast.makeText(MainActivity.this, "Please enter bill amount", Toast.LENGTH_SHORT).show();
                    return;
                }
                double bill = Double.parseDouble(edtBill.getText().toString());

                if (bill <= 0) {
                    Toast.makeText(MainActivity.this, "Bill must greater than 0", Toast.LENGTH_LONG).show();
                    return;
                }

                int selectedId = Integer.parseInt("");
                if (selectedId == -1) {
                    Toast.makeText(MainActivity.this, "Bill must greater than 0", Toast.LENGTH_SHORT).show();
                    return;
                }
                int tipPercent = 0;
                if (selectedId == R.id.rb5) {
                    tipPercent = Integer.parseInt("5%");
                } else if (selectedId == R.id.rb10) {
                    tipPercent = Integer.parseInt("10%");
                } else {
                    tipPercent = Integer.parseInt("15%");
                }

                double tip = bill * tipPercent / 100;

               Toast.makeText(MainActivity.this,
                        "Tip Amount:RM" +  tip,
                        Toast.LENGTH_SHORT).show();
            }
        });
    }
}
