package chap04.p10;

public class SwitchCaseTest2 {

	public static void main(String[] args) {
		//switch case : 기본타입(정수 4, 실수형 2, 문자 1, 부울형 1), 객체타입(문자열)
		//정수형, 문자형(변수,수식,상수), 문자열 가능
		//실수형, 부울형 불가능
		//break 필수
		//1 => a학점, 2 => b학점, 3 => c학점, 4 => d학점, 그이외 => f학점
		char score = '4';
		switch (score) {
		case '1':
			System.out.printf("%c => a학점 \n", score);
			break;
		case '2':
			System.out.printf("%c => b학점 \n", score);
			break;
		case '3':
			System.out.printf("%c => c학점 \n", score);
			break;
		case '4':
			System.out.printf("%c => d학점 \n", score);
			break;

		default:
			System.out.printf("%d => f학점 \n", score);
			break;
		}

		System.out.println("The end");
	}

}
