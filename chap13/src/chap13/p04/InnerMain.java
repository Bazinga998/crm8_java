package chap13.p04;

public class InnerMain {

	public static void main(String[] args) {
		// 아우터클래스 a = new아우터클래스();
		// 아우터클래스.이너클래스b = 아우터클래스객체.new 이너클래스();
		A a = new A(10);

		// InnerA innerA = new InnerA();
		A.InnerA innera = a.new InnerA();
		innera.bcd();
	}
}
