package exampleTest.chap03;

import java.util.Scanner;

//키보드로 두개의 정수와 연산기호를 입력받아 
//연산기호에 맞춰 연산결과를 출력
//단, 두 개의 정수 모두 양수일 때만 작동하며
//없는 연산기호를 입력했을시 “잘못 입력하였습니다. 프로그램을 종료합니다.” 출력
public class Exam04 {

	public static void main(String[] args) {

		// 1. 두 개 정수를 입력받음
		Scanner scan = new Scanner(System.in);

		System.out.print("피연산자 입력1: ");
		int num1 = Integer.parseInt(scan.nextLine());
		System.out.print("피연산자 입력2: ");
		int num2 = Integer.parseInt(scan.nextLine());
		System.out.print("연산기호(+,-,/,*,%): ");
		char operator = scan.nextLine().charAt(0);

		// 2. 두 개 정수가 모두 양수이지 않을때 프로그램 종료
		if (!(num1 >= 0 && num2 >= 0)) {
			System.out.println("두 수가 모두 양수이어야만 계산합니다. 종료");
			return;
		}
		
		switch (operator) {
		case '+':
			System.out.printf("%d + %d = %d \n", num1, num2, num1+num2);
			break;
		case '-':
			System.out.printf("%d - %d = %d \n", num1, num2, num1-num2);
			break;
		case '/':
			System.out.printf("%d / %d = %d \n", num1, num2, num1/num2);
			break;
		case '*':
			System.out.printf("%d * %d = %d \n", num1, num2, num1*num2);
			break;
		case '%':
			System.out.printf("%d %% %d = %d \n", num1, num2, num1%num2);
			break;

		default:
			System.out.println("잘못 입력하였습니다. 프로그램을 종료합니다.");
			break;
		}
		System.out.println("The end");
	}
}
