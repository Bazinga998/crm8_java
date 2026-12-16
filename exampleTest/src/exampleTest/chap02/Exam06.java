package exampleTest.chap02;

import java.util.Scanner;

//나이를 키보드로 입력받아 
//어린이인지, 청소년인지, 성인인지 출력
//어린이: 13세이하, 청소년: 13세초과~ 19세이하, 성인: 19세초과
public class Exam06 {

	public static void main(String[] args) {
		//예외설정
		//1. 키보드 입력
		Scanner scan = new Scanner(System.in);
		System.out.print("나이: ");
		String age = scan.nextLine();
		try {
			
			//2. 입력받은 값 정수 변환
			int age1 = Integer.parseInt(age);
			
			//3. 나이 구분, 출력
			if (age1 >= 0 && age1 <= 13) {
				System.out.println("어린이");
			} else if(age1 > 13 && age1 <= 19) {
				System.out.println("청소년");
			} else {
				System.out.println("성인");
			}
			
		} catch (NumberFormatException e) {
			System.out.println("숫자를 입력해주세요.");
		} catch (Exception e) {
			System.out.printf("예외 발생 %s \n", e.toString());
		}
		
		//4. 종료
		scan.close();
		System.out.println("The end");
	}

}
