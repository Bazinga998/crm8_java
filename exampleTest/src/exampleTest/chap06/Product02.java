package exampleTest.chap06;

import java.util.Objects;

public class Product02 {
	// 멤변(인멤): 제목, 출판사, 저자, 가격, 할인율
	private String title;
	private String publisher;
	private String author;
	private int price;
	private double discountRate;

	// 생성자(디생,매생,this)
	public Product02() {
		this(null, null, null, 0, 0.0);
	}
	
	public Product02(String title, String publisher, String author) {
		this(title, publisher, author, 0, 0.0);
	}

	public Product02(String title, String publisher, String author, int price, double discountRate) {
		this.title = title;
		this.publisher = publisher;
		this.author = author;
		this.price = price;
		this.discountRate = discountRate;
	}

	// 멤함(겟터,셋터,오버라이딩(equals,hashcode,toString))
	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public String getPublisher() {
		return publisher;
	}

	public void setPublisher(String publisher) {
		this.publisher = publisher;
	}

	public String getAuthor() {
		return author;
	}

	public void setAuthor(String author) {
		this.author = author;
	}

	public int getPrice() {
		return price;
	}

	public void setPrice(int price) {
		this.price = price;
	}

	public double getDiscountRate() {
		return discountRate;
	}

	public void setDiscountRate(double discountRate) {
		this.discountRate = discountRate;
	}

	@Override
	public int hashCode() {
		return Objects.hash(title);
	}
	
	@Override
	public boolean equals(Object obj) {
		if (!(obj instanceof Product02)) {
			return false;
		}
		Product02 product = (Product02) obj;
		return this.title.equals(product.title);
	}

	@Override
	public String toString() {
		return "Product02 [title=" + title + ", publisher=" + publisher + ", author=" + author + ", price=" + price
		    + ", discountRate=" + discountRate + "]";
	}

	public void inform() {
		System.out.printf("%s \n", this.toString());
	}
	
	public int compareTo(Product02 product2) {
		// 0, 양수, 음수
		return this.title.compareTo(product2.title);
	}
}