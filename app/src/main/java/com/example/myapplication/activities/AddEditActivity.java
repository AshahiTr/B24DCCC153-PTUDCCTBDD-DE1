package com.example.myapplication.activities;

import android.os.Bundle;
import android.view.View;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;
import com.example.myapplication.R;
import com.example.myapplication.models.*;
import com.example.myapplication.providers.EmployeeProvider;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;

public class AddEditActivity extends AppCompatActivity {
    private Spinner typeSpinner;
    private TextInputEditText codeEditText, nameEditText, salaryEditText;
    private LinearLayout dynamicFieldsContainer;
    private EditText dynamicEditText;
    private boolean isEditMode = false;
    private int editPosition = -1;
    private Employee existingEmployee;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_edit);

        initViews();
        setupTypeSpinner();
        
        // Check if editing
        editPosition = getIntent().getIntExtra("employee_position", -1);
        if (editPosition != -1) {
            isEditMode = true;
            existingEmployee = EmployeeProvider.getInstance().getEmployees().get(editPosition);
            loadEmployeeData();
            setTitle("Sửa nhân viên");
        } else {
            setTitle("Thêm nhân viên");
        }
        
        setupSaveButton();
        setupCancelButton();
    }

    private void initViews() {
        typeSpinner = findViewById(R.id.typeSpinner);
        codeEditText = findViewById(R.id.codeEditText);
        nameEditText = findViewById(R.id.nameEditText);
        salaryEditText = findViewById(R.id.salaryEditText);
        dynamicFieldsContainer = findViewById(R.id.dynamicFieldsContainer);
    }

    private void setupTypeSpinner() {
        String[] types = {"Nhân viên", "Giám đốc", "Thực tập sinh"};
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, 
            android.R.layout.simple_spinner_item, types);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        typeSpinner.setAdapter(adapter);
        
        typeSpinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                updateDynamicField(position);
            }
            @Override
            public void onNothingSelected(AdapterView<?> parent) {}
        });
    }

    private void updateDynamicField(int typePosition) {
        dynamicFieldsContainer.removeAllViews();
        
        TextInputLayout layout = new TextInputLayout(this);
        layout.setLayoutParams(new LinearLayout.LayoutParams(
            LinearLayout.LayoutParams.MATCH_PARENT,
            LinearLayout.LayoutParams.WRAP_CONTENT));
        
        dynamicEditText = new TextInputEditText(this);
        dynamicEditText.setLayoutParams(new LinearLayout.LayoutParams(
            LinearLayout.LayoutParams.MATCH_PARENT,
            LinearLayout.LayoutParams.WRAP_CONTENT));
        
        if (typePosition == 0) { // Staff
            layout.setHint("Số ngày công (0-26)");
            dynamicEditText.setInputType(android.text.InputType.TYPE_CLASS_NUMBER);
        } else if (typePosition == 1) { // Manager
            layout.setHint("Phụ cấp chức vụ");
            dynamicEditText.setInputType(android.text.InputType.TYPE_CLASS_NUMBER);
        } else { // Intern
            layout.setHint("Số giờ làm việc");
            dynamicEditText.setInputType(android.text.InputType.TYPE_CLASS_NUMBER);
        }
        
        layout.addView(dynamicEditText);
        dynamicFieldsContainer.addView(layout);
    }

    private void loadEmployeeData() {
        codeEditText.setText(existingEmployee.getMaNV());
        nameEditText.setText(existingEmployee.getHoTen());
        salaryEditText.setText(String.valueOf(existingEmployee.getLuongCoBan()));
        
        if (existingEmployee instanceof Staff) {
            typeSpinner.setSelection(0);
            dynamicEditText.setText(String.valueOf(((Staff) existingEmployee).getSoNgayCong()));
        } else if (existingEmployee instanceof Manager) {
            typeSpinner.setSelection(1);
            dynamicEditText.setText(String.valueOf(((Manager) existingEmployee).getPhuCapChucVu()));
        } else if (existingEmployee instanceof Intern) {
            typeSpinner.setSelection(2);
            dynamicEditText.setText(String.valueOf(((Intern) existingEmployee).getSoGioLamViec()));
        }
    }

    private void setupSaveButton() {
        Button saveButton = findViewById(R.id.saveButton);
        saveButton.setOnClickListener(v -> {
            if (validateInputs()) {
                saveEmployee();
            }
        });
    }

    private boolean validateInputs() {
        if (codeEditText.getText().toString().trim().isEmpty()) {
            codeEditText.setError("Vui lòng nhập mã nhân viên");
            return false;
        }
        if (nameEditText.getText().toString().trim().isEmpty()) {
            nameEditText.setError("Vui lòng nhập họ tên");
            return false;
        }
        if (salaryEditText.getText().toString().trim().isEmpty()) {
            salaryEditText.setError("Vui lòng nhập lương cơ bản");
            return false;
        }
        
        double salary = Double.parseDouble(salaryEditText.getText().toString());
        if (salary <= 0) {
            salaryEditText.setError("Lương cơ bản phải lớn hơn 0");
            return false;
        }
        
        if (dynamicEditText != null && dynamicEditText.getText().toString().trim().isEmpty()) {
            Toast.makeText(this, "Vui lòng nhập thông tin bổ sung", Toast.LENGTH_SHORT).show();
            return false;
        }
        
        return true;
    }

    private void saveEmployee() {
        String code = codeEditText.getText().toString().trim();
        String name = nameEditText.getText().toString().trim();
        double salary = Double.parseDouble(salaryEditText.getText().toString());
        int typePosition = typeSpinner.getSelectedItemPosition();
        String extraValue = dynamicEditText.getText().toString().trim();
        
        Employee newEmployee = null;
        
        switch (typePosition) {
            case 0: // Staff
                int days = Integer.parseInt(extraValue);
                if (days < 0 || days > 26) {
                    Toast.makeText(this, "Số ngày công phải từ 0-26", Toast.LENGTH_SHORT).show();
                    return;
                }
                newEmployee = new Staff(code, name, salary, days);
                break;
            case 1: // Manager
                double allowance = Double.parseDouble(extraValue);
                if (allowance < 0) {
                    Toast.makeText(this, "Phụ cấp không được âm", Toast.LENGTH_SHORT).show();
                    return;
                }
                newEmployee = new Manager(code, name, salary, allowance);
                break;
            case 2: // Intern
                int hours = Integer.parseInt(extraValue);
                if (hours < 0) {
                    Toast.makeText(this, "Số giờ làm không được âm", Toast.LENGTH_SHORT).show();
                    return;
                }
                newEmployee = new Intern(code, name, salary, hours);
                break;
        }
        
        EmployeeProvider provider = EmployeeProvider.getInstance();
        if (isEditMode && editPosition != -1) {
            provider.updateEmployee(editPosition, newEmployee);
            Toast.makeText(this, "Cập nhật thành công!", Toast.LENGTH_SHORT).show();
        } else {
            provider.addEmployee(newEmployee);
            Toast.makeText(this, "Thêm nhân viên thành công!", Toast.LENGTH_SHORT).show();
        }
        
        finish();
    }

    private void setupCancelButton() {
        Button cancelButton = findViewById(R.id.cancelButton);
        cancelButton.setOnClickListener(v -> finish());
    }
}
