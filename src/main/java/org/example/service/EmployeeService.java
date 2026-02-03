package org.example.service;


import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.example.model.Employee;

import java.io.*;
import java.util.*;

public class EmployeeService {

    private static final String FILE_PATH = "employees.xlsx";
    private static final String SHEET_NAME = "Employees";

    public EmployeeService() {
        createExcelIfNotExists();
    }

    // Create Excel file with header if not exists
    private void createExcelIfNotExists() {
        File file = new File(FILE_PATH);
        if (!file.exists()) {
            try (Workbook workbook = new XSSFWorkbook();
                 FileOutputStream fos = new FileOutputStream(FILE_PATH)) {

                Sheet sheet = workbook.createSheet(SHEET_NAME);
                Row header = sheet.createRow(0);
                header.createCell(0).setCellValue("ID");
                header.createCell(1).setCellValue("First Name");
                header.createCell(2).setCellValue("Last Name");
                header.createCell(3).setCellValue("Email");
                header.createCell(4).setCellValue("Gender");
                header.createCell(5).setCellValue("Salary");
                header.createCell(6).setCellValue("Job Title");

                workbook.write(fos);
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }

    // CREATE
    public void addEmployee(Employee emp) {
        List<Employee> employees = getAllEmployees();
        employees.add(emp);
        writeToExcel(employees);
    }

    // READ ALL
    public List<Employee> getAllEmployees() {
        List<Employee> employees = new ArrayList<>();

        try (FileInputStream fis = new FileInputStream(FILE_PATH);
             Workbook workbook = new XSSFWorkbook(fis)) {

            Sheet sheet = workbook.getSheet(SHEET_NAME);
            Iterator<Row> rows = sheet.iterator();
            rows.next(); // skip header

            while (rows.hasNext()) {
                Row row = rows.next();
                Employee emp = new Employee(
                        (int) row.getCell(0).getNumericCellValue(),
                        row.getCell(1).getStringCellValue(),
                        row.getCell(2).getStringCellValue(),
                        row.getCell(3).getStringCellValue(),
                        row.getCell(4).getStringCellValue(),
                        row.getCell(5).getNumericCellValue(),
                        row.getCell(6).getStringCellValue()
                );
                employees.add(emp);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return employees;
    }

    // READ BY ID
    public Employee getEmployeeById(int id) {
        return getAllEmployees()
                .stream()
                .filter(emp -> emp.getId() == id)
                .findFirst()
                .orElse(null);
    }

    // UPDATE
    public boolean updateEmployee(int id, Employee updatedEmp) {
        List<Employee> employees = getAllEmployees();
        for (Employee emp : employees) {
            if (emp.getId() == id) {
                emp.setFirstName(updatedEmp.getFirstName());
                emp.setLastName(updatedEmp.getLastName());
                emp.setEmail(updatedEmp.getEmail());
                emp.setGender(updatedEmp.getGender());
                emp.setSalary(updatedEmp.getSalary());
                emp.setJobTitle(updatedEmp.getJobTitle());
                writeToExcel(employees);
                return true;
            }
        }
        return false;
    }

    // DELETE
    public boolean deleteEmployee(int id) {
        List<Employee> employees = getAllEmployees();
        boolean removed = employees.removeIf(emp -> emp.getId() == id);
        if (removed) {
            writeToExcel(employees);
        }
        return removed;
    }

    // Write all data to Excel
    private void writeToExcel(List<Employee> employees) {
        try (Workbook workbook = new XSSFWorkbook();
             FileOutputStream fos = new FileOutputStream(FILE_PATH)) {

            Sheet sheet = workbook.createSheet(SHEET_NAME);

            // Header
            Row header = sheet.createRow(0);
            header.createCell(0).setCellValue("ID");
            header.createCell(1).setCellValue("First Name");
            header.createCell(2).setCellValue("Last Name");
            header.createCell(3).setCellValue("Email");
            header.createCell(4).setCellValue("Gender");
            header.createCell(5).setCellValue("Salary");
            header.createCell(6).setCellValue("Job Title");

            // Data
            int rowNum = 1;
            for (Employee emp : employees) {
                Row row = sheet.createRow(rowNum++);
                row.createCell(0).setCellValue(emp.getId());
                row.createCell(1).setCellValue(emp.getFirstName());
                row.createCell(2).setCellValue(emp.getLastName());
                row.createCell(3).setCellValue(emp.getEmail());
                row.createCell(4).setCellValue(emp.getGender());
                row.createCell(5).setCellValue(emp.getSalary());
                row.createCell(6).setCellValue(emp.getJobTitle());
            }

            workbook.write(fos);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}

