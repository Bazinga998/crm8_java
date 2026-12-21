package exampleTest.chap05;

import java.util.HashSet;
import java.util.Set;

//로또번호 자동생성 프로그램을 작성하는데 중복값 없이 출력 (1~45까지, 6개)
public class Exam07_2_Set {
	public static void main(String[] args) {
		//로또번호 당첨
		Set<Integer> lottoSet = new HashSet<Integer>();
		
		while (true) {
			//1. 랜덤추출
			int number = (int)(Math.random()*(45 - 1 + 1) + 1);
			
			//2. set데이터를 추가(중복체크는 필요없음)
			lottoSet.add(number);
			
			//3. 등록된 사이즈가 6이면 break;
			if (lottoSet.size() == 6) {
				break;
			}
		}
		//4. 로또번호 출력
		for (Integer integer : lottoSet) {
			System.out.printf("%-4d", integer);
		}
		//5. 프로그램 종료
		System.out.println("\n The end");
	}
}
