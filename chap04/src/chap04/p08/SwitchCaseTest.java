package chap04.p08;

public class SwitchCaseTest {

	public static void main(String[] args) {
		//switch case문을 if(){}else if(){}else{} 변환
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
		
		if (score == "1") {
			
		} else if() {

		} else if() {

		} else if() {

		} else {
			
		}
	}
}