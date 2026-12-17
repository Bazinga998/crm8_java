package exampleTest.chap02;

import java.util.Scanner;

// 키보드로 입력받은 값들을 변수에 기록하고 
// 저장된 변수값을 화면에 출력
// 이때, 성별이 ‘M’이면 남학생, ‘M’이 아니면 여학생으로 출력되도록 처리
public class Exam05 {
	public static void main(String[] args) {
		
		// 예외발생 방어
		// 1. 키보드 입력
		Scanner scan = new Scanner(System.in);
		System.out.print("이름: \n");
		String name = scan.nextLine();
		System.out.print("학년: \n");
		String grade = scan.nextLine();
		System.out.print("반: \n");
		String ban = scan.nextLine();
		System.out.print("번호: \n");
		String num = scan.nextLine();
		System.out.print("성별(m/f): \n");
		String gender = scan.nextLine();
		System.out.print("성적: \n");
		String score = scan.nextLine();
		try {
			
			// 2. 입력받은 수 정수로 형변환
			int grade1 = Integer.parseInt(grade);
			int ban1 = Integer.parseInt(ban);
			int num1 = Integer.parseInt(num);
			double score1 = Double.parseDouble(score);
			
			// 3. 남여구분
			String result = "";
			
			if (gender.equals("M") || gender.equals("m")) {
				result = "남학생";
			} else if (gender.equals("F") || gender.equals("f")) {
				result = "여학생";
			} else {
				System.out.println("다시 입력해주세요.");
			}
			
			// 4. 출력
			System.out.printf("-이름: %s \n", name);
			System.out.printf("-학년: %d \n", grade1);
			System.out.printf("-반: %d \n", ban1);
			System.out.printf("-번호: %d \n", num1);
			System.out.printf("-성별(m/f): %s \n", result);
			System.out.printf("-성적: %.2f \n", score1);
			System.out.printf("%d학년 %d반 %d번 %s %s의 성적은 %.2f이다. \n", 
					grade1, ban1, num1, name, result, score1);
			
		} catch ( NumberFormatException e) {
			System.out.println("다시 입력해주세요");
		} catch (Exception e) {
			System.out.println("예외 발생");
		}

		// 5. 종료
		scan.close();
		System.out.println("The end");
	}
}
