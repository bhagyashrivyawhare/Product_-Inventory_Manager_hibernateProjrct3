package org.com.soft.ProductInventoryManager;

import java.util.Scanner;

import org.com.soft.ProductInventoryManager.entity.Products;
import org.com.soft.ProductInventoryManager.utility.ProductManagerUtility;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

public class Updateproduct {
	public void updateQuality() {
		SessionFactory factory=ProductManagerUtility.getsessionfactory();
		Session session=factory.openSession();
		Transaction transaction=session.beginTransaction();
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter product id:");
		int id=sc.nextInt();
		Products p=session.get(Products.class, id);
		 
		System.out.println("enter update quality:");
		int quality=sc.nextInt();
		p.setQuality(quality);
		
		
transaction.commit();
session.close();
		
		
		
	}

}
