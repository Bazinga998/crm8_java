package chap15.p59;

public class ShareData {
	private boolean isEmpty = true;
	private int data;

	public ShareData(int data) {
		this.data = data;
	}

	public synchronized void inputData(int data) throws InterruptedException {
		//조건이 안맞으면 대기상태(빵접시에 빵이 있으면 멈춤)
		//빵접시에 빵이 있으면 대기하세요.
		if (!isEmpty) {
			//상대스레드가 나를 깨우지 않으면 무한대로 대기상태임
			wait();
		}
		//빵이 없기 때문에 빵을 만들어야함
		this.data = data;
		System.out.printf("입력데이터: %d \n", data);
		this.isEmpty = false;
		//다른스레드가 wait() 상태를 깨움
		notify();
	}

	public synchronized void outputData() throws InterruptedException {
		//빵접시에 빵이 없으면 대기하세요.
		if (isEmpty) {
			wait();
		}
		System.out.printf("출력데이터: %d \n", data);
		this.data = 0;
		this.isEmpty = true;
		notify();
	}
}
