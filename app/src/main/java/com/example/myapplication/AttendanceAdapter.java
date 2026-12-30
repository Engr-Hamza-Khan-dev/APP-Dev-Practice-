package com.example.myapplication;

import android.content.Context;
import android.database.Cursor;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

public class AttendanceAdapter extends RecyclerView.Adapter<AttendanceAdapter.AttendanceViewHolder> {

    private final Context context;
    private Cursor cursor;

    public AttendanceAdapter(Context context, Cursor cursor) {
        this.context = context;
        this.cursor = cursor;
    }

    public void swapCursor(Cursor newCursor) {
        if (cursor != null) {
            cursor.close();
        }
        cursor = newCursor;
        if (newCursor != null) {
            notifyDataSetChanged();
        }
    }

    @NonNull
    @Override
    public AttendanceViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_attendance, parent, false);
        return new AttendanceViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull AttendanceViewHolder holder, int position) {
        if (!cursor.moveToPosition(position)) {
            return;
        }

        String name = cursor.getString(cursor.getColumnIndexOrThrow(AttendanceDatabaseHelper.COL_ATT_NAME));
        String method = cursor.getString(cursor.getColumnIndexOrThrow(AttendanceDatabaseHelper.COL_ATT_METHOD));
        String status = cursor.getString(cursor.getColumnIndexOrThrow(AttendanceDatabaseHelper.COL_ATT_STATUS));
        String date = cursor.getString(cursor.getColumnIndexOrThrow(AttendanceDatabaseHelper.COL_ATT_DATE));

        holder.tvTitle.setText(date + " - " + name);
        holder.tvSubtitle.setText("Method: " + method);
        holder.tvStatus.setText(status);
    }

    @Override
    public int getItemCount() {
        return cursor == null ? 0 : cursor.getCount();
    }

    public static class AttendanceViewHolder extends RecyclerView.ViewHolder {
        TextView tvTitle, tvSubtitle, tvStatus;

        public AttendanceViewHolder(@NonNull View itemView) {
            super(itemView);
            tvTitle = itemView.findViewById(R.id.tvAttTitle);
            tvSubtitle = itemView.findViewById(R.id.tvAttSubtitle);
            tvStatus = itemView.findViewById(R.id.tvAttStatus);
        }
    }
}