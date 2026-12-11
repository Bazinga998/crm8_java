package chap12.p15;

public interface A {
	//멤변(정적멤버상수:명시적초기값)
	public static final int A_DATA = 10;
	
  //생성자없음(힙영역에 객체를 만들 수 없음)
	
  //멤함(추상멤버함수)
	public abstract void abc();
}
