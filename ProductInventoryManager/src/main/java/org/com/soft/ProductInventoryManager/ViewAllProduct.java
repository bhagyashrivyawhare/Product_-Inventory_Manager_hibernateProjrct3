package org.com.soft.ProductInventoryManager;

import java.util.List;
import java.util.Scanner;

import org.com.soft.ProductInventoryManager.entity.Products;
import org.com.soft.ProductInventoryManager.utility.ProductManagerUtility;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

public class ViewAllProduct {
	public void view_All_Products() {
		Scanner sc=new Scanner(System.in);
		System.out.println("Press any key:");
	
	SessionFactory factory=ProductManagerUtility.getsessionfactory();
	Session session=factory.openSession();
	Transaction transaction=session.beginTransaction();
	List<Products>product=session.createNativeQuery("select * from products",Products.class).getResultList();
	product.stream().forEach(x->System.out.println(x.toString()));
	transaction.commit();
	session.close();
	}	

}
