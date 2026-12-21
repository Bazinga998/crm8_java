package exampleTest.chap05;

//로또번호 자동생성 프로그램을 작성하는데 중복값 없이 출력 (1~45까지, 6개)
public class Exam07_1_test {
	public static void main(String[] args) {

		// 1. 반복문 6번 반복해서 배열에 저장
		int[] lottoArray = new int[6];
		int number = 0;

		// 1-1. 무한루프 로또번호 타당하지 않을때는 타당할때까지 무한루프
		for (int i = 0; i < lottoArray.length; i++) {
			while (true) {
				// 랜덤으로 뽑아서 저장
				number = (int) (Math.random() * (45 - 1 + 1) + 1);
				// 중복값 체크
				boolean findFlag = false;
				for (int j = 0; j < lottoArray.length; j++) {
					if (number == lottoArray[j]) {
						findFlag = true;
						break;
					}
				}
				if (findFlag == true) {
					continue;
				} else {
					break;
				}
			}
			
			lottoArray[i] = number;
		}

		// 2. 출력
		for (int i = 0; i < lottoArray.length; i++) {
			System.out.printf("%-4d", lottoArray[i]);
		}
		System.out.println("The end");
	}
}
