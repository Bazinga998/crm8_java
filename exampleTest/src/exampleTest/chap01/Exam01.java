package exampleTest.chap01;

import java.util.Scanner;

public class Exam01 {

	public static void main(String[] args) {
		// 이름, 성별, 나이, 키를 입력받아 
		// 각각의 값을 변수에 담고 출력
		// 문자열에서 특정문자를 추출하고자 할 경우: charAt(위치) 활용
		
		// 키보드에서 값을 입력받는 기능
		Scanner scan = new Scanner(System.in);
		
		System.out.printf("이름을 입력하세요 : ");
		String name = scan.nextLine();

		System.out.printf("성별을 입력하세요 (남/여) : ");
		String gender = scan.nextLine();
		
		System.out.printf("나이를 입력하세요 : ");
		String strAge = scan.nextLine();
		int age = Integer.parseInt(strAge);

		System.out.printf("키를 입력하세요(cm) : ");
		String strHeight = scan.nextLine();
		double height = Double.parseDouble(strHeight);

		System.out.printf("문자 : ");
		String str = scan.nextLine();
		char data = str.charAt(0);
		System.out.printf("unicode = %d \n", (int)data);
		
		System.out.printf("-이름: %s \n", name);
		System.out.printf("-성별: %c \n", gender.charAt(0));
		System.out.printf("-나이: %d \n", age);
		System.out.printf("-키: %.1f \n", height);
	}
}
