package exampleTest.chap04;

import java.util.Scanner;

//별표가 입력한 값 갯수만큼 출력되도록 구현
public class Exam04 {

	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		int num = 0;

		// 2. 무한루프
		while (true) {
			// 1.별표의 갯수입력(1개이상 입력요청)
			System.out.print("별표정수입력(1이상): ");
			
			try {
				num = Integer.parseInt(scan.nextLine());
			} catch (Exception e) {
			 System.out.println("숫자패턴이 아닙니다.");
				continue;
			}
			
			if (num >= 1) {
				break;
			}
			System.out.println("올바른 숫자값을 입력해주세요");
		}
		System.out.printf("별표 갯수: %d \n", num);
		System.out.println("The end");
	}
}
