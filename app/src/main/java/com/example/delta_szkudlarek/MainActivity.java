package com.example.delta_szkudlarek;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    EditText aEdit, bEdit, cEdit, wynikEdit;
    Button obliczButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        aEdit = findViewById(R.id.editTextNumberDecimal);     // a
        bEdit = findViewById(R.id.editTextNumberDecimal2);    // b
        cEdit = findViewById(R.id.editTextNumberDecimal3);    // c
        wynikEdit = findViewById(R.id.editTextNumberDecimal4); // wynik

        obliczButton = findViewById(R.id.button);

        obliczButton.setOnClickListener(v -> {

            try {
                double a = Double.parseDouble(aEdit.getText().toString());
                double b = Double.parseDouble(bEdit.getText().toString());
                double c = Double.parseDouble(cEdit.getText().toString());

                double delta = (b * b) - (4 * a * c);

                if(delta > 0){
                    double x1 = (-b - Math.sqrt(delta)) / (2*a);
                    double x2 = (-b + Math.sqrt(delta)) / (2*a);
                    wynikEdit.setText(String.format("x1 = %.2f    x2 = %.2f", x1, x2));
                }
                else if(delta == 0){
                    double x0 = -b / (2*a);
                    wynikEdit.setText(String.format("x0 = %.2f", x0));
                }
                else{
                    wynikEdit.setText("Brak miejsc zerowych");
                }

            } catch (Exception e) {
                Toast.makeText(MainActivity.this,
                        "Wpisz poprawne liczby", Toast.LENGTH_SHORT).show();
            }
        });
    }
}
