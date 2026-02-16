package com.AnuragIT.entity;
import java.time.LocalDateTime;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

@Entity
@Table(name="tbl_products")
public class ProductEntity {
	@Id
	@Column(name = "product_id")
	private Integer productId;
	
	@Column(name = "product_name")
	private String productName;
	
	@Column(name = "quantity")
	private Integer quantity;
	
	@Column(name = "unit_price")
	private Double unitPrice;
	
	@Column(name = "CREATED_ON")
	@CreationTimestamp
	private LocalDateTime createOn;
	
	@Column(name = "LASTUPDATED_ON")
	@UpdateTimestamp
	private LocalDateTime updaatedOn;

	public Integer getProductId() {
		return productId;
	}

	public void setProductId(Integer productId) {
		this.productId = productId;
	}

	public String getProductName() {
		return productName;
	}

	public void setProductName(String productName) {
		this.productName = productName;
	}

	public Integer getQuantity() {
		return quantity;
	}

	public void setQuantity(Integer quantity) {
		this.quantity = quantity;
	}

	public Double getUnitprice() {
		return unitPrice;
	}

	public void setUnitprice(double i) {
		this.unitPrice = i;
	}

	public LocalDateTime getCreateOn() {
		return createOn;
	}

	public void setCreateOn(LocalDateTime createOn) {
		this.createOn = createOn;
	}

	public LocalDateTime getUpdaatedOn() {
		return updaatedOn;
	}

	public void setUpdaatedOn(LocalDateTime updaatedOn) {
		this.updaatedOn = updaatedOn;
	}

	@Override
	public String toString() {
		return "ProductEntity [productId=" + productId + ", productName=" + productName + ", quantity=" + quantity
				+ ", unitprice=" + unitPrice + ", createOn=" + createOn + ", updaatedOn=" + updaatedOn + "]";
	}
	
}
