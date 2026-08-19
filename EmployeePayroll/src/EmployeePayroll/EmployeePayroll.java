/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package EmployeePayroll;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Scanner;

public class EmployeePayroll {
    static ArrayList<Employee> employees = new ArrayList<>();
    static Scanner input = new Scanner(System.in);
    
    public static void main(String[] args) {
        int choice;

do {
System.out.println("\n===== EMPLOYEE PAYROLL =====");
System.out.println("1. Add");
System.out.println("2. Delete");
System.out.println("3. Update Salary");
System.out.println("4. Highest Salary");
System.out.println("5. Lowest Salary");
System.out.println("6. Search ID");
System.out.println("7. Average Salary");
System.out.println("8. Sort Salary");
System.out.println("9. Sort Name");
System.out.println("0. Exit");

System.out.print("Enter choice: ");
choice = input.nextInt();
if (choice == 1) {
    addEmployee();
}
if (choice == 2){
    deleteEmployee();
}
if (choice == 3){
    updateSalary();
}
if (choice == 4){
    highestSalary();
}
if (choice == 5){
    lowestSalary();
}
if (choice == 6){
    searchID();
}
if (choice == 7){
    averageSalary();
}
if (choice == 8){
    sortSalary();
}
if (choice == 9){
    sortName();   
}

} while (choice != 0);
    }
    public static void addEmployee() {
        System.out.print("Enter employee ID: ");
        int id = input.nextInt();
        
        input.nextLine();
        
        System.out.print("Enter employee name: ");
        String name = input.nextLine();
        
        System.out.print("Enter salary: ");
        double salary = input.nextDouble();
        
        Employee employee = new Employee(id, name, salary);
        
        employees.add(employee);
        
        System.out.println("Employee added succesfully.");
    }
    public static void highestSalary(){
        if (employees.isEmpty()){
            System.out.println("No employees available.");
            return;
        }
        Employee highest = employees.get(0);
        
        for (int i = 1; i < employees.size(); i++){
            if (employees.get(i).getSalary()> highest.getSalary()){
                highest = employees.get(i);
               
            }
        }
        System.out.println("Highest Salary: R" + highest.getSalary());
        System.out.println("Employee: " + highest.getName());
    }
    public static void lowestSalary(){
        if (employees.isEmpty()){
            System.out.println("No employees available.");
            return;
        }
        Employee lowest = employees.get(0);
        
        for (int i = 1; i < employees.size(); i++){
            if (employees.get(i).getSalary() < lowest.getSalary()){
                lowest = employees.get(i);
            }
        }
        System.out.println("lowest Salary: R" + lowest.getSalary());
        System.out.println("Employee: " + lowest.getName());
    }
    public static void deleteEmployee(){
        
        System.out.print("Enter employee ID to delete: ");
        int id = input.nextInt();
        
        for (int i = 0; i < employees.size(); i++){
            
            if (employees.get(i).getId() == id){
                employees.remove(i);
                System.out.println("Employee deleted successfully.");
                return;
            }
        }
        System.out.println("Employee ID not found.");
    }
    public static void updateSalary(){
        
        System.out.print("Enter employee ID: ");
        int id = input.nextInt();
        
        for (int i = 0; i < employees.size(); i++){
            
            if (employees.get(i).getId() == id){
                
                System.out.print("Enter new salary: ");
                double newSalary = input.nextDouble();
                
                employees.get(i).setSalary(newSalary);
                
                System.out.println("Salary update succesfully.");
                return;
                
            }
        }
        System.out.println("Employee ID not found.");
    }
    public static void searchID(){
        
        System.out.print("Enter employee ID to search: ");
        int id = input.nextInt();
        
        for (int i = 0; i < employees.size(); i++){
            
            if (employees.get(i).getId() == id){
                
                System.out.println("Employee found!");
                System.out.println("ID: " + employees.get(i).getId());
                System.out.println("Name: " + employees.get(i).getName());
                System.out.println("Salary: R" + employees.get(i).getSalary());
                
                return;
            }
        }
        System.out.println("Employee ID not found.");
    }
    public static void averageSalary() {

        if (employees.isEmpty()) {
        System.out.println("No employees available.");
        return;
        }

        double total = 0;

        for (int i = 0; i < employees.size(); i++) {
        total += employees.get(i).getSalary();
        }

        double average = total / employees.size();

        System.out.println("Average Salary: R" + average);
        }
        public static void sortSalary() {

        for (int i = 0; i < employees.size() - 1; i++) {

        for (int j = 0; j < employees.size() - 1 - i; j++) {

        if (employees.get(j).getSalary() > employees.get(j + 1).getSalary()) {

        Employee temp = employees.get(j);
        employees.set(j, employees.get(j + 1));
        employees.set(j + 1, temp);
        }
    }
}

        System.out.println("Employees sorted by salary.");

        for (Employee employee : employees) {
        System.out.println(
        employee.getId() + " - " +
        employee.getName() + " - R" +
        employee.getSalary()
        );
        }
    }
        public static void sortName(){
            
            for (int i = 0; i < employees.size() - 1; i++){
                
                for (int j = 0; j < employees.size() - 1 - i; j++){
                    if (employees.get(j).getName()
                            .compareToIgnoreCase(employees.get(j + 1).getName()) > 0) {
                        Employee temp = employees.get(j);
                        employees.set(j, employees.get(j + 1));
                        employees.set(j + 1, temp);
                    }
                }
            }
            System.out.println("Employees sorted by name.");
            
            for (Employee employee : employees){
                System.out.println(
                        employee.getId() + " - "
                        + employee.getName() + " - R"
                        + employee.getSalary()
                );
            }
        }
        
        
    
      
}
