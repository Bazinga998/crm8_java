package chap15.p02;

import java.awt.Toolkit;
import java.util.Iterator;

public class MultiThreadMain {

	public static void main(String[] args) throws InterruptedException {
		//두가지 일을 진행한다. (숫자를 0~4까지 출력, 1초간격으로 출력)
		//비프음소리를 1초간격으로 5번 출력
		
		//3. 스레드 객체를 만든다
		BeepThread bt = new BeepThread();
		SoundThread st = new SoundThread();
		
		//4. 동시에 실행
		bt.start();
		st.start();
		
		System.out.println("The end");
	}
}
