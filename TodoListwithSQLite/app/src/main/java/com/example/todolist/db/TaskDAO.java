package com.example.todolist.db;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import com.example.todolist.Task;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class TaskDAO {
    private SQLiteDatabase database;
    private DatabaseHelper dbHelper;

    public TaskDAO(Context context) {
        dbHelper = new DatabaseHelper(context);
    }

    public void open() {
        database = dbHelper.getWritableDatabase();
    }

    public void close() {
        dbHelper.close();
    }

    public long insertTask(Task task) {
        ContentValues values = new ContentValues();
        values.put(DatabaseHelper.COLUMN_TITLE, task.getTitle());
        values.put(DatabaseHelper.COLUMN_DEADLINE, task.getDeadline().getTime());
        values.put(DatabaseHelper.COLUMN_DESCRIPTION, task.getDescription());

        return database.insert(DatabaseHelper.TABLE_TASKS, null, values);
    }

    public List<Task> getAllTasks() {
        List<Task> tasks = new ArrayList<>();

        Cursor cursor = database.query(
                DatabaseHelper.TABLE_TASKS,
                null,
                null,
                null,
                null,
                null,
                DatabaseHelper.COLUMN_DEADLINE + " ASC"
        );

        cursor.moveToFirst();
        while (!cursor.isAfterLast()) {
            Task task = cursorToTask(cursor);
            tasks.add(task);
            cursor.moveToNext();
        }
        cursor.close();

        return tasks;
    }

    public boolean deleteTask(long taskId) {
        return database.delete(DatabaseHelper.TABLE_TASKS,
                DatabaseHelper.COLUMN_ID + " = " + taskId,
                null) > 0;
    }

    private Task cursorToTask(Cursor cursor) {
        String title = cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.COLUMN_TITLE));
        long deadline = cursor.getLong(cursor.getColumnIndexOrThrow(DatabaseHelper.COLUMN_DEADLINE));
        String description = cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.COLUMN_DESCRIPTION));
        
        Task task = new Task(title, new Date(deadline), description);
        task.setId(cursor.getLong(cursor.getColumnIndexOrThrow(DatabaseHelper.COLUMN_ID)));
        return task;
    }
}