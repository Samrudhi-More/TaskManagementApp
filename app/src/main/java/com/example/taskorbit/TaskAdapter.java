package com.example.taskorbit;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class TaskAdapter extends RecyclerView.Adapter<TaskAdapter.ViewHolder> {

    private List<Task> taskList;

    public TaskAdapter(List<Task> taskList) {
        this.taskList = taskList;
    }

    @Override
    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_task, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(ViewHolder holder, int position) {
        Task task = taskList.get(position);

        holder.tvTitle.setText(task.getTitle());
        holder.tvDescription.setText(task.getDescription());
        holder.tvDeadline.setText(task.getDeadline());

        // STATUS BADGE
        String status = task.getStatus();
        holder.tvStatus.setText(status);

        if (status.equalsIgnoreCase("completed")) {
            holder.tvStatus.setBackgroundResource(R.drawable.bg_status_completed);
            holder.btnComplete.setVisibility(View.GONE);
        } else if (status.equalsIgnoreCase("pending")) {
            holder.tvStatus.setBackgroundResource(R.drawable.bg_status_pending);
            holder.btnComplete.setVisibility(View.VISIBLE);
        } else {
            holder.tvStatus.setBackgroundResource(R.drawable.bg_status_late);
            holder.btnComplete.setVisibility(View.VISIBLE);
        }

        holder.btnComplete.setOnClickListener(v -> {
            task.setStatus("Completed");
            notifyItemChanged(position);
        });
    }

    @Override
    public int getItemCount() {
        return taskList.size();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {

        TextView tvTitle, tvDescription, tvDeadline, tvStatus;
        Button btnComplete;

        ViewHolder(View itemView) {
            super(itemView);

            tvTitle = itemView.findViewById(R.id.tvTitle);
            tvDescription = itemView.findViewById(R.id.tvDescription);
            tvDeadline = itemView.findViewById(R.id.tvDeadline);
            tvStatus = itemView.findViewById(R.id.tvStatus);
            btnComplete = itemView.findViewById(R.id.btnComplete);
        }
    }
}
