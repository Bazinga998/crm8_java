package chap10.p08;

public class Worker extends Human {
	private int workerId;

	public Worker() {
		this(0, null, 0);
	}

	// 1. 자식은 super로 반드시 부모생성자를 책임져야한다. (부모의 매개변수가 많은 것을 선택)
	public Worker(int workerId, String name, int age) {
		super(name, age);
		this.workerId = workerId;
	}

	public int getWorkerId() {
		return workerId;
	}

	public void setWorkerId(int workerId) {
		this.workerId = workerId;
	}

	@Override
	public String toString() {
		return "Worker [workerId=" + workerId + "]";
	}
}
