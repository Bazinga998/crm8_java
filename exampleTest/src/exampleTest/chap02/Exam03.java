package exampleTest.chap02;

import java.util.Scanner;

// 키보드로 입력받은 하나의 정수가 짝수이면 "짝수다",
// 짝수가 아니면 “홀수다" 출력
public class Exam03 {
	public static void main(String[] args) {
		
		// 1. 키보드 입력
		Scanner scan = new Scanner(System.in);
		System.out.print("정수 입력: ");
		String data = scan.nextLine();
		try {
			
			// 2. 입력받은 문자열 정수 형변환
			int number = Integer.parseInt(data);
			
			// 3. 정수가 짝수이면 짝수, 아니면 홀수
			if (number %2 == 0) {
				System.out.println("짝수입니다");
			} else {
				System.out.println("홀수입니다");
			} 
			
		} catch (NumberFormatException e) {
			System.out.println("정수를 다시 입력하세요.");
		} catch (Exception e) {
			System.out.println("예외 발생");
		}
		
		// 4. 종료
		scan.close();
		System.out.println("The end");
	}
}
