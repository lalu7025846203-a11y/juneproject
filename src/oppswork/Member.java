package oppswork;

//Base class
class Member {
 String name;
 int age;
 String phoneNumber;
 String address;
 double salary;

 // Method to print salary
 void printSalary() {
     System.out.println("Salary: " + salary);
 }
}

//Employee class inheriting Member
class Employee extends Member {
 String specialization;

 void displayDetails() {
     System.out.println("Employee Details:");
     System.out.println("Name: " + name);
     System.out.println("Age: " + age);
     System.out.println("Phone Number: " + phoneNumber);
     System.out.println("Address: " + address);
     System.out.println("Specialization: " + specialization);
     printSalary();
     System.out.println();
 }
}

//Manager class inheriting Member
class Manager extends Member {
 String department;

 void displayDetails() {
     System.out.println("Manager Details:");
     System.out.println("Name: " + name);
     System.out.println("Age: " + age);
     System.out.println("Phone Number: " + phoneNumber);
     System.out.println("Address: " + address);
     System.out.println("Department: " + department);
     printSalary();
     System.out.println();
 }
}

//Main class
public class MemberDetails {
 public static void main(String[] args) {
     // Creating Employee object
     Employee emp = new Employee();
     emp.name = "Abhinav";
     emp.age = 25;
     emp.phoneNumber = "9876543210";
     emp.address = "Kochi, Kerala";
     emp.salary = 35000;
     emp.specialization = "Software Testing";

     // Creating Manager object
     Manager mgr = new Manager();
     mgr.name = "Rahul";
     mgr.age = 35;
     mgr.phoneNumber = "9123456780";
     mgr.address = "Bangalore, Karnataka";
     mgr.salary = 65000;
     mgr.department = "IT Department";

     // Display details
     emp.displayDetails();
     mgr.displayDetails();
 }
}
