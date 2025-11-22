package org.com.soft.ProductInventoryManager;

import java.util.Scanner;

/**
 * Hello world!
 */
public class App {
    public static void main(String[] args) {
        System.out.println("Hello World!");
        System.out.println("Product Inventory Manager!");
        System.out.println("Choose an option:"+"\n1. Add product"+"\n2. View all products"+"\n3. Update quantity"+"\n4. Delete product by ID");
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a choice");
        int choice=sc.nextInt();
        switch(choice) {
        case 1:
        	AddProduct ap=new AddProduct();
        	ap.addNewProduct();
        	break;
        	
        case 2:
        	ViewAllProduct va=new ViewAllProduct();
        	va.view_All_Products();
        	break;
        case 3:
        	Updateproduct up=new Updateproduct();
        	up.updateQuality();
        	break;
        case 4:
        	DeleteProduct dp=new DeleteProduct();
        	dp.deleteProductById();
        	break;
        	default:
        		System.out.println("invalid input");
        	
        	
        }
    }
}
