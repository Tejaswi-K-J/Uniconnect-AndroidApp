package com.example.uniconnect;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.google.firebase.firestore.FirebaseFirestore;

import java.util.List;

public class ManageEventsAdapter extends RecyclerView.Adapter<ManageEventsAdapter.ViewHolder> {

    private List<EventModel> eventList;
    private Context context;
    private FirebaseFirestore db = FirebaseFirestore.getInstance();

    public ManageEventsAdapter(List<EventModel> eventList, Context context) {
        this.eventList = eventList;
        this.context = context;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.event_item_manage, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        EventModel item = eventList.get(position);

        holder.title.setText(item.getTitle());
        holder.description.setText(item.getDescription());
        holder.date.setText("Date: " + item.getDate());

        holder.btnDelete.setOnClickListener(v -> {
            db.collection("events")
                    .document(item.getId())
                    .delete()
                    .addOnSuccessListener(aVoid -> {
                        eventList.remove(position);
                        notifyItemRemoved(position);
                        notifyItemRangeChanged(position, eventList.size());
                        Toast.makeText(context, "Event Deleted", Toast.LENGTH_SHORT).show();
                    });
        });
    }

    @Override
    public int getItemCount() {
        return eventList.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {

        TextView title, description, date;
        Button btnDelete;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);

            title = itemView.findViewById(R.id.manageEventTitle);
            description = itemView.findViewById(R.id.manageEventDesc);
            date = itemView.findViewById(R.id.manageEventDate);
            btnDelete = itemView.findViewById(R.id.btnDeleteEvent);
        }
    }
}
