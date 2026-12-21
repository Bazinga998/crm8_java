package chap17.p47;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.NavigableSet;
import java.util.Set;
import java.util.SortedSet;
import java.util.TreeSet;

public class TreeSetMain {

	public static void main(String[] args) {
		// 1. 삽입 TreeSet 생성 추가 삽입할때 Comparable<Student>
		TreeSet<Student> ts = new TreeSet<Student>();
		for (int i = 0; i < 50; i++) {
			int index = (int)(Math.random()*(99-1+1)+1);
			ts.add(new Student(index, "길동" + index));
		}
		System.out.printf("\n TreeSet toString : %s \n", ts.toString());
		
		//2. first() 정렬에서 가장 처음객체를 리턴
		System.out.printf("\n ts.first : %s \n", ts.first());
		
		//3. last() 정렬에서 가장 마지막객체를 리턴
		System.out.printf("\n ts.last : %s \n", ts.last());
		
		//4. lower(E) 정렬에서 E객체보다 가까운객체를 리턴
		System.out.printf("\n ts.lower : %s \n", ts.lower(new Student(50, "길동")));
		
		//5. higher(E) 정렬에서 E객체보다 가까운 큰객체를 리턴
		System.out.printf("\n ts.higher : %s \n", ts.higher(new Student(50, "길동")));
		
		//6. floor(E) 정렬에서 E객체 가장 가까운 것에서 같거나 작은객체를 리턴
		System.out.printf("\n ts.floor : %s \n", ts.floor(new Student(50, "길동")));

		//7. ceiling(E) 정렬에서 E객체 가장 가까운 것에서 같거나 큰객체를 리턴
		System.out.printf("\n ts.ceiling : %s \n", ts.ceiling(new Student(50, "길동")));

		//8. pollFirst(E) 정렬에서 가장 처음 객체를 빼서 리턴
		System.out.printf("TreeSet size = %d \n", ts.size());
		Student stu = ts.pollFirst();
		System.out.printf("ts.pollFirst(): \n %s \n", stu);
		System.out.printf("TreeSet size = %d \n", ts.size());
		
		System.out.println();

		//9. pollLast(E) 정렬에서 가장 처음 객체를 빼서 리턴
		System.out.printf("TreeSet size = %d \n", ts.size());
		Student stu2 = ts.pollLast();
		System.out.printf("ts.pollLast(): \n %s \n", stu2);
		System.out.printf("TreeSet size = %d \n", ts.size());
		
		//10. headSet(E:큰값) 정렬에서 E객체 중심으로 처음부터 ~E객체 이전까지 리턴
		//작은 값부터 큰 값까지 리턴한다고 할때 큰 값은 포함이 안됨(규칙)
		//ex) 작은 값 <= x < 큰 값
		SortedSet<Student> sortSet = ts.headSet(new Student(50, "길동"));
		System.out.printf("ts.headSet : \n %s \n", sortSet.toString());

		//11. headSet(E:큰값, true) 정렬에서 E객체 중심으로 처음부터 ~E객체 이하까지 리턴
		NavigableSet<Student> navigableSet = ts.headSet(new Student(50, "길동"), true);
		System.out.printf("ts.headSet : \n %s \n", navigableSet.toString());

		//12. tailSet(E:작은값) 정렬에서 E객체 중심으로 E객체부터 ~마지막까지 해당되는 객체 모두 리턴
		//작은 값 <= x < 큰 값
		SortedSet<Student> tailSet = ts.tailSet(new Student(50, "길동"));
		System.out.printf("ts.tailSet : \n %s \n", tailSet.toString());

		//13. tailSet(E:작은값, false) 정렬에서 E객체 중심으로 E객체 초과부터 ~마지막까지 해당되는 객체 모두 리턴
		//작은 값 < x < 큰 값
		SortedSet<Student> tailSet2 = ts.tailSet(new Student(50, "길동"), false);
		System.out.printf("ts.tailSet : \n %s \n", tailSet2.toString());

		//14. SortedSet<E> = subSet(E fromElement, E toElement)
		//from <= x < to
		SortedSet<Student> subSet = ts.subSet(new Student(10, "길동"), new Student(50, "길동"));
		System.out.printf("ts.subSet : \n %s \n", subSet.toString());
		
		//15. SortedSet<E> = subSet(E fromElement, boolean fromInclusive, E toElement, boolean toInclusive)
		//from < x <= to
		NavigableSet<Student> subSet2 = ts.subSet(new Student(10, "길동"), false, new Student(50, "길동"), true);
		System.out.printf("ts.subSet : \n %s \n", subSet2.toString());
		
		//16. NavigableSet<E> descendingSet = ts.descendingSet()
		//현재 정렬된 것을 반대로 정렬 (내림 -> 오름차순, 오름 -> 내림차순)
		NavigableSet<Student> descendingSet = ts.descendingSet();
		System.out.printf("ts.descendingSet : \n %s \n", ts.descendingSet());
	}
}
