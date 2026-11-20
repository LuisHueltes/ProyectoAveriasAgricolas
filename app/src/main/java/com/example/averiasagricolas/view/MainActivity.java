package com.example.averiasagricolas.view;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.averiasagricolas.R;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.example.averiasagricolas.modelos.Maquinaria;

public class MainActivity extends AppCompatActivity {

    private EditText etNombreMaquina, etTipoMaquina, etMarcaModelo;
    private Button btnGuardarMaquina;

    private DatabaseReference databaseReference;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        databaseReference = FirebaseDatabase.getInstance("https://proyectoappaverias-default-rtdb.europe-west1.firebasedatabase.app").getReference();

        etNombreMaquina = findViewById(R.id.etNombreMaquina);
        etTipoMaquina = findViewById(R.id.etTipoMaquina);
        etMarcaModelo = findViewById(R.id.etMarcaModelo);
        btnGuardarMaquina = findViewById(R.id.btnGuardarMaquina);

        btnGuardarMaquina.setOnClickListener(v -> guardarMaquinariaEnFirebase());
    }

    private void guardarMaquinariaEnFirebase() {
        String nombre = etNombreMaquina.getText().toString().trim();
        String tipo = etTipoMaquina.getText().toString().trim();
        String marcaModelo = etMarcaModelo.getText().toString().trim();

        if (nombre.isEmpty() || tipo.isEmpty() || marcaModelo.isEmpty()) {
            Toast.makeText(this, "Por favor, completa los datos de la máquina", Toast.LENGTH_SHORT).show();
            return;
        }

        String idMaquina = databaseReference.child("maquinaria").push().getKey();

        Maquinaria maquina = new Maquinaria(idMaquina, nombre, tipo, marcaModelo);

        if (idMaquina != null) {
            databaseReference.child("maquinaria").child(idMaquina).setValue(maquina)
                    .addOnSuccessListener(aVoid -> Toast.makeText(MainActivity.this, "¡Máquina registrada con éxito en Realtime Database!", Toast.LENGTH_SHORT).show())
                    .addOnFailureListener(e -> Toast.makeText(MainActivity.this, "Error al guardar: " + e.getMessage(), Toast.LENGTH_SHORT).show());
        }
    }
}