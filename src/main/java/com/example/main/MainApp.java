package com.example.main;

import com.example.dao.ProductDAO;
import com.example.entity.Product;
import java.util.List;
import java.util.Scanner;

public class MainApp 
{
    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);
        ProductDAO dao = new ProductDAO();
        int choice;

        do 
        {
            System.out.println("\n CRUD USING HIBERNATE MENU ");
            System.out.println("1. Insert Product");
            System.out.println("2. Get Product Details by ID");
            System.out.println("3. Get All Products Details");
            System.out.println("4. Update Product");
            System.out.println("5. Delete Product");
            System.out.println("6. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) 
            {
                case 1:
                    System.out.print("Enter Product Name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter Description: ");
                    String desc = sc.nextLine();
                    System.out.print("Enter Price: ");
                    double price = sc.nextDouble();
                    System.out.print("Enter Quantity: ");
                    int qty = sc.nextInt();

                    Product p = new Product(name, desc, price, qty);
                    dao.saveProduct(p);
                    break;

                case 2:
                    System.out.print("Enter Product ID: ");
                    int id = sc.nextInt();
                    Product pr = dao.getProduct(id);
                    if (pr != null) 
                    {
                        System.out.println("ID: " + pr.getId());
                        System.out.println("Name: " + pr.getName());
                        System.out.println("Description: " + pr.getDescription());
                        System.out.println("Price: " + pr.getPrice());
                        System.out.println("Quantity: " + pr.getQuantity());
                    } 
                    else 
                    {
                        System.out.println("Product not found.");
                    }
                    break;

                case 3:
                    List<Product> list = dao.getAllProducts();
                    if (list.isEmpty()) 
                    {
                        System.out.println("No products found.");
                    } 
                    else 
                    {
                        for (Product prod : list) 
                        {
                            System.out.println(prod.getId() + " | " +
                                               prod.getName() + " | " +
                                               prod.getDescription() + " | " +
                                               prod.getPrice() + " | " +
                                               prod.getQuantity());
                        }
                    }
                    break;

                case 4:
                    System.out.print("Enter Product ID to Update: ");
                    int uid = sc.nextInt();
                    sc.nextLine();

                    Product up = dao.getProduct(uid);
                    if (up != null) 
                    {
                        System.out.print("Enter New Name: ");
                        up.setName(sc.nextLine());
                        System.out.print("Enter New Description: ");
                        up.setDescription(sc.nextLine());
                        System.out.print("Enter New Price: ");
                        up.setPrice(sc.nextDouble());
                        System.out.print("Enter New Quantity: ");
                        up.setQuantity(sc.nextInt());

                        dao.updateProduct(up);
                    } 
                    else 
                    {
                        System.out.println("Product not found.");
                    }
                    break;

                case 5:
                    System.out.print("Enter Product ID to Delete: ");
                    int did = sc.nextInt();
                    dao.deleteProduct(did);
                    break;

                case 6:
                    System.out.println("Exiting Application");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 6);

        sc.close();
    }
}
