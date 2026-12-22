package exampleTest.chap06_1;

import java.util.Objects;

public class Product implements Comparable<Product>{
	//멤변(인멤): 상품번호, 가격, 브랜드, 상품명
	private int productNo;
	private int price;
	private String brand;
	private String productName;
	
	//생성자(디생,매생,this)
	public Product() {
		this(0, 0, null, null);
	}

	public Product(int productNo, int price, String brand, String productName) {
		this.productNo = productNo;
		this.price = price;
		this.brand = brand;
		this.productName = productName;
	}
	
	//멤함(겟터,셋터,오버라이딩(equals,hashcode,toString)), information
	public int getProductNo() {
		return productNo;
	}

	public void setProductNo(int productNo) {
		this.productNo = productNo;
	}

	public int getPrice() {
		return price;
	}

	public void setPrice(int price) {
		this.price = price;
	}

	public String getBrand() {
		return brand;
	}

	public void setBrand(String brand) {
		this.brand = brand;
	}

	public String getProductName() {
		return productName;
	}

	public void setProductName(String productName) {
		this.productName = productName;
	}
	
	public void information() {
		System.out.printf("%s \n", this.toString());
	}
	
	@Override
	public int hashCode() {
		return Objects.hash(productNo);
	}

	@Override
	public boolean equals(Object obj) {
		if (!(obj instanceof Product)) {
			return false;
		}
		Product product = (Product) obj;
		return this.productNo == product.productNo;
	}

	@Override
	public String toString() {
		return "Product [productNo=" + productNo + ", price=" + price + ", brand=" + brand + ", productName=" + productName
		    + "]";
	}

	@Override
	public int compareTo(Product product) {
		return this.productNo - product.productNo;
	}
	
	//이너클래스(인스턴스 이너클래스, 정적 이너클래스, 지역 이너클래스)
	//이너인터페이스(정적 이너인터페이스)
}
