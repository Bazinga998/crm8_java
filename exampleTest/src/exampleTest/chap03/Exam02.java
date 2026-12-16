package exampleTest.chap03;

import java.util.Scanner;

//키보드로 입력받은 정수 값이 
//양수이면서 짝수인 경우 “짝수다”를 출력하고
//짝수가 아니면 “홀수다”를 출력
//양수가 아니면 “양수만 입력해주세요“ 출력
public class Exam02 {

	public static void main(String[] args) {

		Scanner scan = new Scanner(System.in);

		System.out.println("1. 입력, 2. 수정, 3. 삭제, 4. 조회, 7. 종료");
		System.out.println("메뉴 번호 선택: ");
		int no = Integer.parseInt(scan.nextLine());

		
	}
}
