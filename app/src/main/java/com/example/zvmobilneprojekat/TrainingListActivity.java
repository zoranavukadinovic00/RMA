package com.example.zvmobilneprojekat;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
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
        }
    }

    private void initializeViews() {
        recyclerView = findViewById(R.id.recyclerViewTrainings);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        trainingManager = new TrainingManager(this);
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