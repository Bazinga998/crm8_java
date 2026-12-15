package chap14.p11;

public class MultiExceptionTest {

	public static void main(String[] args) {
		// 두가지 이상의 예외가 발생한 것을 처리
		
		try {
			System.out.println(3/1);
			int number = Integer.parseInt("20asfd");
		} catch ( NumberFormatException | ArithmeticException e) {
			System.out.println("숫자로 변경할 수 없는 값을 입력하였습니다.");
		} catch (Exception e) {
			System.out.printf("예외 처리 발생 %s \n", e.toString());
		} finally {
			System.out.println("프로그램 종료");
		}
	}
}
