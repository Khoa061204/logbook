package com.example.todolist;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.text.SimpleDateFormat;
import java.util.List;
import java.util.Locale;

public class TaskAdapter extends RecyclerView.Adapter<TaskAdapter.TaskViewHolder> {
    private List<Task> tasks;
    private SimpleDateFormat dateFormat;

    public TaskAdapter(List<Task> tasks) {
        this.tasks = tasks;
        this.dateFormat = new SimpleDateFormat("EEE MMM dd", Locale.getDefault());
    }

    @NonNull
    @Override
    public TaskViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_task, parent, false);
        return new TaskViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull TaskViewHolder holder, int position) {
        Task task = tasks.get(position);
        holder.taskTitle.setText(task.getTitle());
        holder.taskDeadline.setText("Due on: " + dateFormat.format(task.getDeadline()));
        
        int daysLeft = task.getDuration();
        String durationText = daysLeft > 0 ? 
            "#Days left: " + daysLeft : 
            "Task is overdue!";
        holder.taskDuration.setText(durationText);
        
        holder.taskDescription.setText("Details: " + task.getDescription());
    }

    @Override
    public int getItemCount() {
        return tasks.size();
    }

    public void updateTasks(List<Task> newTasks) {
        tasks = newTasks;
        notifyDataSetChanged();
    }

    static class TaskViewHolder extends RecyclerView.ViewHolder {
        TextView taskTitle;
        TextView taskDeadline;
        TextView taskDuration;
        TextView taskDescription;

        TaskViewHolder(View itemView) {
            super(itemView);
            taskTitle = itemView.findViewById(R.id.taskTitle);
            taskDeadline = itemView.findViewById(R.id.taskDeadline);
            taskDuration = itemView.findViewById(R.id.taskDuration);
            taskDescription = itemView.findViewById(R.id.taskDescription);
        }
    }
}