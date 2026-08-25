/**
 * JJML
 * Joseph de Jesús Marroquin de Leon
 */
package com.example.appcalculadora;

import android.os.Bundle;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import android.widget.EditText;
import android.widget.TextView;
import android.view.View;

/**
 * Clase principal que gestiona la suma de dos números.
 */
public class MainActivity extends AppCompatActivity {

    // Variables para los componentes de la interfaz
    private EditText et1;
    private EditText et2;
    private TextView tv1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        // Enlazar componentes Java con las vistas del XML
        et1 = findViewById(R.id.et1);
        et2 = findViewById(R.id.et2);
        tv1 = findViewById(R.id.tv1);
    }

    /**
     * Realiza la suma de los valores ingresados
     */
    public void sumar(View view) {
        String valor1 = et1.getText().toString();
        String valor2 = et2.getText().toString();

            int nro1 = Integer.parseInt(valor1);
            int nro2 = Integer.parseInt(valor2);
            int suma = nro1 + nro2;

            // Mostrar resultado en pantalla
            tv1.setText(String.valueOf(suma));
    }
}