package com.project;

import java.util.List;
import java.util.Scanner;

public class UpdateOperation {
    
    public static void updatePerson() {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("\n=== UPDATE PERSON ===");
        
        // Read existing persons
        List<Person> persons = JsonUtility.readPersonsFromFile();
        
        if (persons.isEmpty()) {
            System.out.println("No persons found in the database.");
            return;
        }
        
        System.out.print("Enter person ID to update: ");
        int id = scanner.nextInt();
        scanner.nextLine(); // consume newline
        
        Person person = JsonUtility.findPersonById(persons, id);
        
        if (person == null) {
            System.out.println("Person with ID " + id + " not found.");
            return;
        }
        
        System.out.println("Current details:");
        displayPersonDetails(person);
        
        System.out.println("\nEnter new details (press Enter to keep current value):");
        
        // Update name
        System.out.print("Name (" + person.getName() + "): ");
        String newName = scanner.nextLine();
        if (!newName.trim().isEmpty()) {
            person.setName(newName);
        }
        
        // Update email
        System.out.print("Email (" + person.getEmail() + "): ");
        String newEmail = scanner.nextLine();
        if (!newEmail.trim().isEmpty()) {
            person.setEmail(newEmail);
        }
        
        // Update age
        System.out.print("Age (" + person.getAge() + "): ");
        String ageInput = scanner.nextLine();
        if (!ageInput.trim().isEmpty()) {
            try {
                int newAge = Integer.parseInt(ageInput);
                person.setAge(newAge);
            } catch (NumberFormatException e) {
                System.out.println("Invalid age format. Keeping current age.");
            }
        }
        
        // Write back to file
        JsonUtility.writePersonsToFile(persons);
        
        System.out.println("Person updated successfully!");
        System.out.println("Updated details:");
        displayPersonDetails(person);
    }
    
    // Method to update specific fields (for programmatic use)
    public static void updatePersonFields(int id, String name, String email, Integer age) {
        List<Person> persons = JsonUtility.readPersonsFromFile();
        Person person = JsonUtility.findPersonById(persons, id);
        
        if (person == null) {
            System.out.println("Person with ID " + id + " not found.");
            return;
        }
        
        if (name != null && !name.trim().isEmpty()) {
            person.setName(name);
        }
        
        if (email != null && !email.trim().isEmpty()) {
            person.setEmail(email);
        }
        
        if (age != null) {
            person.setAge(age);
        }
        
        JsonUtility.writePersonsToFile(persons);
        System.out.println("Person updated: " + person);
    }
    
    // Update only name
    public static void updatePersonName(int id, String newName) {
        updatePersonFields(id, newName, null, null);
    }
    
    // Update only email
    public static void updatePersonEmail(int id, String newEmail) {
        updatePersonFields(id, null, newEmail, null);
    }
    
    // Update only age
    public static void updatePersonAge(int id, int newAge) {
        updatePersonFields(id, null, null, newAge);
    }
    
    // Helper method to display person details
    private static void displayPersonDetails(Person person) {
        System.out.println("ID: " + person.getId());
        System.out.println("Name: " + person.getName());
        System.out.println("Email: " + person.getEmail());
        System.out.println("Age: " + person.getAge());
    }
} 