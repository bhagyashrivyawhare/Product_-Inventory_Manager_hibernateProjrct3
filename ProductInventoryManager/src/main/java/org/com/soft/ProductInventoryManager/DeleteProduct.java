package org.com.soft.ProductInventoryManager;

import java.util.Scanner;

import org.com.soft.ProductInventoryManager.entity.Products;
import org.com.soft.ProductInventoryManager.utility.ProductManagerUtility;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

public class DeleteProduct {
	public void deleteProductById() {
		SessionFactory factory=ProductManagerUtility.getsessionfactory();
		Session session=factory.openSession();
		Transaction transaction=session.beginTransaction();
		Scanner sc=new Scanner(System.in);
		System.out.println("enter ithe product id:");
		int id=sc.nextInt();
		Products p = session.find(Products.class, id);

		session.remove(p);
		transaction.commit();
		session.close();
		
	}

}
