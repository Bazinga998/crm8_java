package exampleTest.chap01;

import java.util.Scanner;

public class Exam04 {

	public static void main(String[] args) {
		// 키보드에서 값을 입력받는 기능
		// 문자: apple
		Scanner scan = new Scanner(System.in);

		System.out.printf("문자열을 입력하세요: ");
		String name = scan.nextLine();
		
		System.out.printf("첫번째 문자: %c \n", name.charAt(0));
		System.out.printf("두번째 문자: %c \n", name.charAt(1));
		System.out.printf("세번째 문자: %c \n", name.charAt(2));
		
		//반복문으로 하는 방법
		for (int i = 0; i < name.length(); i++) {
			if (i >= 3) {
				break;
			}
			System.out.printf("%d번째 문자: %c \n", i+1, name.charAt(i));
			
		}
	}

}
