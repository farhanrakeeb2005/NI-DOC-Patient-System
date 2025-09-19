/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package oop_assignment;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Random;
import java.util.Scanner;
import oop_assignment.Patient;

public class main {
    private static final int MAX_PATIENTS = 20;
    private static Patient[] patients = new Patient[MAX_PATIENTS];
    private static int patientCount = 0;
    private static Scanner sc = new Scanner(System.in);
    
    static {
        patients[patientCount++] = new Patient(generateHospitalNumberSB(), "Robert", "Brown", "654 Maple St", 30, "10-02-24", true, false, 72, 1.80);
        patients[patientCount++] = new Patient(generateHospitalNumberSB(), "Sarah", "Wilson", "987 Cedar St", 55, "15-01-24", true, true, 85, 1.70);
        patients[patientCount++] = new Patient(generateHospitalNumberSB(), "John", "Doe", "123 Elm St", 45, "12-03-24", false, true, 75, 1.75);
        patients[patientCount++] = new Patient(generateHospitalNumberSB(), "Jane", "Smith", "456 Oak St", 67, "20-02-24", false, false, 82, 1.65);
        patients[patientCount++] = new Patient(generateHospitalNumberSB(), "Mike", "Johnson", "789 Pine St", 17, "05-01-24", true, false, 60, 1.70);
        patients[patientCount++] = new Patient(generateHospitalNumberSB(), "Emily", "Davis", "321 Birch St", 80, "25-12-23", true, true, 90, 1.60);
    }   
    public static StringBuilder generateHospitalNumberSB() {
        StringBuilder hospitalNumber = new StringBuilder();
        Random random = new Random();
        for (long index = 0;index<10;index++){
            // storing a random 10 digit number for each patient 
            hospitalNumber.append(random.nextLong(10));
            
           
        }
        return hospitalNumber;
    }
    
    public static void main(String[] args) {
        
        while (true) {  // Infinite loop for menu navigation
            System.out.println("\n\t\t\t  NI Doc-Patient System");
            System.out.println("\n\t\t\t\tMain Menu");
            System.out.println("\n\t\t\t\t\tCurrent selected patient: None");
            System.out.println("\n1\tDisplay All Patient Details\t5\tRecord patient jabs");
            System.out.println("2\tDisplay Single Patient Details\t6\tUpdate BMI");
            System.out.println("3\tAdd New Patient\t\t\t7\tUpdate age");
            System.out.println("4\tFind patient group (Stats)\t8\tExit");
            System.out.print("\n\n\t\tPlease enter menu choice: ");
            
   
            int choice = -1; // default value if not integer number entered will catch

            // Handle invalid input with exception handling
            try {
                choice = sc.nextInt();
                sc.nextLine();  // Consume newline
            } catch (Exception e) {
                System.out.println("Invalid input! Please enter a number.");
                sc.nextLine();  // Clear the buffer
                continue;  // Skip the rest of the loop and prompt again
            }
            
            

            switch (choice) {
                case 1:
                    displayAllPatients();
                    break;
                case 2:
                    displaySinglePatient();
                    break;
                case 3:
                    addPatient();
                    break;
                case 4:
                    statsMenu();
                    break;
                case 5:
                    // ask for hospitalNo
                    // enter new covid, flu jabs (true or false)
                    // use setter method to put this new age in
                    recordPatientJabs();
                    break;
                case 6:
                    // ask for hospitalNo
                    // enter new weigth and height
                    // use setter method to put this new calcBMI as BMI 
                    updateBMI();   
                    break;
                case 7:
                    // ask for hospitalNo
                    // enter new age
                    // use setter method to put this new age in
                    updateAge();
                    break;
                case 8:
                    System.out.println("Exiting...");
                    return;
                default:
                    System.out.println("Invalid choice! Try again.");
            }
        }
    }
    
    public static void displayAllPatients() {
        if (patientCount == 0) {
            System.out.println("No patients available.");
            return;
        }
        System.out.println("\n----- Patient List -----");
        for (int index = 0; index < patientCount; index++) {
            System.out.println(patients[index].getDetails());
            System.out.println("----------------------");
        }
    }
    
    public static void displaySinglePatient() {
        if (patientCount == 0) {
            System.out.println("No patients available.");
            return;
        }
        System.out.print("Enter Hospital Number: ");
        String hospitalNumber = sc.nextLine();
        
        for (int index = 0; index < patientCount; index++) {
            if (patients[index].getHospitalNo().toString().equals(hospitalNumber)) {
                System.out.println(patients[index].getDetails());
                return;
            }
        }
        System.out.println("Patient not found!");
    }
    
    public static void recordPatientJabs() {
    if (patientCount == 0) {
        System.out.println("No patients available.");
        return;
    }

    System.out.print("Enter Hospital Number: ");
    String hospitalNumber = sc.nextLine();  // Clear the buffer

    for (int index = 0; index < patientCount; index++) {
        if (patients[index].getHospitalNo().toString().equals(hospitalNumber)) {
            System.out.print("Has the patient received a Flu Jab? (true/false): ");
            boolean fluJab = false;

            // Ensuring only valid input (true/false)
            while (true) {
                try {
                    fluJab = sc.nextBoolean();
                    if (fluJab == true || fluJab == false) {
                        break; // Break loop if valid input
                    }
                } catch (Exception e) {
                    System.out.println("Invalid input! Please enter 'true' or 'false': ");
                    sc.nextLine(); // Clear the buffer
                }
            }

            System.out.print("Has the patient received a Covid Jab? (true/false): ");
            boolean covidJab = false;

            // Ensuring only valid input (true/false)
            while (true) {
                try {
                    covidJab = sc.nextBoolean();
                    if (covidJab == true || covidJab == false) {
                        break; // Break loop if valid input
                    }
                } catch (Exception e) {
                    System.out.println("Invalid input! Please enter 'true' or 'false': ");
                    sc.nextLine(); // Clear the buffer
                }
            }

            // Use setter methods to update jabs
            patients[index].setFluJab(fluJab);
            patients[index].setCovidJab(covidJab);

            System.out.println("Patient jab records updated successfully!");
            return; // Return after successful update to main menu
        }
    }

    System.out.println("Patient not found!");
}

    public static void updateBMI(){
        if (patientCount == 0) {
            System.out.println("No patients available.");
            return;
        }

        System.out.print("Enter Hospital Number: ");
        String hospitalNumber = sc.nextLine();
        Boolean found = false;
        for (int index = 0; index < patientCount; index++) {
            if (patients[index].getHospitalNo().toString().equals(hospitalNumber)) {
                found = true;
                System.out.println("Enter new weight (kg): ");
                double weight = -1; // default value if not integer number entered will catch
                // Handle invalid input with exception handling
                while (weight <=0){
                    try {
                        weight = sc.nextDouble();
                        sc.nextLine();  // Consume newline
                        if (weight <= 0){
                            System.out.println("Weight must be a positive integer.");
                            System.out.println("Please enter a valid integer: ");
                        }
                    } 
                    catch (Exception e) {
                        System.out.println("Invalid input! Please enter a number.");
                        System.out.println("Enter new weight: ");
                        sc.nextLine();  // Clear the buffer
                        continue;  // Skip the rest of the loop and prompt again
                        }
                }
                System.out.println("Enter new height (kg): ");
                double height = -1;
                while (height <=0){
                    try {
                        height = sc.nextDouble();
                        sc.nextLine();  // Consume newline
                        if (height <= 0){
                            System.out.println("Weight must be a positive integer.");
                            System.out.println("Please enter a valid integer: ");
                        }
                    } 
                    catch (Exception e) {
                        System.out.println("Invalid input! Please enter a number.");
                        System.out.println("Enter new height: ");
                        sc.nextLine();  // Clear the buffer
                        continue;  // Skip the rest of the loop and prompt again
                        }
                }
                
                patients[index].calcBMI(weight,height);
                
                System.out.println("Patient BMI updated successfully!");
                return;
            }
        }
        if (!found){
            System.out.println("Patient not found!");
            return;
        }
        
    }
    
    public static void updateAge(){
        if (patientCount == 0) {
            System.out.println("No patients available.");
            return;
        }

        System.out.print("Enter Hospital Number: ");
        String hospitalNumber = sc.nextLine();
        
        for (int index = 0; index < patientCount; index++) {
            if (patients[index].getHospitalNo().toString().equals(hospitalNumber)) {
                // need to convert string builder to string or else will run unexpected error
                System.out.println("Enter new age: ");
                int age = -1; // default value if not integer number entered will catch
                // Handle invalid input with exception handling
                while (true){
                    try {
                        age = sc.nextInt();
                        if (age < 0 || age > 110){
                            System.out.println("Age must be a positive integer.");
                            System.out.println("Please enter a valid integer: ");
                        }
                        else
                            break;
                        
                    } 
                    catch (Exception e) {
                        System.out.println("Invalid input! Please enter a number.");
                        System.out.println("Enter new age: ");
                        sc.nextLine();  // Clear the buffer us nextLine to take in this incorrect data
                        }
                }
                
                patients[index].setAge(age);
                
                System.out.println("Patient Age updated successfully!");
                return;
            }
        }
        System.out.println("Patient not found!");
    }
    
    public static void statsMenu() {
        while (true) {  // Loop to keep user in stats menu
            System.out.println("\n\t\t\t  NI Doc-Patient System");
            System.out.println("\n\t\t\t\tStats Menu");
            System.out.println("1. Display all patients under 18");
            System.out.println("2. Display all patients over 65");
            System.out.println("3. Display over 65s without a jab");
            System.out.println("4. Display overweight patients (BMI > 25)");
            System.out.println("5. Return to main menu ");
            System.out.print("\n\n\t\tPlease enter menu choice: ");

            int choice = -1; // default value if not integer number entered will catch

            // Handle invalid input with exception handling
            try {
                choice = sc.nextInt();
                sc.nextLine();  // Consume newline
            } catch (Exception e) {
                System.out.println("Invalid input! Please enter a number.");
                sc.nextLine();  // Clear the buffer
                continue;  // Skip the rest of the loop and prompt again
            }
            
            switch (choice) {
                case 1:
                    showUnder18Patients();
                    break;
                case 2:
                    showOver65Patients();
                    break;
                case 3:
                    showOver65WithoutJab();
                    break;
                case 4:
                    showOverweightPatients();
                    break;
                case 5:
                    return;  // Return to main menu
                default:
                    System.out.println("Invalid choice! Try again.");
            }
        }
    }

    public static void addPatient() {
        System.out.println(patientCount);
        if (patientCount >= MAX_PATIENTS) {
            //cannot have more than 20 patients in database
            System.out.println("Patient list is full!");
            return;
        }
        String forename;
        String surname;
        while (true){
             System.out.print("Enter Forename: ");
             forename = sc.nextLine();
             if (forename.isEmpty() || (forename.length() < 3)){
                 System.out.println("Invalid input! Forename must be at least 3 characters long.");
                 continue;
                }
             break;
        }
        
        while (true){
             System.out.print("Enter Surname: ");
             surname = sc.nextLine();
             if (surname.isEmpty() || (surname.length() < 3)){
                 System.out.println("Invalid input! Surname must be at least 3 characters long.");
                 continue;
                }
             break;
        }
       
        int age = -1; // Initialize with an invalid value to enter the loop

        System.out.print("Enter Age: ");

        while (true) {
            try {
                age = sc.nextInt();

                if (age <= 0 || age > 110) {
                    System.out.println("Age must be a positive integer between 1 and 110.");
                    System.out.print("Please enter a valid age: ");
                } else {
                    break; // Valid input, exit the loop
                }
            } catch (Exception e) {
                System.out.println("Invalid input! Please enter a valid number.");
                System.out.print("Enter new age: ");
                sc.nextLine(); // Clear the invalid input from the buffer
            }
        }

        String address;
        while (true){
            sc.nextLine();
            System.out.print("Enter Address: ");
            address = sc.nextLine();
            if (address.isEmpty() || address.length() < 40){
                System.out.println("Invalid input! Address must be at least 5 characters long.");
                continue;
            }
            break;
        }
        

        System.out.print("Enter Last Visit Date (dd-mm-yy): ");
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yy");
        String lastVisit = null;

        while (lastVisit == null) {
            String input = sc.nextLine().trim();

            try {
                // Try parsing the input
                LocalDate date = LocalDate.parse(input, formatter);

                // Prevent future dates
                if (date.isAfter(LocalDate.now())) {
                    System.out.println("Date cannot be in the future. Please enter a valid past or present date.");
                } else {
                    lastVisit = input; // Valid date, store it as a string
                }
            } catch (DateTimeParseException e) {
                System.out.println("Invalid date format! Please enter a valid date in dd-MM-yy format.");
            }
        }

        System.out.print("Enter Weight (kg): ");
        double weight = -1; // default value if not integer number entered will catch
            // Handle invalid input with exception handling
            while (weight <=0){
                try {
                    weight = sc.nextDouble();
                    sc.nextLine();  // Consume newline
                    if (weight <= 0){
                        System.out.println("Weight must be a positive integer.");
                        System.out.println("Please enter a valid integer: ");
                    }
                } 
                catch (Exception e) {
                    System.out.println("Invalid input! Please enter a number.");
                    System.out.println("Enter new weigth: ");
                    sc.nextLine();  // Clear the buffer
                    continue;  // Skip the rest of the loop and prompt again
                }
            }
        System.out.print("Enter Height (m): ");
        double height = -1;
            while (height <=0){
                try {
                    height = sc.nextDouble();
                    sc.nextLine();  // Consume newline
                    if (height <= 0){
                        System.out.println("Weight must be a positive integer.");
                        System.out.println("Please enter a valid integer: ");
                    }
                } 
                catch (Exception e) {
                    System.out.println("Invalid input! Please enter a number.");
                    System.out.println("Enter new heigth: ");
                    sc.nextLine();  // Clear the buffer
                    continue;  // Skip the rest of the loop and prompt again
                }
        }

        patients[patientCount++] = new Patient(generateHospitalNumberSB(), forename, surname, address, age, lastVisit, false, false, weight, height);
        System.out.println("Patient added successfully!");
    }

    public static void showUnder18Patients() {
        System.out.println("\n--- Patients under 18 ---");
        for (int index = 0; index < patientCount; index++) {
            if (patients[index].getAge() < 18) {
                System.out.println(patients[index].getDetails());
            }
        }
    }

    public static void showOver65Patients() {
        System.out.println("\n--- Patients over 65 ---");
        for (int index = 0; index < patientCount; index++) {
            if (patients[index].getAge() > 65) {
                System.out.println(patients[index].getDetails());
            }
        }
    }

    public static void showOver65WithoutJab() {
        System.out.println("\n--- Over 65s without a Covid jab ---");
        for (int index = 0; index < patientCount; index++) {
            if (patients[index].getAge() > 65 && (!patients[index].getFluJab() || !patients[index].getCovidJab())) {
                System.out.println(patients[index].getDetails());
            }
                
        }
    }

    public static void showOverweightPatients() {
        System.out.println("\n--- Patients with BMI > 25 ---");
        for (int index = 0; index < patientCount; index++) {
            if (patients[index].getBMI() > 25) {
                System.out.println(patients[index].getDetails());
            }
        }
    }
}
