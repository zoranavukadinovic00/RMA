package com.example.zvmobilneprojekat;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class ProfileActivity extends AppCompatActivity implements UserReservationAdapter.OnReservationActionListener {

    private TextView tvUserName, tvUserEmail, tvUserUsername;
    private Button btnLogout, btnBack;
    private RecyclerView recyclerViewReservations;

    private User currentUser;
    private ReservationManager reservationManager;
    private TrainingManager trainingManager;
    private UserReservationAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile);

        currentUser = (User) getIntent().getSerializableExtra("current_user");

        initializeViews();
        setupUserInfo();
        loadUserReservations();
    }

    private void initializeViews() {
        tvUserName = findViewById(R.id.tvUserName);
        tvUserEmail = findViewById(R.id.tvUserEmail);
        tvUserUsername = findViewById(R.id.tvUserUsername);
        btnLogout = findViewById(R.id.btnLogout);
        btnBack = findViewById(R.id.btnBack);
        recyclerViewReservations = findViewById(R.id.recyclerViewReservations);

        recyclerViewReservations.setLayoutManager(new LinearLayoutManager(this));

        reservationManager = new ReservationManager(this);
        trainingManager = new TrainingManager(this);

        btnLogout.setOnClickListener(v -> showLogoutDialog());
        btnBack.setOnClickListener(v -> finish());
    }

    private void setupUserInfo() {
        if (currentUser != null) {
            tvUserName.setText(currentUser.getName() + " " + currentUser.getLastName());
            tvUserEmail.setText(currentUser.getEmail());
            tvUserUsername.setText("@" + currentUser.getUsername());
        }
    }

    private void loadUserReservations() {
        List<Reservation> reservations = reservationManager.getReservationsByUser(currentUser.getId());
        adapter = new UserReservationAdapter(reservations, trainingManager, this);
        recyclerViewReservations.setAdapter(adapter);
    }

    private void showLogoutDialog() {
        new AlertDialog.Builder(this)
                .setTitle("Odjava")
                .setMessage("Da li ste sigurni da se želite odjaviti?")
                .setPositiveButton("Da", (dialog, which) -> {
                    Intent intent = new Intent(this, MainActivity.class);
                    intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);
                    startActivity(intent);
                    finish();
                })
                .setNegativeButton("Ne", null)
                .show();
    }

    @Override
    public void onCancelReservation(Reservation reservation) {
        new AlertDialog.Builder(this)
                .setTitle("Otkazivanje rezervacije")
                .setMessage("Da li ste sigurni da želite da otkažete ovu rezervaciju?")
                .setPositiveButton("Da", (dialog, which) -> {
                    reservationManager.deleteReservation(reservation.getId());
                    Toast.makeText(this, "Rezervacija je otkazana!", Toast.LENGTH_SHORT).show();
                    loadUserReservations(); //
                })
                .setNegativeButton("Ne", null)
                .show();
    }
}