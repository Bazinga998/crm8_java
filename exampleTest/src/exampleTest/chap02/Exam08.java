package exampleTest.chap02;

import java.util.Scanner;
import java.util.regex.Pattern;

//주민번호를 입력받아
//남자인지 여자인지 구분하여 출력
public class Exam08 {

	public static void main(String[] args) {

		// 주민번호 패턴매칭
		String pattern = "^[0-9]{6}-[1-4]{1}[0-9]{6}"; // 숫자만

		// 1. 키보드 입력 (주민번호 패턴검색)
		Scanner scan = new Scanner(System.in);
		System.out.print("주민번호(-포함): ");
		String registNum = scan.nextLine();
		
		try {
		boolean flag = Pattern.matches(pattern, registNum);
		if (flag == false) {
			throw new RegistPatternException("주민번호 패턴 오류발생");
		}

			// 2. 성별 구분
			char gender = registNum.charAt(7);
			switch (gender) {
			case '1':
			case '3':
				System.out.println("남자");
				break;
			case '2':
			case '4':
				System.out.println("여자");
				break;
			default:
				System.out.println("잘못입력으로 성별구별안됨");
				break;
			}
			
		} catch (RegistPatternException e) {
			System.out.println("주민번호 패턴예외발생");
			System.out.println(e.getMessage());
		} catch (Exception e) {
			System.out.println("예외발생");
			e.printStackTrace();
		}

		// 3. 종료
		scan.close();
		System.out.println("The end");
	}
}
