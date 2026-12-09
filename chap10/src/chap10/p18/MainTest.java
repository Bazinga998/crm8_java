package chap10.p18;

public class MainTest {

	public static void main(String[] args) {
		// B 객체생성 (부모 A 객체생성, 자식 B 객체생성)
		B b = new B(10, 20);
		
		System.out.println(b.getM());
		System.out.println(b.getN());
		
		b.abc();
		b.bcd();

		System.out.println(b.toString());
	}

}
