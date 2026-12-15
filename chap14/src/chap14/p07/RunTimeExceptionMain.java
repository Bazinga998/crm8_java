package chap14.p07;

public class RunTimeExceptionMain {

	public static void main(String[] args) {
		// RunTimeExceptionMain : 컴파일할 때에는 에러가 발생하지 않음
		// 실행할때 예외가 발생함
		// ArithmeticException : 연산예외

		try {
			int data = 3 / 1;
			System.out.printf("data = %d \n", data);
		} catch (ArithmeticException e) {
			System.out.println("연산예외가 발생했습니다.");
		} catch (Exception e) {
			System.out.println("예외가 발생했습니다.");
		} finally {
			System.out.println("예외가 발생하든 안하든 무조건 실행하는 문장이다.");
			
			//자원반납시에는
			//if (scan != null) { scan.close(); }
		}
		System.out.println("The end");
	}
}
