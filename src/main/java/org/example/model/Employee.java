package org.example.model;



public class Employee {
    private int id;
    private String firstName;
    private String lastName;
    private String email;
    private String gender;
    private double salary;
    private String jobTitle;

    public Employee(int id, String firstName, String lastName,
                    String email, String gender, double salary, String jobTitle) {
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.gender = gender;
        this.salary = salary;
        this.jobTitle = jobTitle;
    }

    public int getId() { return id; }
    public String getFirstName() { return firstName; }
    public String getLastName() { return lastName; }
    public String getEmail() { return email; }
    public String getGender() { return gender; }
    public double getSalary() { return salary; }
    public String getJobTitle() { return jobTitle; }

    public void setFirstName(String firstName) { this.firstName = firstName; }
    public void setLastName(String lastName) { this.lastName = lastName; }
    public void setEmail(String email) { this.email = email; }
    public void setGender(String gender) { this.gender = gender; }
    public void setSalary(double salary) { this.salary = salary; }
    public void setJobTitle(String jobTitle) { this.jobTitle = jobTitle; }

    @Override
    public String toString() {
        return id + " | " + firstName + " " + lastName + " | " +
                email + " | " + gender + " | " + salary + " | " + jobTitle;
    }
}

