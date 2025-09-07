package com.example.zvmobilneprojekat;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class TrainingListActivity extends AppCompatActivity implements TrainingAdapter.OnTrainingClickListener {

    private RecyclerView recyclerView;
    private TrainingAdapter adapter;
    private TrainingManager trainingManager;
    private List<Training> trainings;
    private User currentUser;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_training_list);


        currentUser = (User) getIntent().getSerializableExtra("current_user");

        setupToolbar();
        initializeViews();
        loadTrainings();
    }

    private void setupToolbar() {
        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle("Dostupni treninzi");
            getSupportActionBar().setDisplayShowTitleEnabled(true);
            getSupportActionBar().setDisplayHomeAsUpEnabled(false);
        }
    }

    private void initializeViews() {
        recyclerView = findViewById(R.id.recyclerViewTrainings);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        trainingManager = new TrainingManager(this);
        Button btnTempProfile = findViewById(R.id.btnTempProfile);
        btnTempProfile.setOnClickListener(v -> {
            Intent intent = new Intent(this, ProfileActivity.class);
            intent.putExtra("current_user", currentUser);
            startActivity(intent);
        });
    }

    private void loadTrainings() {
        trainings = trainingManager.getAllTrainings();
        adapter = new TrainingAdapter(trainings, this);
        recyclerView.setAdapter(adapter);
    }

    @Override
    public void onReserveTraining(Training training) {
        Intent intent = new Intent(this, ReservationActivity.class);
        intent.putExtra("training", training);
        intent.putExtra("current_user", currentUser);
        startActivity(intent);
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.main_menu, menu);
        Log.d("TrainingList", "Menu created with " + menu.size() + " items");
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        int id = item.getItemId();

        if (id == R.id.action_profile) {
            Intent intent = new Intent(this, ProfileActivity.class);
            intent.putExtra("current_user", currentUser);
            startActivity(intent);
            return true;
        }

        return super.onOptionsItemSelected(item);
    }
}