package com.project;

import java.util.Scanner;

public class JsonCrudDemo {
    private static Scanner scanner = new Scanner(System.in);
    
    public static void main(String[] args) {
        System.out.println("==============================================");
        System.out.println("    JSON CRUD Operations Demo in Java");
        System.out.println("==============================================");
        
        // Initialize with sample data if file doesn't exist
        initializeSampleData();
        
        while (true) {
            displayMenu();
            int choice = getChoice();
            
            switch (choice) {
                case 1:
                    CreateOperation.createPerson();
                    break;
                case 2:
                    readSubMenu();
                    break;
                case 3:
                    UpdateOperation.updatePerson();
                    break;
                case 4:
                    deleteSubMenu();
                    break;
                case 5:
                    demonstrateProgrammaticOperations();
                    break;
                case 6:
                    System.out.println("Thank you for using JSON CRUD Demo!");
                    System.exit(0);
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
            
            System.out.println("\nPress Enter to continue...");
            scanner.nextLine();
        }
    }
    
    private static void displayMenu() {
        System.out.println("\n==============================================");
        System.out.println("              MAIN MENU");
        System.out.println("==============================================");
        System.out.println("1. CREATE - Add new person");
        System.out.println("2. READ - View persons");
        System.out.println("3. UPDATE - Modify person");
        System.out.println("4. DELETE - Remove person");
        System.out.println("5. DEMO - Programmatic operations");
        System.out.println("6. EXIT");
        System.out.println("==============================================");
        System.out.print("Enter your choice (1-6): ");
    }
    
    private static void readSubMenu() {
        System.out.println("\n=== READ OPTIONS ===");
        System.out.println("1. View all persons");
        System.out.println("2. View person by ID");
        System.out.println("3. Search persons by name");
        System.out.print("Enter your choice (1-3): ");
        
        int choice = scanner.nextInt();
        scanner.nextLine(); // consume newline
        
        switch (choice) {
            case 1:
                ReadOperation.readAllPersons();
                break;
            case 2:
                ReadOperation.readPersonById();
                break;
            case 3:
                ReadOperation.searchPersonsByName();
                break;
            default:
                System.out.println("Invalid choice.");
        }
    }
    
    private static void deleteSubMenu() {
        System.out.println("\n=== DELETE OPTIONS ===");
        System.out.println("1. Delete person by ID");
        System.out.println("2. Delete all persons");
        System.out.print("Enter your choice (1-2): ");
        
        int choice = scanner.nextInt();
        scanner.nextLine(); // consume newline
        
        switch (choice) {
            case 1:
                DeleteOperation.deletePerson();
                break;
            case 2:
                DeleteOperation.deleteAllPersons();
                break;
            default:
                System.out.println("Invalid choice.");
        }
    }
    
    private static void demonstrateProgrammaticOperations() {
        System.out.println("\n=== PROGRAMMATIC OPERATIONS DEMO ===");
        
        // Create persons programmatically
        System.out.println("1. Creating persons programmatically:");
        CreateOperation.createPerson("Alice Johnson", "alice@example.com", 28);
        CreateOperation.createPerson("Bob Wilson", "bob@example.com", 35);
        
        // Read operations
        System.out.println("\n2. Reading person by ID:");
        Person person = ReadOperation.getPersonById(1);
        if (person != null) {
            System.out.println("Found: " + person);
        }
        
        // Update operations
        System.out.println("\n3. Updating person programmatically:");
        UpdateOperation.updatePersonEmail(1, "alice.johnson@newcompany.com");
        UpdateOperation.updatePersonAge(2, 36);
        
        // Display updated data
        System.out.println("\n4. Viewing all persons after updates:");
        ReadOperation.readAllPersons();
    }
    
    private static int getChoice() {
        try {
            int choice = scanner.nextInt();
            scanner.nextLine(); // consume newline
            return choice;
        } catch (Exception e) {
            scanner.nextLine(); // consume invalid input
            return -1;
        }
    }
    
    private static void initializeSampleData() {
        // Check if we need to create sample data
        if (JsonUtility.readPersonsFromFile().isEmpty()) {
            System.out.println("Initializing with sample data...");
            CreateOperation.createPerson("John Doe", "john.doe@email.com", 30);
            CreateOperation.createPerson("Jane Smith", "jane.smith@email.com", 25);
            CreateOperation.createPerson("Mike Brown", "mike.brown@email.com", 40);
            System.out.println("Sample data created successfully!");
        }
    }
} 