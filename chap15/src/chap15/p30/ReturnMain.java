package chap15.p30;

import java.lang.module.ModuleDescriptor.Modifier;

public class ReturnMain {

	public static void main(String[] args) {
		// return 무엇?
		// 1. 함수를 시작하고 => 돌아가라. 끝났다. 돌려주는값(9가지타입+void)
		// 2. 함수 안 에서만 사용
		// 3. 함수실행하려면 누군가 그 함수를 불러줘야한다.
		// 4. main() jvm이 불러준다. -> 따라서 끝나서 돌아갈때는 jvm에게 돌아감
		System.out.println(1);
		System.out.println(1+"\n");
		int num = sum(10);
		//System.out.printf("sumValue = %d \n", sumValue);
	}
		public static int sum(int num) {
			int sumValue = 0;
			for (int i = 0; i < num+1; i++) {
			if(i == 5) {
				return -1;				
			}
				sumValue = sumValue + i;
			}
			return 0;
	}
}
