package com.example.zvmobilneprojekat;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class TrainingAdapter extends RecyclerView.Adapter<TrainingAdapter.TrainingViewHolder> {

    private List<Training> trainings;
    private OnTrainingClickListener listener;

    public interface OnTrainingClickListener {
        void onReserveTraining(Training training);
    }

    public TrainingAdapter(List<Training> trainings, OnTrainingClickListener listener) {
        this.trainings = trainings;
        this.listener = listener;
    }

    @NonNull
    @Override
    public TrainingViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_training, parent, false);
        return new TrainingViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull TrainingViewHolder holder, int position) {
        Training training = trainings.get(position);
        holder.tvTrainingName.setText(training.getName());
        holder.tvTrainingDescription.setText(training.getDescription());

        holder.btnReserve.setOnClickListener(v -> {
            if (listener != null) {
                listener.onReserveTraining(training);
            }
        });
    }

    @Override
    public int getItemCount() {
        return trainings.size();
    }

    static class TrainingViewHolder extends RecyclerView.ViewHolder {
        TextView tvTrainingName, tvTrainingDescription;
        Button btnReserve;

        public TrainingViewHolder(@NonNull View itemView) {
            super(itemView);
            tvTrainingName = itemView.findViewById(R.id.tvTrainingName);
            tvTrainingDescription = itemView.findViewById(R.id.tvTrainingDescription);
            btnReserve = itemView.findViewById(R.id.btnReserve);
        }
    }
}