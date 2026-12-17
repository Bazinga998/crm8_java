package chap16.p06;

public class GenericMain {

	public static void main(String[] args) {
		//Goods1 객체생성
		//Goods2 객체생성
		Apple apple = new Apple();
		Pencil pencil = new Pencil();

		//Goods에 Apple, Pencil 등록
		Goods<Apple> goods = new Goods<Apple>(apple);
		goods.setT(apple);
		Apple apple3 = goods.getT();
		
		Goods<Pencil> goods3 = new Goods<Pencil>(pencil);
		goods3.setT(pencil);
		Pencil pencil3 = goods3.getT();		
		
		//전체모든 클래스를 만들지 않고, Object멤버변수로 하게되면, 하개만 생성하면된다.
		//문제점: 다운캐스팅, 해당캐스팅이 아니면 , ClassCastException 발생
		//Object대신에 generic 다운캐스팅과 ClassCastException 발생하지 않음

		Goods<String> goods4 = new Goods<String>("사과");
		goods4.setT(new String("바나나"));
		String str = goods4.getT();
	}
}
