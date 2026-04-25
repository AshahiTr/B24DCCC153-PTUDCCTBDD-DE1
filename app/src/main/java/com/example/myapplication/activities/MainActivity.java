package com.example.myapplication.activities;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.*;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.myapplication.R;
import com.example.myapplication.adapters.EmployeeAdapter;
import com.example.myapplication.models.*;
import com.example.myapplication.providers.EmployeeProvider;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {
    private RecyclerView recyclerView;
    private EmployeeAdapter adapter;
    private EmployeeProvider provider;
    private List<Employee> currentList;
    private EditText searchEditText;
    private Spinner filterSpinner;
    private Button sortButton, highestSalaryButton;
    private boolean isSorted = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        provider = EmployeeProvider.getInstance();
        loadSampleData();
        currentList = new ArrayList<>(provider.getEmployees());
        
        initViews();
        setupRecyclerView();
        setupSearch();
        setupFilterSpinner();
        setupButtons();
    }

    private void initViews() {
        recyclerView = findViewById(R.id.recyclerView);
        searchEditText = findViewById(R.id.searchEditText);
        filterSpinner = findViewById(R.id.filterSpinner);
        sortButton = findViewById(R.id.sortButton);
        highestSalaryButton = findViewById(R.id.highestSalaryButton);
        
        FloatingActionButton fabAdd = findViewById(R.id.fabAdd);
        fabAdd.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, AddEditActivity.class);
            startActivity(intent);
        });
    }

    private void setupRecyclerView() {
        adapter = new EmployeeAdapter(currentList, new EmployeeAdapter.OnEmployeeClickListener() {
            @Override
            public void onEmployeeClick(Employee employee, int position) {
                Intent intent = new Intent(MainActivity.this, DetailActivity.class);
                intent.putExtra("employee_position", getOriginalPosition(employee));
                startActivity(intent);
            }

            @Override
            public void onDeleteClick(Employee employee, int position) {
                new AlertDialog.Builder(MainActivity.this)
                    .setTitle("Xác nhận xóa")
                    .setMessage("Bạn có chắc muốn xóa " + employee.getHoTen() + "?")
                    .setPositiveButton("Xóa", (dialog, which) -> {
                        int originalPos = getOriginalPosition(employee);
                        if (originalPos != -1) {
                            provider.deleteEmployee(originalPos);
                            refreshData();
                            Toast.makeText(MainActivity.this, "Đã xóa " + employee.getHoTen(), 
                                Toast.LENGTH_SHORT).show();
                        }
                    })
                    .setNegativeButton("Hủy", null)
                    .show();
            }
        });
        
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(adapter);
    }

    private int getOriginalPosition(Employee employee) {
        List<Employee> originalList = provider.getEmployees();
        for (int i = 0; i < originalList.size(); i++) {
            if (originalList.get(i).getMaNV().equals(employee.getMaNV())) {
                return i;
            }
        }
        return -1;
    }

    private void setupSearch() {
        searchEditText.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}
            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                filterData();
            }
            @Override
            public void afterTextChanged(Editable s) {}
        });
    }

    private void setupFilterSpinner() {
        String[] filterOptions = {"Tất cả", "Nhân viên", "Giám đốc", "Thực tập sinh"};
        ArrayAdapter<String> spinnerAdapter = new ArrayAdapter<>(this, 
            android.R.layout.simple_spinner_item, filterOptions);
        spinnerAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        filterSpinner.setAdapter(spinnerAdapter);
        filterSpinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                filterData();
            }
            @Override
            public void onNothingSelected(AdapterView<?> parent) {}
        });
    }

    private void setupButtons() {
        sortButton.setOnClickListener(v -> {
            isSorted = !isSorted;
            filterData();
            sortButton.setText(isSorted ? "Hủy sắp xếp" : "Sắp xếp lương");
        });

        highestSalaryButton.setOnClickListener(v -> {
            Employee highest = provider.getHighestSalaryEmployee();
            if (highest != null) {
                new AlertDialog.Builder(MainActivity.this)
                    .setTitle("🏆 Nhân viên lương cao nhất")
                    .setMessage(highest.getHoTen() + "\n" + highest.getLoaiNhanVien() + 
                        "\nLương: " + String.format("%,.0f", highest.tinhLuong()) + " VNĐ")
                    .setPositiveButton("Đóng", null)
                    .show();
            } else {
                Toast.makeText(this, "Chưa có nhân viên nào!", Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void filterData() {
        String keyword = searchEditText.getText().toString();
        String filterType = filterSpinner.getSelectedItem().toString();
        
        List<Employee> filtered = provider.getEmployees();
        
        if (!keyword.isEmpty()) {
            filtered = provider.searchByName(keyword);
        }
        
        if (!filterType.equals("Tất cả")) {
            List<Employee> temp = new ArrayList<>();
            for (Employee emp : filtered) {
                if (emp.getLoaiNhanVien().equals(filterType)) {
                    temp.add(emp);
                }
            }
            filtered = temp;
        }
        
        if (isSorted) {
            filtered = new ArrayList<>(filtered);
            filtered.sort((a, b) -> Double.compare(b.tinhLuong(), a.tinhLuong()));
        }
        
        currentList = filtered;
        if (adapter != null) {
            adapter.updateList(currentList);
        }
    }

    private void refreshData() {
        filterData();
    }

    private void loadSampleData() {
        if (provider.getEmployees().isEmpty()) {
            provider.addEmployee(new Staff("NV001", "Nguyễn Văn A", 10000000, 26));
            provider.addEmployee(new Manager("GD001", "Trần Thị B", 20000000, 5000000));
            provider.addEmployee(new Intern("TT001", "Lê Văn C", 0, 120));
            provider.addEmployee(new Staff("NV002", "Phạm Văn D", 12000000, 22));
            provider.addEmployee(new Intern("TT002", "Hoàng Thị E", 0, 80));
        }
    }

    @Override
    protected void onResume() {
        super.onResume();
        refreshData();
    }
}
