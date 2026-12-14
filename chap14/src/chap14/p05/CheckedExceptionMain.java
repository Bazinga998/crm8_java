package chap14.p05;

public class CheckedExceptionMain {

	public static void main(String[] args) {
		// Checked Exception
		// 2초동안 정지한다.
		System.out.println("출력1");
		try {
			Thread.sleep(2000);
		} catch (InterruptedException e) {
			System.out.println("1초동안에 인터럽트 발생하였습니다.");
		}
		System.out.println("출력2");
	}
}