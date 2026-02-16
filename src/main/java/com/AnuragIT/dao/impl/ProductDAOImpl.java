package com.AnuragIT.dao.impl;
import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

import com.AnuragIT.dao.ProductDAO;
import com.AnuragIT.entity.ProductEntity;

public class ProductDAOImpl implements ProductDAO {
	private EntityManagerFactory factory = 
			Persistence.createEntityManagerFactory("JpaHibernatePU");
	
	
	@Override
	public ProductEntity saveProduct(ProductEntity product) {
		EntityManager entityManager = factory.createEntityManager();
		EntityTransaction tx = entityManager.getTransaction();
		tx.begin();
		try{
			entityManager.persist(product);
			tx.commit();
			System.out.println("Product is inserted to the Database....");
		}
		catch(Exception e ) {
			tx.rollback();
			System.out.println("Error in inserting the product.... ");
		}
		finally {
			entityManager.close();
		}
		return product;
	}


	@Override
	public ProductEntity loadProduct(Integer productId) {
		EntityManager entityManager = factory.createEntityManager();
		ProductEntity p = entityManager.find(ProductEntity.class, productId);
		entityManager.close();
		return p;
	}

	
	@Override
	public ProductEntity updateProduct(Integer productId, double new_Unit_Price) {
		EntityManager entityManager = factory.createEntityManager();		
		EntityTransaction tx = entityManager.getTransaction();
		ProductEntity product = null;
		tx.begin();
		try {
			product = entityManager.find(ProductEntity.class, productId);
			if(product!=null) {
				 product.setUnitprice(new_Unit_Price);
			}
			tx.commit();
			System.out.println("Product is Updated Successfully.... ");
		}
		catch(Exception e) {
			if(tx.isActive()) tx.rollback();
			System.out.println("Problem in updating the product.... ");
		}
		finally {
			entityManager.close();
		}
		return product;
	}
	

	@Override
	public void deleteProductById(Integer productId){
		EntityManager entityManager = factory.createEntityManager();
		EntityTransaction tx = entityManager.getTransaction();
		try{
			tx.begin();
			ProductEntity product = entityManager.find(ProductEntity.class, productId);
			if(product!=null) {
				entityManager.remove(product);
				tx.commit();
				System.out.println("Product is  Deleted Successfully");	
			}
			else {
				 System.out.println("Product not found with id: " + productId);
		         tx.rollback();
			}
			
		}
		catch(Exception e) {
			if(tx.isActive()) tx.rollback();
			System.out.println("Problem in Deleting the product...");
		}
		finally {
			entityManager.close();
		}
	}
}




/*
 * find() : early loading 
 * getReference() : lazy loading 
 * */





