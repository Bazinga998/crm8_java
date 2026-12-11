package exampleTest.chap01;

import java.util.Scanner;

public class Exam03 {

	public static void main(String[] args) {
		// 키보드에서 값을 입력받는 기능
		// 가로: 13.5
		// 세로: 41.7
		Scanner scan = new Scanner(System.in);

		System.out.printf("가로 : ");
		double width = Double.parseDouble(scan.nextLine());

		System.out.printf("세로 : ");
		double height = Double.parseDouble(scan.nextLine());

		Rectangle rectangle = new Rectangle(width, height);
		System.out.println(rectangle.toString());

	}

}
