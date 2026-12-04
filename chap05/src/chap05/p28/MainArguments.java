package chap05.p28;

public class MainArguments {

	public static void main(String[] args) {
		String str = "전마리";
		
		if (args.length == 0) {
			System.out.println("출력할 내용이 없습니다.");
			return;
		} else {
			// 0 ~ 2까지
			for (int i = 0; i < args.length; i++) {
				System.out.printf("args[%d] = %s \n", i, args[i]);
			}
		}
	}
}
