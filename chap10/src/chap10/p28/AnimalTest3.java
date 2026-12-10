package chap10.p28;

import chap10.p16.B;

public class AnimalTest3 {

	public static void main(String[] args) {
		// Animal 객체를 만들어서 m이라는 멤버변수를 출력한다.
		Animal a = new Animal();
		a.staticPrint();
		
		// Bird 객체를 만들어서 m이라는 멤버를 출력한다. (부모.정적메소드, 자식.정적메소드)
		Bird bird = new Bird();
		bird.staticPrint();
		
		// Animal a = new Bird() 부모참조변수 = 자식의 번지
		// 오버라이딩을 하게 되면 a.cry() // 부모cry가 아니라 자식cry가 불려짐 (다형성구현)
		// a.m  자식.m
		Animal a2 = new Bird();
		a2.staticPrint();
	}
}
