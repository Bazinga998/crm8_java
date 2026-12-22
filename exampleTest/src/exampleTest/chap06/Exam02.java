package exampleTest.chap06;

public class Exam02 {

	public static void main(String[] args) {
		// 1. Product02 객체생성
		Product02 b1 = new Product02();
		b1.setTitle("클린코드");
		b1.setPublisher("로버트");
		b1.setAuthor("인사이트");
		b1.setPrice(10000);
		b1.setDiscountRate(0.1);
		
		Product02 b2 = new Product02("클린코드", "위키북", "조영호");
		b2.setPrice(1000);
		b2.setDiscountRate(0.15);
		
		Product02 b3 = new Product02("실용주의", "인사이트", "앤드류", 20000, 0.2);
		
		// 2. 출력
		b1.inform();
		b2.inform();
		b3.inform();
	}
}