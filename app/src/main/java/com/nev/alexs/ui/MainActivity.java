package com.nev.alexs.ui;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.nev.alexs.R;
import com.nev.alexs.data.ImcRepository;

import java.util.Locale;

public class MainActivity extends AppCompatActivity {

    private EditText etPeso, etAltura;
    private TextView txResultado, txCategoria;
    private Button btnCalcular;

    private final ImcRepository repo =new ImcRepository();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_main);
        etPeso = findViewById(R.id.Peso);
        etAltura = findViewById(R.id.Altura);
        txResultado = findViewById(R.id.txResultado);
        txCategoria =findViewById(R.id.txCategopria);
        btnCalcular = findViewById(R.id.btnCalcular);

        findViewById(R.id.btnCalcular).setOnClickListener(view -> calcular());
    }
    private void  calcular(){
        Double peso = tryParse(etPeso.getText().toString());
        Double altura = tryParse(etAltura.getText().toString());

        if (peso == null || altura == null){
            Toast.makeText(this, "Debe completar todos los campos", Toast.LENGTH_LONG).show();
            return;
        }

        //ui -  data - dominio
        ImcRepository.Result r =repo.calcular(peso, altura);

        if (!r.ok){
            Toast.makeText(this,r.error,Toast.LENGTH_LONG).show();
            return;
        }
        // setemoas los resultados
        txResultado.setText("Resulatdo: IMC =" + String.format(Locale.US, "%2f",r.imc));
        txCategoria.setText("Categoria"+r.categoria);


    }
    private Double tryParse (String s){
        s = s. trim(); // elimina espacios al inic o al final
        if (s.isEmpty()) return null; // si el texto esta vacio devuelbe null
        try{
            return  Double.parseDouble(s);
        } catch (NumberFormatException e){
            return null;
        }
    }
}