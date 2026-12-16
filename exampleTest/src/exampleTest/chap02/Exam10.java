package exampleTest.chap02;

import java.util.Scanner;

//A, B, C 사원의 연봉을 입력받고 
//각 사원의 연봉과 인센티브를 포함한 연봉을 계산하여 출력
//인센티브 포함 급여가 3000만원 이상이면 “3000 이상“, 
//미만이면 “3000 미만”을 출력
//A사원 인센: 0.4 / B사원 인센: 없음/ C사원 인센: 0.15
public class Exam10 {
	public static final double[] INCENTIVE_ARRARY = new double[] {0.4, 0.0, 0.15};
	
	public static void main(String[] args) {
		
		//1. 키보드 입력
		Scanner scan = new Scanner(System.in);
		
		System.out.print("A사원: ");
		String a = scan.nextLine();
		System.out.print("B사원: ");
		String b = scan.nextLine();
		System.out.print("C사원: ");
		String c = scan.nextLine();
		try {
						
			//2. 입력받은 수 형변환
			double a1 = Double.parseDouble(a);
			double b1 = Double.parseDouble(b);
			double c1 = Double.parseDouble(c);
			
			//3. 인센 포함한 연봉 계산
			double a1Sum = a1 + a1 * INCENTIVE_ARRARY[0];
			double b1Sum = b1 + b1 * INCENTIVE_ARRARY[1];
			double c1Sum = c1 + c1 * INCENTIVE_ARRARY[2];
			
			//4. 출력
			System.out.printf("A사원의 연봉: %.2f / %.2f \n %s \n", a1, a1Sum, 
					(a1Sum > 30_000_000.0)?("3천만원이상"):("3천만원미만"));
			System.out.printf("B사원의 연봉: %.2f / %.2f \n %s \n", b1, b1Sum, 
					(b1Sum > 30_000_000.0)?("3천만원이상"):("3천만원미만"));
			System.out.printf("C사원의 연봉: %.2f / %.2f \n %s \n", c1, c1Sum, 
					(c1Sum > 30_000_000.0)?("3천만원이상"):("3천만원미만"));
			
		} catch (Exception e) {
			System.out.println("예외가 발생했습니다.");
			e.printStackTrace();
		} finally {
			if (scan != null) {
				scan.close();
			}
		}	
		//5. 종료
		System.out.println("The end");
	}
}
