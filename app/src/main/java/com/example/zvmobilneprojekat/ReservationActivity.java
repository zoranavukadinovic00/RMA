package com.example.zvmobilneprojekat;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

public class ReservationActivity extends AppCompatActivity implements TimeSlotAdapter.OnTimeSlotClickListener {

    private TextView tvTrainingName, tvTrainingDescription;
    private RecyclerView recyclerViewTimeSlots;
    private Button btnBack;

    private Training selectedTraining;
    private User currentUser;
    private TimeSlotAdapter adapter;
    private ReservationManager reservationManager;
    private List<TimeSlot> timeSlots;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_reservation);


        selectedTraining = (Training) getIntent().getSerializableExtra("training");
        currentUser = (User) getIntent().getSerializableExtra("current_user");

        initializeViews();
        setupData();
    }

    private void initializeViews() {
        tvTrainingName = findViewById(R.id.tvTrainingName);
        tvTrainingDescription = findViewById(R.id.tvTrainingDescription);
        recyclerViewTimeSlots = findViewById(R.id.recyclerViewTimeSlots);
        btnBack = findViewById(R.id.btnBack);

        recyclerViewTimeSlots.setLayoutManager(new LinearLayoutManager(this));
        reservationManager = new ReservationManager(this);

        btnBack.setOnClickListener(v -> finish());
    }

    private void setupData() {
        if (selectedTraining != null) {
            tvTrainingName.setText(selectedTraining.getName());
            tvTrainingDescription.setText(selectedTraining.getDescription());

            generateTimeSlots();
            adapter = new TimeSlotAdapter(timeSlots, this);
            recyclerViewTimeSlots.setAdapter(adapter);
        }
    }

    private void generateTimeSlots() {
        timeSlots = new ArrayList<>();
        String[] days = {"Ponedeljak", "Utorak", "Sreda", "Četvrtak", "Petak"};
        String[] dates = {"2025-09-08", "2025-09-09", "2025-09-10", "2025-09-11", "2025-09-12"};


        int baseHour = 16;
        int trainingHour = baseHour + (selectedTraining.getId() - 1);
        String time = trainingHour + ":00";

        for (int i = 0; i < days.length; i++) {
            boolean isReserved = reservationManager.hasReservationOnDate(currentUser.getId(), dates[i]);
            timeSlots.add(new TimeSlot(days[i], dates[i], time, isReserved));
        }
    }

    @Override
    public void onTimeSlotClick(TimeSlot timeSlot) {
        if (timeSlot.isReserved()) {
            // otkazivanje - ako je već rezervisan
            reservationManager.deleteReservationByUserAndDate(currentUser.getId(), timeSlot.getDate());
            Toast.makeText(this, "Rezervacija je otkazana!", Toast.LENGTH_SHORT).show();
        } else {
            // rezervacija - ako nije rezervisan
            Reservation reservation = new Reservation(
                    currentUser.getId(),
                    selectedTraining.getId(),
                    timeSlot.getDate(),
                    timeSlot.getTime()
            );
            reservationManager.addReservation(reservation);
            Toast.makeText(this, "Uspešno rezervisano!", Toast.LENGTH_SHORT).show();
        }


        generateTimeSlots();
        adapter.updateTimeSlots(timeSlots);
    }
}