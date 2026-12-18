package exampleTest.chap05;

//10개의 값을 저장 할 수 있는 정수형배열을 선언 및 할당하고
//1 ~ 100 사이의 랜덤 값을 배열에 초기화 한 후 출력
public class Exam05 {
	public static void main(String[] args) {
		
		//1. 배열선언(사이즈:10)
		int[] intArray = new int[10];
		
		//2. 랜덤으로 1~100 사이 값 10개 할당
		for (int i = 0; i < intArray.length; i++) {
			intArray[i] = (int)(Math.random()*(100 - 10 + 1) + 10);
		}
		
		//3. 반복문을 이용해서 배열내용을 출력
		for (int i = 0; i < intArray.length; i++) {
			System.out.printf("intArray[%d] = %d \n", i, intArray[i]);
		}
		
		System.out.println("The end");
	}
}

