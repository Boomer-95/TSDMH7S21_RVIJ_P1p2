package com.example.tsdmh7s21_rvij_p1e2_1;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
private Button btn_suma;
private Button btn_resta;
private Button btn_dividir;
private Button btn_multiplicar;
private Button btn_raiz;
private Button btn_potencia;
private TextView text_respuesta;

private EditText edt_uno;
private EditText edt_dos;



    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        text_respuesta = findViewById(R.id.res);

        edt_uno = findViewById(R.id.textnum1);
        edt_dos = findViewById(R.id.numtext2);

        btn_suma = findViewById(R.id.button_sumar);
        btn_suma.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
              text_respuesta.setText(  suma(Integer.parseInt(edt_uno.getText().toString()),Integer.parseInt(edt_dos.getText().toString()) )+"" );
            }
        });

        btn_resta = findViewById(R.id.button_restar);
        btn_resta.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                text_respuesta.setText(  resta(Integer.parseInt(edt_uno.getText().toString()),Integer.parseInt(edt_dos.getText().toString()) )+"" );
            }
        });
        btn_dividir = findViewById(R.id.button_dividir);
        btn_dividir.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                text_respuesta.setText(  dividir(Integer.parseInt(edt_uno.getText().toString()),Integer.parseInt(edt_dos.getText().toString()) )+"" );
            }
        });
        btn_multiplicar = findViewById(R.id.button_multiplicar);
        btn_multiplicar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                text_respuesta.setText(  multiplicar(Integer.parseInt(edt_uno.getText().toString()),Integer.parseInt(edt_dos.getText().toString()) )+"" );
            }
        });

        btn_raiz = findViewById(R.id.button_raiz);
        btn_raiz.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                text_respuesta.setText(  raiz(Integer.parseInt(edt_uno.getText().toString()),Integer.parseInt(edt_dos.getText().toString()) )+"" );
            }
        });

        btn_potencia = findViewById(R.id.button_potencia);
        btn_potencia.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                text_respuesta.setText(  potencia(Integer.parseInt(edt_uno.getText().toString()),Integer.parseInt(edt_dos.getText().toString()) )+"" );
            }
        });





        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
    public double suma (double a, double b){
        return a+b;
    }
    public double resta (double a, double b){
        return a-b;
    }
    public double dividir (double a, double b){
        return a/b;
    }
    public double multiplicar (double a, double b){
        return a*b;
    }

    public double raiz(double a, double b) {
        return Math.pow(a, 1.0 / b);
    }

    public double potencia(double a, double b) {
        return Math.pow(a, b);
    }

}