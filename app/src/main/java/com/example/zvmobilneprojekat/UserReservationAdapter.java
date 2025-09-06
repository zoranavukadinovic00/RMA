package com.example.zvmobilneprojekat;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class UserReservationAdapter extends RecyclerView.Adapter<UserReservationAdapter.ReservationViewHolder> {

    private List<Reservation> reservations;
    private TrainingManager trainingManager;
    private OnReservationActionListener listener;

    public interface OnReservationActionListener {
        void onCancelReservation(Reservation reservation);
    }

    public UserReservationAdapter(List<Reservation> reservations, TrainingManager trainingManager, OnReservationActionListener listener) {
        this.reservations = reservations;
        this.trainingManager = trainingManager;
        this.listener = listener;
    }

    @NonNull
    @Override
    public ReservationViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_user_reservation, parent, false);
        return new ReservationViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ReservationViewHolder holder, int position) {
        Reservation reservation = reservations.get(position);


        Training training = trainingManager.getTrainingById(reservation.getTrainingId());

        if (training != null) {
            holder.tvTrainingName.setText(training.getName());
            holder.tvTrainingDescription.setText(training.getDescription());
        } else {
            holder.tvTrainingName.setText("Nepoznat trening");
            holder.tvTrainingDescription.setText("");
        }

        holder.tvDate.setText(formatDate(reservation.getDate()));
        holder.tvTime.setText(reservation.getTime());

        holder.btnCancel.setOnClickListener(v -> {
            if (listener != null) {
                listener.onCancelReservation(reservation);
            }
        });
    }

    @Override
    public int getItemCount() {
        return reservations.size();
    }

    private String formatDate(String date) {

        try {
            String[] parts = date.split("-");
            return parts[2] + "." + parts[1] + "." + parts[0];
        } catch (Exception e) {
            return date;
        }
    }

    static class ReservationViewHolder extends RecyclerView.ViewHolder {
        TextView tvTrainingName, tvTrainingDescription, tvDate, tvTime;
        Button btnCancel;

        public ReservationViewHolder(@NonNull View itemView) {
            super(itemView);
            tvTrainingName = itemView.findViewById(R.id.tvTrainingName);
            tvTrainingDescription = itemView.findViewById(R.id.tvTrainingDescription);
            tvDate = itemView.findViewById(R.id.tvDate);
            tvTime = itemView.findViewById(R.id.tvTime);
            btnCancel = itemView.findViewById(R.id.btnCancel);
        }
    }
}