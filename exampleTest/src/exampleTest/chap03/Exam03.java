package exampleTest.chap03;

import java.util.Scanner;

//키보드로부터 점수를 입력받아 기준에 따라 학점 출력
//점수범위: 0 ~ 100. 점수 범위를 벗어날 경우 “점수를 올바르게 입력해주세요.” 출력
//90점 이상: A, 80점 이상: B, 70점 이상: C, 70점 미만: F
public class Exam03 {

	public static void main(String[] args) {

		// 1. 점수를 입력받음
		Scanner scan = new Scanner(System.in);

		try {
			System.out.print("점수를 입력하세요(0-100): ");
			int score = Integer.parseInt(scan.nextLine());

			// 2. 점수가 기준에 맞지 않을때 종료
			if (!(score >= 0 && score <= 100)) {
				System.out.println("점수를 올바르게 입력해주세요.");
				return;
			}
			
			if (score >= 90 && score <= 100) {
				System.out.println("A등급");
			} else if(score >= 80 && score < 90) {
				System.out.println("B등급");
			} else if(score >= 70 && score < 80) {
				System.out.println("C등급");
			} else {
				System.out.println("F등급");
			}
			
		} catch (NumberFormatException e) {
			System.out.println("숫자를 올바르게 입력해주세요.");
		} catch (Exception e) {
			System.out.println("예외발생");
		}
		
		System.out.println("The end");
	}
}
