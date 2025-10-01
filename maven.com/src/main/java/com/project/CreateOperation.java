package com.project;

import java.util.List;
import java.util.Scanner;

public class CreateOperation {
    
    public static void createPerson() {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("\n=== CREATE NEW PERSON ===");
        
        // Read existing persons
        List<Person> persons = JsonUtility.readPersonsFromFile();
        
        // Get next available ID
        int id = JsonUtility.getNextId(persons);
        
        // Get person details from user
        System.out.print("Enter name: ");
        String name = scanner.nextLine();
        
        System.out.print("Enter email: ");
        String email = scanner.nextLine();
        
        System.out.print("Enter age: ");
        int age = scanner.nextInt();
        scanner.nextLine(); // consume newline
        
        // Create new person
        Person newPerson = new Person(id, name, email, age);
        
        // Add to list
        persons.add(newPerson);
        
        // Write back to file
        JsonUtility.writePersonsToFile(persons);
        
        System.out.println("Person created successfully with ID: " + id);
        System.out.println("Created: " + newPerson);
    }
    
    // Method to create person with parameters (for programmatic use)
    public static void createPerson(String name, String email, int age) {
        List<Person> persons = JsonUtility.readPersonsFromFile();
        int id = JsonUtility.getNextId(persons);
        
        Person newPerson = new Person(id, name, email, age);
        persons.add(newPerson);
        
        JsonUtility.writePersonsToFile(persons);
        System.out.println("Person created: " + newPerson);
    }
} 