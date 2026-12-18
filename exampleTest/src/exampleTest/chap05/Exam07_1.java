package exampleTest.chap05;

//로또번호 자동생성 프로그램을 작성하는데 중복값 없이 출력 (1~45까지, 6개)
public class Exam07_1 {
	public static void main(String[] args) {
		// 1. 입력객체(scanner)

		// 2. 반복문 6번 반복해서 배열에 저장
		// 2-1. 무한루프 로또번호 타당하지 않을때는 타당할때까지 무한루프
		int[] lottoArray = new int[6];
		int number = 0;
		for (int i = 0; i < 6; i++) {
			// 랜덤으로 뽑아서 저장 (Math.random()*(가장큰수 - 가장작은수 + 1) + 가장작은수)
			while (true) {
				number = (int) (Math.random() * (45 - 1 + 1) + 1);
				// 배열속에서 중복된 값이 있는지 체크
				boolean findFlag = false; // 디폴트값 주기
				for (int j = 0; j < lottoArray.length; j++) {
					if (number == lottoArray[j]) {
						findFlag = true;
						break;
					}
				}
				if (findFlag == false) {
					break;
				}
			} // end of while
			lottoArray[i] = number;
		} // end of for

		// 3. 출력
		for (int i = 0; i < lottoArray.length; i++) {
			System.out.printf("%-4d", lottoArray[i]);
		}
		System.out.println("The end");
	}
}
