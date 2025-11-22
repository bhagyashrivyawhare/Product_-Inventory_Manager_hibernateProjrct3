package org.com.soft.ProductInventoryManager;

import java.util.Scanner;

import org.com.soft.ProductInventoryManager.entity.Products;
import org.com.soft.ProductInventoryManager.utility.ProductManagerUtility;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

public class AddProduct {
	public void addNewProduct() {
		SessionFactory factory=ProductManagerUtility.getsessionfactory();
		Session session=factory.openSession();
		Transaction transaction=session.beginTransaction();
		Products p=new Products();
		Scanner sc=new Scanner(System.in);
		System.out.println("enter product id:");
		p.setId(sc.nextInt());
		System.out.println("Enter product name:");
		p.setName(sc.next());
		System.out.println("Enter product price:");
		p.setPrice(sc.nextDouble());
		System.out.println("Enter product quality:");
		p.setQuality(sc.nextInt());
		System.out.println("enter product manufacturer:");
		p.setManufacturer(sc.next());
		session.persist(p);
		transaction.commit();
		session.close();
		
		
	}

}
