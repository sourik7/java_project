package com.example;

import java.util.*;
//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() {

            Scanner sc = new Scanner(System.in);
            ProductService service = new ProductService();
            while (true) {
                System.out.println("\n===== Product Management Menu =====");
                        System.out.println("1. Add Product");
                System.out.println("2. View Product by ID");
                System.out.println("3. Update Product");
                System.out.println("4. Delete Product");
                System.out.println("5. Display All Products");
                System.out.println("6. Sort by Name");
                System.out.println("7. Sort by Price");
                System.out.println("8. Exit");
                System.out.print("Enter choice: ");
                int choice = sc.nextInt();
                try {
                    switch (choice) {
                        case 1:
                            System.out.print("Enter ID: ");
                            int id = sc.nextInt();
                            sc.nextLine();
                            System.out.print("Enter Name: ");
                            String name = sc.nextLine();
                            System.out.print("Enter Price: ");
                            double price = sc.nextDouble();
                            service.addProduct(new Product(id, name, price));
                            System.out.println("Product Added Successfully!");
                            break;
                        case 2:
                            System.out.print("Enter ID: ");
                            id = sc.nextInt();
                            System.out.println(service.getProduct(id));
                            break;
                        case 3:
                            System.out.print("Enter ID: ");
                            id = sc.nextInt();
                            sc.nextLine();
                            System.out.print("Enter New Name: ");
                            name = sc.nextLine();
                            System.out.print("Enter New Price: ");
                            price = sc.nextDouble();
                            service.updateProduct(id, name, price);
                            System.out.println("Product Updated!");
                            break;
                        case 4:
                            System.out.print("Enter ID: ");
                            id = sc.nextInt();
                            service.deleteProduct(id);
                            System.out.println("Product Deleted!");
                            break;
                        case 5:
                            service.displayAll();
                            break;
                        case 6:
                            service.sortByName();
                            break;
                        case 7:
                            service.sortByPrice();
                            break;
                        case 8:
                            System.out.println("Exiting... Goodbye!");
                            sc.close();
                            System.exit(0);
                        default:
                            System.out.println("Invalid Choice! Try again.");
                    }
                } catch (Exception e) {
                    System.out.println("Error: " + e.getMessage());
                }
            }
        }
    }
