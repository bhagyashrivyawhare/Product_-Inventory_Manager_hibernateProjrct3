package org.com.soft.ProductInventoryManager.utility;

import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class ProductManagerUtility {
	private ProductManagerUtility() {
		
	}
	private static SessionFactory sessionfactory;
	public static SessionFactory getsessionfactory() {
		if(sessionfactory==null) {
			sessionfactory=new Configuration().configure("hibernate.cfg.xml").buildSessionFactory();
			
		}
		return sessionfactory;
		
	}

}
