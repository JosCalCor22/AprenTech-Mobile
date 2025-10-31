package com.example.aprentech; // (O el nombre de paquete que hayas elegido)

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast; // Importante: para mostrar mensajes

public class MainActivity extends AppCompatActivity {

    // 1. Definir los datos correctos (nuestro login predeterminado)
    private final String EMAIL_CORRECTO = "admin@aprentech.com";
    private final String PASS_CORRECTO = "password123";

    // 2. Declarar las variables para los elementos de la UI
    private EditText etEmail;
    private EditText etPassword;
    private Button btnLogin;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // 3. Enlazar las variables con los IDs del XML
        etEmail = findViewById(R.id.etEmail);
        etPassword = findViewById(R.id.etPassword);
        btnLogin = findViewById(R.id.btnLogin);

        // 4. Configurar el "escuchador" de clics para el botón
        btnLogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Esto se ejecuta CADA VEZ que se presiona el botón
                validarLogin();
            }
        });
    }

    /**
     * Método que valida las credenciales ingresadas por el usuario.
     */
    private void validarLogin() {
        // 5. Obtener el texto que el usuario escribió
        String emailIngresado = etEmail.getText().toString();
        String passwordIngresada = etPassword.getText().toString();

        // 6. Comparar con nuestros datos predeterminados
        if (emailIngresado.equals(EMAIL_CORRECTO) && passwordIngresada.equals(PASS_CORRECTO)) {
            // Éxito
            mostrarMensaje("¡Login Exitoso! Bienvenido.");

            // Aquí es donde, en un futuro, navegarías a la siguiente pantalla (HomeActivity)

        } else {
            // Error
            mostrarMensaje("Error: Email o contraseña incorrectos.");
        }
    }

    /**
     * Muestra un mensaje corto (Toast) en la pantalla.
     * @param mensaje El texto a mostrar.
     */
    private void mostrarMensaje(String mensaje) {
        Toast.makeText(this, mensaje, Toast.LENGTH_SHORT).show();
    }
}