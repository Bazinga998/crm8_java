package chap12.p28;

public interface B {
	//멤변(정적멤버상수:명시적초기값)
	// public static final int B_DATA = 20;
	int B_DATA = 20;
	
  //생성자없음(힙영역에 객체를 만들 수 없음)
	
  //멤함(추상멤버함수)
	//	public abstract void bcd();
	void bcd();
}
