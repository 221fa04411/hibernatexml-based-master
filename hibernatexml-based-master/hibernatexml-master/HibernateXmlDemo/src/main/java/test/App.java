package test;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class App { 
	public static void main(String[] args) {
		SessionFactory factory = new Configuration().configure("hibernate.cfg.xml").buildSessionFactory();
		person p1 = new person(5, "vaishu", "GUNTUR", "2218704411");
		person p2 = new person(10, "sai", "VIJAYAWADA", "234523145");
		Session session = factory.openSession();
		Transaction tx = session.beginTransaction();

		session.persist(p1);

		tx.commit();

		factory.close();
	}

}
