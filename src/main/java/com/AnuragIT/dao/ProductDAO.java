package com.AnuragIT.dao;

import com.AnuragIT.entity.ProductEntity;

public interface ProductDAO {
	abstract ProductEntity saveProduct(ProductEntity product);
	abstract ProductEntity loadProduct(Integer productId);
	abstract void deleteProductById(Integer productId);
	abstract ProductEntity updateProduct(Integer productId, double new_Unit_Price);
}
