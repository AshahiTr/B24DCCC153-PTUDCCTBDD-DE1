package com.example.myapplication.providers;

import com.example.myapplication.models.Employee;
import java.util.ArrayList;
import java.util.List;

public class EmployeeProvider {
    private static EmployeeProvider instance;
    private List<Employee> employees;

    private EmployeeProvider() {
        employees = new ArrayList<>();
    }

    public static EmployeeProvider getInstance() {
        if (instance == null) {
            instance = new EmployeeProvider();
        }
        return instance;
    }

    public List<Employee> getEmployees() { return employees; }

    public void addEmployee(Employee employee) {
        employees.add(employee);
    }

    public void updateEmployee(int index, Employee employee) {
        if (index >= 0 && index < employees.size()) {
            employees.set(index, employee);
        }
    }

    public void deleteEmployee(int index) {
        if (index >= 0 && index < employees.size()) {
            employees.remove(index);
        }
    }

    public List<Employee> searchByName(String keyword) {
        List<Employee> result = new ArrayList<>();
        for (Employee emp : employees) {
            if (emp.getHoTen().toLowerCase().contains(keyword.toLowerCase())) {
                result.add(emp);
            }
        }
        return result;
    }

    public List<Employee> filterByType(String type) {
        List<Employee> result = new ArrayList<>();
        for (Employee emp : employees) {
            if (emp.getLoaiNhanVien().equals(type)) {
                result.add(emp);
            }
        }
        return result;
    }

    public List<Employee> sortBySalaryDesc() {
        List<Employee> sorted = new ArrayList<>(employees);
        sorted.sort((a, b) -> Double.compare(b.tinhLuong(), a.tinhLuong()));
        return sorted;
    }

    public Employee getHighestSalaryEmployee() {
        if (employees.isEmpty()) return null;
        Employee highest = employees.get(0);
        for (Employee emp : employees) {
            if (emp.tinhLuong() > highest.tinhLuong()) {
                highest = emp;
            }
        }
        return highest;
    }
}
