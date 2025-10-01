package com.project;

import java.util.List;
import java.util.Scanner;

public class DeleteOperation {
    
    public static void deletePerson() {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("\n=== DELETE PERSON ===");
        
        // Read existing persons
        List<Person> persons = JsonUtility.readPersonsFromFile();
        
        if (persons.isEmpty()) {
            System.out.println("No persons found in the database.");
            return;
        }
        
        System.out.print("Enter person ID to delete: ");
        int id = scanner.nextInt();
        scanner.nextLine(); // consume newline
        
        Person person = JsonUtility.findPersonById(persons, id);
        
        if (person == null) {
            System.out.println("Person with ID " + id + " not found.");
            return;
        }
        
        System.out.println("Person to delete:");
        displayPersonDetails(person);
        
        System.out.print("Are you sure you want to delete this person? (y/n): ");
        String confirmation = scanner.nextLine().toLowerCase();
        
        if (confirmation.equals("y") || confirmation.equals("yes")) {
            persons.removeIf(p -> p.getId() == id);
            JsonUtility.writePersonsToFile(persons);
            System.out.println("Person with ID " + id + " deleted successfully!");
        } else {
            System.out.println("Delete operation cancelled.");
        }
    }
    
    // Method to delete person by ID (for programmatic use)
    public static boolean deletePersonById(int id) {
        List<Person> persons = JsonUtility.readPersonsFromFile();
        Person person = JsonUtility.findPersonById(persons, id);
        
        if (person == null) {
            System.out.println("Person with ID " + id + " not found.");
            return false;
        }
        
        persons.removeIf(p -> p.getId() == id);
        JsonUtility.writePersonsToFile(persons);
        System.out.println("Person deleted: " + person);
        return true;
    }
    
    // Method to delete all persons
    public static void deleteAllPersons() {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("\n=== DELETE ALL PERSONS ===");
        System.out.print("Are you sure you want to delete ALL persons? This action cannot be undone! (type 'DELETE ALL' to confirm): ");
        String confirmation = scanner.nextLine();
        
        if (confirmation.equals("DELETE ALL")) {
            JsonUtility.writePersonsToFile(new java.util.ArrayList<>());
            System.out.println("All persons deleted successfully!");
        } else {
            System.out.println("Delete all operation cancelled.");
        }
    }
    
    // Method to delete persons by age range
    public static void deletePersonsByAgeRange(int minAge, int maxAge) {
        List<Person> persons = JsonUtility.readPersonsFromFile();
        
        persons.removeIf(person -> person.getAge() >= minAge && person.getAge() <= maxAge);
        
        JsonUtility.writePersonsToFile(persons);
        System.out.println("Deleted persons with age between " + minAge + " and " + maxAge);
    }
    
    // Helper method to display person details
    private static void displayPersonDetails(Person person) {
        System.out.println("ID: " + person.getId());
        System.out.println("Name: " + person.getName());
        System.out.println("Email: " + person.getEmail());
        System.out.println("Age: " + person.getAge());
    }
} 