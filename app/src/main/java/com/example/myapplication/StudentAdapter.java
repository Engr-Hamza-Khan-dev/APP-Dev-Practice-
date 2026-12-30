package com.example.myapplication;

import android.content.Context;
import android.database.Cursor;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.TextView;
import android.widget.PopupMenu;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

public class StudentAdapter extends RecyclerView.Adapter<StudentAdapter.StudentViewHolder> {

    private Context context;
    private Cursor cursor;
    private OnItemClickListener listener;

    public interface OnItemClickListener {
        void onItemClick(long id, String name, String regNo);
        void onDeleteClick(long id);
        void onMarkPresent(long id, String name);
    }

    public StudentAdapter(Context context, Cursor cursor, OnItemClickListener listener) {
        this.context = context;
        this.cursor = cursor;
        this.listener = listener;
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
    public StudentViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_student, parent, false);
        return new StudentViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull StudentViewHolder holder, int position) {
        if (!cursor.moveToPosition(position)) {
            return;
        }

        long id = cursor.getLong(cursor.getColumnIndexOrThrow(AttendanceDatabaseHelper.COLUMN_ID));
        String name = cursor.getString(cursor.getColumnIndexOrThrow(AttendanceDatabaseHelper.COLUMN_NAME));
        String regNo = cursor.getString(cursor.getColumnIndexOrThrow(AttendanceDatabaseHelper.COLUMN_REG_NO));
        String rate = cursor.getString(cursor.getColumnIndexOrThrow(AttendanceDatabaseHelper.COLUMN_RATE));

        holder.tvName.setText(name);
        holder.tvRegNo.setText("Reg: " + regNo);
        holder.tvRate.setText(rate + " Rate");

        holder.itemView.setTag(id);

        // Popup Menu on 3-dot button
        holder.btnMenu.setOnClickListener(v -> {
            PopupMenu popupMenu = new PopupMenu(context, holder.btnMenu);
            popupMenu.inflate(R.menu.popup_menu);
            popupMenu.setOnMenuItemClickListener(item -> {
                int itemId = item.getItemId();
                if (itemId == R.id.pop_view) {
                    if (listener != null) listener.onItemClick(id, name, regNo);
                    return true;
                } else if (itemId == R.id.pop_present) {
                    if (listener != null) listener.onMarkPresent(id, name);
                    return true;
                } else if (itemId == R.id.pop_delete) {
                    if (listener != null) listener.onDeleteClick(id);
                    return true;
                }
                return false;
            });
            popupMenu.show();
        });
    }

    @Override
    public int getItemCount() {
        return cursor == null ? 0 : cursor.getCount();
    }

    public static class StudentViewHolder extends RecyclerView.ViewHolder {
        TextView tvName, tvRegNo, tvRate;
        ImageButton btnMenu;

        public StudentViewHolder(@NonNull View itemView) {
            super(itemView);
            tvName = itemView.findViewById(R.id.tvStudentName);
            tvRegNo = itemView.findViewById(R.id.tvStudentRegNo);
            tvRate = itemView.findViewById(R.id.tvStudentRate);
            btnMenu = itemView.findViewById(R.id.btnPopupMenu);
        }
    }
}