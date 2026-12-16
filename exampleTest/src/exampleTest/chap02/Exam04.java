package exampleTest.chap02;

import java.util.Scanner;

// 인원수와 사탕개수를 키보드로 입력받고
// 1인당 동일하게 나눠가진 사탕개수와 나눠주고 남은 사탕의 개수를 출력
public class Exam04 {
	public static void main(String[] args) {
		
		// 1. 키보드 입력
		Scanner scan = new Scanner(System.in);
		System.out.print("인원 수: \n");
		String data = scan.nextLine();
		System.out.print("사탕 개수: \n");
		String data2 = scan.nextLine();
		try {
			
			// 2. 입력받은 수 정수로 형변환
			int people = Integer.parseInt(data);
			int candy = Integer.parseInt(data2);
			
			// 3. 사탕개수 / 인원수 = 1인당 사탕개수, 남은 사탕개수 출력
			if (people > 0 && candy > 0) {
				System.out.printf("1인당 사탕개수 = %d \n", candy / people);
				System.out.printf("남은 사탕개수 = %d \n", candy % people);
			} else {
				System.out.println("다시 작성해주세요");
			} 
			
		} catch (NumberFormatException e) {
			System.out.println("인원과 사탕수를 다시 입력해주세요.");
		} catch (Exception e) {
			System.out.println("예외발생");
		}
		
		// 4. 종료
		scan.close();
		System.out.println("The end");
	}
}
