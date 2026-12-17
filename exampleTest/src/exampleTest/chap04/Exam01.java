package exampleTest.chap04;

import java.util.Scanner;

//사용자로부터 한개의 값을 입력받아 그값부터 1까지 출력
//단, 입력한 값은 1보다 크거나 같아야 합니다
public class Exam01 {

	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		int num = 0;

		// 무한루프
		for (; true;) {
			// 1. 사용자로부터 0 이상수를 입력받는다.
			System.out.print("1이상의 숫자를 입력해주세요: ");
			try {
				num = Integer.parseInt(scan.nextLine());
				
			} catch (NumberFormatException e) {
				System.out.println("올바른 데이터를 입력해주세요.");
				continue;
			} catch (Exception e) {
				System.out.println("예외발생");
				continue;
			} 

			if (num >= 1) {
				break;
			}
			System.out.println("숫자범위에 들어오지 않습니다. 종료");
		}

		for (int i = num; i >= 1; i--) {
			System.out.printf("%5d", i);
		}
		System.out.println("\n 프로그램종료");
	}
}
