package chap17.p136;

import java.util.LinkedList;
import java.util.Queue;

public class QueueMain {

	public static void main(String[] args) {
		// 1. Queue 생성
		Queue<Student> q = new LinkedList<Student>();

		// 2. 입력 add(Student), offer(Student) : 예외처리없음
		q.add(new Student(1, "홍길동"));
		q.add(new Student(2, "구길동"));
		q.add(new Student(3, "저길동"));
		System.out.printf("Queue<Student>: %s \n", q.toString());
		
		// 3. 선택해서 보는것: peek(), element() : 예외처리없음
		System.out.printf("q.peek(): %s \n", q.peek());
		System.out.printf("q.element(): %s \n", q.element());

		// 4. 제거 remove() : 예외처리없음, poll()
//		System.out.printf("q.remove(): %s \n", q.remove());
//		System.out.printf("q.remove(): %s \n", q.remove());
//		System.out.printf("q.remove(): %s \n", q.remove());
//		System.out.printf("q.remove(): %s \n", q.remove());

		System.out.printf("q.poll(): %s \n", q.poll());
		System.out.printf("q.poll(): %s \n", q.poll());
		System.out.printf("q.poll(): %s \n", q.poll());
		System.out.printf("q.poll(): %s \n", q.poll());
	}
}
