package chap15.p30;

public class SynchronizedMain {

	public static void main(String[] args) throws InterruptedException {
		//1. 공유객체 생성
		ShareData shareDate = new ShareData();

		//2. 두개의 스레드 생성 (1번방식)
		PlusThread pt1 = new PlusThread(shareDate);
		pt1.setName("스레드1");
		PlusThread pt2 = new PlusThread(shareDate);
		pt2.setName("스레드2");
		
		//3. 두개의 스레드 실행
		pt1.start();
		
		//4. 시간차 간격을 설정해서 문제점 발생
		Thread.sleep(1000);
		
		//5. 두번째 스레드 실행
		pt2.start();
		
		System.out.println("메인스레드 종료");
		
	}
}
