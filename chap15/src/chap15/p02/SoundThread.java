package chap15.p02;

import java.awt.Toolkit;
import java.util.Iterator;

//1. Thread를 상속받는다.
public class SoundThread extends Thread {

	// 2. 오버라이딩을 진행한다. (main 함수 == run 함수)
	@Override
	public void run() {
		for (int i1 = 0; i1 < 5; i1++) {
			System.out.printf("땡 \n");
			try {
				Thread.sleep(1000);
			} catch (InterruptedException e) {
				System.out.println("인터럽트 예외처리");
			}
		}
	}
}
