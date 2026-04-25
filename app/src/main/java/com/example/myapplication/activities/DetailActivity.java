package com.example.myapplication.activities;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.example.myapplication.R;
import com.example.myapplication.models.Employee;
import com.example.myapplication.providers.EmployeeProvider;
import java.util.Locale;

public class DetailActivity extends AppCompatActivity {
    private TextView avatarLarge, detailCode, detailName, detailType, detailBasicSalary, detailExtra, detailSalary;
    private Button editButton, backButton;
    private Employee employee;
    private int position;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail);
        
        position = getIntent().getIntExtra("employee_position", -1);
        if (position != -1) {
            employee = EmployeeProvider.getInstance().getEmployees().get(position);
        }
        
        initViews();
        displayEmployeeInfo();
        setupEditButton();
        setupBackButton();
    }

    private void initViews() {
        avatarLarge = findViewById(R.id.avatarLarge);
        detailCode = findViewById(R.id.detailCode);
        detailName = findViewById(R.id.detailName);
        detailType = findViewById(R.id.detailType);
        detailBasicSalary = findViewById(R.id.detailBasicSalary);
        detailExtra = findViewById(R.id.detailExtra);
        detailSalary = findViewById(R.id.detailSalary);
        editButton = findViewById(R.id.editButton);
        backButton = findViewById(R.id.backButton);
    }

    private void displayEmployeeInfo() {
        if (employee == null) return;
        
        avatarLarge.setText(employee.getHoTen().substring(0, 1));
        detailCode.setText("Mã nhân viên: " + employee.getMaNV());
        detailName.setText("Họ tên: " + employee.getHoTen());
        detailType.setText("Loại nhân viên: " + employee.getLoaiNhanVien());
        detailBasicSalary.setText("Lương cơ bản: " + 
            String.format(Locale.getDefault(), "%,.0f", employee.getLuongCoBan()) + " VNĐ");
        detailExtra.setText(employee.getExtraInfo());
        detailSalary.setText("Lương thực nhận: " + 
            String.format(Locale.getDefault(), "%,.0f", employee.tinhLuong()) + " VNĐ");
    }

    private void setupEditButton() {
        editButton.setOnClickListener(v -> {
            Intent intent = new Intent(DetailActivity.this, AddEditActivity.class);
            intent.putExtra("employee_position", position);
            startActivity(intent);
            finish();
        });
    }

    private void setupBackButton() {
        if (backButton != null) {
            backButton.setOnClickListener(v -> finish());
        }
    }
}
