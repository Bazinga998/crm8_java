package chap13.p08;

import chap13.p08.A.StaticInnerA;

public class InnerMain {

	public static void main(String[] args) {
		// 인스턴스멤버 이너클래스를 객체 생성시키는 방법
		// 아우터클래스 a = new아우터클래스();
		// 아우터클래스.이너클래스b = 아우터클래스객체.new 이너클래스();
		
		// 정적멤버 클래스를 객체 생성시키는 방법
		// 아우터클래스.이너클래스a = new아우터클래스객체.이너클래스();	
		A.StaticInnerA sia = new A.StaticInnerA();
		sia.bcd();
		System.out.printf("StaticInnerA.ssia = %d \n", StaticInnerA.ssia);
	}
}
