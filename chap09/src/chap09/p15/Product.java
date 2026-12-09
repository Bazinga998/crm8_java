package chap09.p15;

public class Product{
	//멤버변수(인변, 정변): private
	//인스턴스 멤버변수
	private String name;
	private int price;
	private int stock;
	
	//정적 멤버변수
	public static String shopName;
	public static int productObjectCount = 0;

	// 생성자 (디생, 매생, this통합): class
	public Product() {
		this(null, 0, 0);
	}
	
	public Product(String name, int price, int stock) {
		super();
		// 객체가 만들어질 때마다 객체카운트를 증가시킨다.
		Product.productObjectCount++;
		
		this.name = name;
		this.price = price;
		this.stock = stock;
	}

	//멤버함수 (getter, setter, calculate, print)	
	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getPrice() {
		return price;
	}

	public void setPrice(int price) {
		this.price = price;
	}

	public int getStock() {
		return stock;
	}

	public void setStock(int stock) {
		this.stock = stock;
	}

	public static String getShopName() {
		return shopName;
	}

	public static void setShopName(String shopName) {
		Product.shopName = shopName;
	}

	@Override
	public String toString() {
		String strData = String.format("shopName = %s", Product.shopName);
		return "Product [name=" + name + ", price=" + price + ", stock=" + stock + ", " + strData +"]";
	}
	
}
