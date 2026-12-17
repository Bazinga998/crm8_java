package chap15.p13;

import java.awt.Toolkit;

//1. Runnable 인터페이스를 구현
public class BeepThread implements Runnable {

	// 2. 오버라이딩을 진행한다. (main함수 == run함수)
	@Override
	public void run() {
		for (int i = 0; i < 5; i++) {
			Toolkit.getDefaultToolkit().beep();
			try {
				Thread.sleep(1000);
			} catch (InterruptedException e) {
				System.out.println("인터럽트 예외처리");
			}
		}
	}
}