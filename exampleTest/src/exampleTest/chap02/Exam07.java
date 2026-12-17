package exampleTest.chap02;

import java.util.Scanner;

//국어, 영어, 수학에 대한 점수를 키보드를 이용해 정수로 입력받고, 
//세과목에 대한 합계와 평균을 구하세요.
//세과목의 점수와 평균을 가지고 합격여부를 처리하는데
//세과목 점수가 각각 40점 이상이면서 평균이 60점 이상일때 “합격”, 아니라면 “불합격”을 출력
public class Exam07 {

	public static void main(String[] args) {

		//무한루프
		//예외 설정
		//1. 키보드 입력
	while (true) {
		
		Scanner scan = new Scanner(System.in);
		System.out.print("국어: ");
		String kor = scan.nextLine();
		System.out.print("영어: ");
		String eng = scan.nextLine();
		System.out.print("수학: ");
		String math = scan.nextLine();
		try {
			
			//2. 입력 값 정수로 변환
			int kor1 = Integer.parseInt(kor);
			int eng1 = Integer.parseInt(eng);
			int math1 = Integer.parseInt(math);
			
			//3. 점수 범위 확인
			if (!((kor1 >= 0 && kor1 <= 100)&& 
					(eng1 >= 0 && eng1 <= 100)&& 
					(math1 >= 0 && math1 <= 100))) {
				System.out.println("0~100 사이로 다시 입력해주세요.");
				continue;
			}
			
			//4. 각 총합과 평균점수 출력
			int sum = kor1+eng1+math1;
			double avg = (kor1+eng1+math1) / 3.0; 
			
			System.out.printf("총합: %d \n", sum);
			System.out.printf("평균: %.2f \n", avg);
			
			//5. 총합 40점이상, 평균 60점 이상 합격으로 출력
			String result = (sum >= 40 && avg >= 60.0) ? "합격" : "불합격";
			System.out.println(result);
			
		} catch (NumberFormatException e) {
			System.out.println("숫자를 입력하세요.");
		} catch (Exception e) {
			System.out.printf("예외 발생 %s \n", e.toString());
		}
		
		//6. 종료
		scan.close();
		System.out.println("The end");
	}
	}
}
