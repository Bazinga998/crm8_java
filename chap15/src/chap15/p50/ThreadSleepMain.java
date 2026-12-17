package chap15.p50;

public class ThreadSleepMain {

	public static void main(String[] args) throws InterruptedException {
		//1. 스레드 객체 생성
		MyThread thread = new MyThread();
		thread.setName("나의 스레드");
		
		//2. 스레드 실행
		thread.start();
		
		//3. 메인스레드를 0.1초동안 sleep()상태로 설정
		//메인스레드는 0.1초동안 time-waiting 빠지다가 Runnable 상태로 변경
		//myThread 3초동안 time-waiting 빠지는 중에 0.1 -> 2.9초 남은 상태
		Thread.sleep(100);
		System.out.printf("스레드이름: %s 스레드상태: %s \n",
			thread.getName(), thread.getState());
		
		//4. 메인스레드에서 2.9초 남은 time-waiting상태인 myThread를 인터럽트 발생
		thread.interrupt();
		Thread.sleep(100);
		System.out.printf("스레드이름: %s 스레드상태: %s \n",
			thread.getName(), thread.getState());
	}

}
