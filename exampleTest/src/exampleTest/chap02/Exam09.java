package exampleTest.chap02;

import java.util.Scanner;

//3개의 정수를 입력받아 
//입력받은 수가 모두 같으면 true, 아니면 false를 출력
public class Exam09 {

	public static void main(String[] args) {
		
		//예외 발생
		//1. 키보드 입력
		Scanner scan = new Scanner(System.in);
		
		System.out.print("입력1: ");
		String num1 = scan.nextLine();
		System.out.print("입력2: ");
		String num2 = scan.nextLine();
		System.out.print("입력3: ");
		String num3 = scan.nextLine();
		
		try {
			
			//2. 입력 받은 수 정수로 형변환
			int one = Integer.parseInt(num1);
			int two = Integer.parseInt(num2);
			int three = Integer.parseInt(num3);
			
			//3. 수가 모두 같을 경우 true 출력
			if (one == two && two == three && one == three ) {
				System.out.println("true");
			} else {
				System.out.println("false");
			}
			
		} catch (NumberFormatException e) {
			System.out.println("숫자를 다시 입력하세요.");
		} catch (Exception e) {
			System.out.println("예외 발생");
		}
		
		//4. 종료
		scan.close();
		System.out.println("The end");
	}

}
