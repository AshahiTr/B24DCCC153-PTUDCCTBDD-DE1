package com.example.myapplication.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.example.myapplication.R;
import com.example.myapplication.models.Employee;
import java.util.List;
import java.util.Locale;

public class EmployeeAdapter extends RecyclerView.Adapter<EmployeeAdapter.ViewHolder> {
    private List<Employee> employees;
    private OnEmployeeClickListener listener;

    public interface OnEmployeeClickListener {
        void onEmployeeClick(Employee employee, int position);
        void onDeleteClick(Employee employee, int position);
    }

    public EmployeeAdapter(List<Employee> employees, OnEmployeeClickListener listener) {
        this.employees = employees;
        this.listener = listener;
    }

    public void updateList(List<Employee> newList) {
        this.employees = newList;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_employee, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Employee employee = employees.get(position);
        
        holder.avatarText.setText(employee.getHoTen().substring(0, 1));
        holder.nameText.setText(employee.getHoTen());
        holder.codeText.setText("Mã: " + employee.getMaNV());
        holder.typeText.setText(employee.getLoaiNhanVien());
        holder.salaryText.setText(String.format(Locale.getDefault(), "%,.0f VNĐ", employee.tinhLuong()));
        
        holder.itemView.setOnClickListener(v -> listener.onEmployeeClick(employee, position));
        holder.deleteButton.setOnClickListener(v -> listener.onDeleteClick(employee, position));
    }

    @Override
    public int getItemCount() {
        return employees.size();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        TextView avatarText, nameText, codeText, typeText, salaryText;
        ImageButton deleteButton;

        ViewHolder(View itemView) {
            super(itemView);
            avatarText = itemView.findViewById(R.id.avatarText);
            nameText = itemView.findViewById(R.id.nameText);
            codeText = itemView.findViewById(R.id.codeText);
            typeText = itemView.findViewById(R.id.typeText);
            salaryText = itemView.findViewById(R.id.salaryText);
            deleteButton = itemView.findViewById(R.id.deleteButton);
        }
    }
}
