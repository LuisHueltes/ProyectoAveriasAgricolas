package com.example.averiasagricolas.view;

import android.os.Bundle;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.averiasagricolas.R;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;

public class MainActivity extends AppCompatActivity {

    private TextView tvNombreUsuario;
    private FloatingActionButton fabAgregarMaquina;
    private FirebaseAuth mAuth;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        mAuth = FirebaseAuth.getInstance();

        tvNombreUsuario = findViewById(R.id.tvNombreUsuario);
        fabAgregarMaquina = findViewById(R.id.fabAgregarMaquina);

        FirebaseUser currentUser = mAuth.getCurrentUser();
        if (currentUser != null) {
            String nombre = currentUser.getDisplayName();
            if (nombre == null || nombre.isEmpty()) {
                nombre = currentUser.getEmail();
            }
            tvNombreUsuario.setText("Bienvenido, " + nombre);
        }

        fabAgregarMaquina.setOnClickListener(v -> {
            Toast.makeText(MainActivity.this, "Sin implementar", Toast.LENGTH_SHORT).show();
        });
    }
}