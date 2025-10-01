package com.project;

import java.util.List;
import java.util.Scanner;

public class ReadOperation {
    
    // Read and display all persons
    public static void readAllPersons() {
        System.out.println("\n=== ALL PERSONS ===");
        
        List<Person> persons = JsonUtility.readPersonsFromFile();
        
        if (persons.isEmpty()) {
            System.out.println("No persons found in the database.");
            return;
        }
        
        System.out.println("Total persons: " + persons.size());
        System.out.println("----------------------------");
        
        for (Person person : persons) {
            displayPerson(person);
            System.out.println("----------------------------");
        }
    }
    
    // Read and display a specific person by ID
    public static void readPersonById() {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("\n=== READ PERSON BY ID ===");
        System.out.print("Enter person ID: ");
        int id = scanner.nextInt();
        
        List<Person> persons = JsonUtility.readPersonsFromFile();
        Person person = JsonUtility.findPersonById(persons, id);
        
        if (person != null) {
            System.out.println("Person found:");
            displayPerson(person);
        } else {
            System.out.println("Person with ID " + id + " not found.");
        }
    }
    
    // Search persons by name
    public static void searchPersonsByName() {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("\n=== SEARCH PERSONS BY NAME ===");
        System.out.print("Enter name to search: ");
        String searchName = scanner.nextLine().toLowerCase();
        
        List<Person> persons = JsonUtility.readPersonsFromFile();
        List<Person> matchedPersons = new java.util.ArrayList<>();
        
        for (Person person : persons) {
            if (person.getName().toLowerCase().contains(searchName)) {
                matchedPersons.add(person);
            }
        }
        
        if (matchedPersons.isEmpty()) {
            System.out.println("No persons found with name containing: " + searchName);
        } else {
            System.out.println("Found " + matchedPersons.size() + " person(s):");
            System.out.println("----------------------------");
            for (Person person : matchedPersons) {
                displayPerson(person);
                System.out.println("----------------------------");
            }
        }
    }
    
    // Helper method to display person details
    private static void displayPerson(Person person) {
        System.out.println("ID: " + person.getId());
        System.out.println("Name: " + person.getName());
        System.out.println("Email: " + person.getEmail());
        System.out.println("Age: " + person.getAge());
    }
    
    // Get person by ID (for programmatic use)
    public static Person getPersonById(int id) {
        List<Person> persons = JsonUtility.readPersonsFromFile();
        return JsonUtility.findPersonById(persons, id);
    }
} 
