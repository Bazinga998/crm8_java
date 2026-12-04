package chap04.p08;

public class SwitchCaseTest {

	public static void main(String[] args) {
		//switch case문을 if(){}else if(){}else{} 변환
 		String score = "1";
		switch (score) {
		case "1":
			System.out.printf("%s => a학점 \n", score);
			break;
		case "2":
			System.out.printf("%s => b학점 \n", score);
			break;
		case "3":
			System.out.printf("%s => c학점 \n", score);
			break;
		case "4":
			System.out.printf("%s => d학점 \n", score);
			break;

		default:
			System.out.printf("%s => f학점 \n", score);
			break;
		}

		System.out.printf("%s \n","*".repeat(50));
		
		if (score.equals("1") == true) {
			System.out.printf("%s => a학점 \n", score);
		} else if(score.equals("2") == true) {
			System.out.printf("%s => b학점 \n", score);
		} else if(score.equals("3") == true) {
			System.out.printf("%s => c학점 \n", score);
		} else if(score.equals("4") == true) {
			System.out.printf("%s => d학점 \n", score);
		} else {
			System.out.printf("%s => f학점 \n", score);
		}
		System.out.println("The end");
	}
}