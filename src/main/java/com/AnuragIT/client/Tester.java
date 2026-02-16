package com.AnuragIT.client;
import com.AnuragIT.dao.ProductDAO;
import com.AnuragIT.dao.impl.ProductDAOImpl;
import com.AnuragIT.entity.ProductEntity;

public class Tester {
	public static void main(String[] args) {
		ProductDAO dao = new ProductDAOImpl();
//		ProductEntity entity  =  new ProductEntity();
//		entity.setProductId(04);
//		entity.setProductName("HP Pavelion");
//		entity.setQuantity(1000);
//		entity.setUnitprice(60000);
//		dao.saveProduct(entity);
//		System.out.println(entity);
//		entity.setUpdaatedOn(null); do not call this method , this meehtod is aautomatically called by hibernate after updating 
//		entity.setCreateOn(null); do not call this method , this meehtod is aautomatically called by hibernate 
//		ProductEntity p  = dao.updateProduct(04, 58000);
//		System.out.println(p);
//		
		dao.deleteProductById(03);
	}

}


