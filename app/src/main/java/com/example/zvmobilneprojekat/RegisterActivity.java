package com.example.zvmobilneprojekat;


import android.os.Bundle;
import android.text.TextUtils;
import android.util.Patterns;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class RegisterActivity extends AppCompatActivity {

    EditText firstName, lastName, email, newUsername, newPassword;
    Button btnRegisterUser;
    UserManager manager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);
        manager=new UserManager(getApplicationContext());
        firstName     = findViewById(R.id.firstName);
        lastName      = findViewById(R.id.lastName);
        email         = findViewById(R.id.email);
        newUsername   = findViewById(R.id.newUsername);
        newPassword   = findViewById(R.id.newPassword);
        btnRegisterUser = findViewById(R.id.btnRegisterUser);

        btnRegisterUser.setOnClickListener(v -> {
            String f = firstName.getText().toString().trim();
            String l = lastName.getText().toString().trim();
            String e = email.getText().toString().trim();
            String u = newUsername.getText().toString().trim();
            String p = newPassword.getText().toString();

            if (TextUtils.isEmpty(f)) { firstName.setError("Obavezno"); return; }
            if (TextUtils.isEmpty(l)) { lastName.setError("Obavezno"); return; }
            if (TextUtils.isEmpty(e)) { email.setError("Obavezno"); return; }
            if (!Patterns.EMAIL_ADDRESS.matcher(e).matches()) { email.setError("Neispravan email"); return; }
            if (TextUtils.isEmpty(u)) { newUsername.setError("Obavezno"); return; }
            if (TextUtils.isEmpty(p)) { newPassword.setError("Obavezno"); return; }

            if(manager.register(u,e,p,f,l))
            {
                Toast.makeText(this, "Uspešna registracija!", Toast.LENGTH_SHORT).show();

            }else{
                Toast.makeText(this, "Neuspesna registracija!", Toast.LENGTH_SHORT).show();

            }

            finish();
        });
    }
}
