package chap04.p16;

public class EndlessLoop {

	public static void main(String[] args) {
		long count = 0;
		//무한루프
		for (; ;) {
			System.out.printf("%5d", count++);
		}
	}

}
