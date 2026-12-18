package exampleTest.chap05;

//로또번호 자동생성 프로그램을 작성하는데 중복값 없이 출력 (1~45까지, 6개)
public class Exam07 {
	public static void main(String[] args) {

		// 1. 6개 정수형 배열생성
		int[] lotto = new int[6];
		int number = 0;

		// 6. 해당되는 배열에 저장
		for (int i = 0; i < lotto.length; i++) {
			// 5. 무한반복문(중복되지 않는 숫자가 나올때까지)
			while (true) {

				// 2. 랜덤값 발생시켜서 저장
				number = (int) (Math.random() * (45 - 1 + 1) + 1);

				// 3. 중복 여부 확인
				boolean findFlag = false;
				for (int j = 0; j < lotto.length; j++) {
					if (number == lotto[j]) {
						findFlag = true;
						break;
					}
				}

				// 4. 중복발생되면 다시 랜덤값 출력
				if (findFlag == true) {
					break;
				}
			}
		// 6. 해당되는 배열에 저장
		lotto[i] = number;
		}
		
		//7. 로또번호 출력
		for (int i = 0; i < lotto.length; i++) {
			System.out.printf("%5d", lotto[i]);
		}
	}
}
