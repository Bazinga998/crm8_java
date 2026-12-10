package exampleTest.chap01;

import java.util.Scanner;

public class Exam02 {

	public static void main(String[] args) {
		// 키보드로 두개의 정수를 입력받아 
		// 두 수의 합, 차, 곱, 나누기 한 몫과 나머지를 출력
		
		// 키보드에서 값을 입력받는 기능
		Scanner scan = new Scanner(System.in);
		
		System.out.printf("첫 번째 정수 : ");
		String num1 = scan.nextLine();

		System.out.printf("두 번째 정수 : ");
		String num2 = scan.nextLine();

	}

}
