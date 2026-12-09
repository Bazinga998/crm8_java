package chap09.p15;

public class StaticTest2 {

	public static void main(String[] args) {
		// Product 객체를 3개 만든다.
		Product pro1 = new Product("패딩", 10000, 10);
		Product pro2 = new Product("니트", 5000, 9);
		Product pro3 = new Product("후드", 5000, 8);

		// 정적멤버변수에 공통인 학교이름을 부여한다.
		Product.shopName = "하이쇼핑몰";

		// 출력
		System.out.printf("%s \n", pro1);
		System.out.printf("%s \n", pro2);
		System.out.printf("%s \n", pro3);

		// 현재 Product의 객체카운트는 얼마?
		System.out.printf("Product객체수 %d \n", Product.productObjectCount);

	}

}
