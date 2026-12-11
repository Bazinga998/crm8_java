package chap12.p28;

public interface A {
	//멤변(정적멤버상수:명시적초기값)
	public static final int A_DATA = 10;
	
  //생성자없음(힙영역에 객체를 만들 수 없음)
	
  //멤함(추상멤버함수, 디폴트메서드, 정적메서드)
	//추상메소드
	public abstract void abc();
	//디폴트메소드
	default void append() {
		System.out.println("디폴트 함수입니다.");
	};
	//정적메소드
	public static void staticAbc() {
		System.out.println("인터페이스에 정적메소드 함수입니다");
	}
}
