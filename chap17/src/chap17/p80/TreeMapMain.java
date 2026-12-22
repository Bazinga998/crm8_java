package chap17.p80;

import java.util.Map;
import java.util.NavigableMap;
import java.util.NavigableSet;
import java.util.SortedMap;
import java.util.SortedSet;
import java.util.TreeMap;

import chap17.p47.Student;

public class TreeMapMain {
	
	public static void main(String[] args) {
	//1. 삽입 TreeSet 생성 추가 삽입할때 Comparable<Student>
	TreeMap<Student, Integer> tm = new TreeMap<Student, Integer>();
	for(int i = 0;i<50;i++) {
		int index = (int) (Math.random() * (99 - 1 + 1) + 1);
		tm.put(new Student(index, "길동"+i),  (int)Math.random()*(100 - 20 + 1) + 20);
	}
	System.out.printf("\n TreeSet toString : %s \n",tm.toString());

	// 2. firstKey() 정렬에서 가장 처음객체를 리턴
	System.out.printf("\n tm.firstKey : %s \n",tm.firstKey());

	// 3. lastKey() 정렬에서 가장 마지막객체를 리턴
	System.out.printf("\n tm.lastKey : %s \n",tm.lastKey());

	// 4. lowerKey(E) 정렬에서 E객체보다 가까운객체를 리턴
	System.out.printf("\n tm.lowerKey : %s \n",tm.lowerKey(new Student(50,"길동")));

	// 5. higherKey(E) 정렬에서 E객체보다 가까운 큰객체를 리턴
	System.out.printf("\n tm.higherKey : %s \n",tm.higherKey(new Student(50,"길동")));

	// 6. floorKey(E) 정렬에서 E객체 가장 가까운 것에서 같거나 작은객체를 리턴
	System.out.printf("\n tm.floorKey : %s \n",tm.floorKey(new Student(50,"길동")));

	// 7. ceilingKey(E) 정렬에서 E객체 가장 가까운 것에서 같거나 큰객체를 리턴
	System.out.printf("\n tm.ceilingKey : %s \n",tm.ceilingKey(new Student(50,"길동")));

	// 8. pollFirstKey(E) 정렬에서 가장 처음 객체를 빼서 리턴
	System.out.printf("TreeMap size = %d \n",tm.size());
	Map.Entry<Student, Integer > entry = tm.pollFirstEntry();
	System.out.printf("ts.pollFirstKey(): %s \n", entry);
	System.out.printf("TreeMap size = %d \n",tm.size());

	System.out.println();

	// 9. pollLastKey(E) 정렬에서 가장 처음 객체를 빼서 리턴
	System.out.printf("TreeMap size = %d \n",tm.size());
	Map.Entry<Student, Integer > entry2 = tm.pollLastEntry();
	System.out.printf("ts.pollLastKey(): %s \n",entry2);
	System.out.printf("TreeSet size = %d \n",tm.size());
	
	System.out.println();

	// 10. headMap(E:큰값) 정렬에서 E객체 중심으로 처음부터 ~E객체 이전까지 리턴
	// 작은 값부터 큰 값까지 리턴한다고 할때 큰 값은 포함이 안됨(규칙)
	// ex) 작은 값 <= x < 큰 값
	SortedMap<Student, Integer > sortMap = tm.headMap(new Student(50, "길동"));
	System.out.printf("tm.headMap : %s \n", sortMap.toString());

	// 11. headMap(E:큰값, true) 정렬에서 E객체 중심으로 처음부터 ~E객체 이하까지 리턴
	SortedMap<Student, Integer > sortMap2 = tm.headMap(new Student(50, "길동"),true);
	System.out.printf("tm.headMap : %s \n", sortMap2.toString());
	
	// 12. tailMap(E:작은값) 정렬에서 E객체 중심으로 E객체부터 ~마지막까지 해당되는 객체 모두 리턴
	// 작은 값 <= x < 큰 값
	SortedMap<Student, Integer > tailMap = tm.tailMap(new Student(50, "길동"));
	System.out.printf("tm.tailMap : %s \n", tailMap.toString());

	// 13. tailMap(E:작은값, false) 정렬에서 E객체 중심으로 E객체 초과부터 ~마지막까지 해당되는 객체 모두 리턴
	// 작은 값 < x < 큰 값
	SortedMap<Student, Integer > tailMap2 = tm.tailMap(new Student(50, "길동"),false);
	System.out.printf("tm.tailMap : %s \n", tailMap2.toString());

	// 14. SortedMap<Student, Integer > = subMap(E fromElement, E toElement)
	// from <= x < to
	SortedMap<Student, Integer > subMap = tm.subMap(new Student(10, "길동"), new Student(50, "길동"));
	System.out.printf("tm.subMap : %s \n",subMap.toString());
	
	// 15. SortedMap<K,V> = subMap(E fromElement, boolean, E toElement, boolean)
	// from <= x <= to
	SortedMap<Student, Integer > subMap2 = tm.subMap(new Student(10, "길동"), true, new Student(50, "길동"),true);
	System.out.printf("tm.subMap :%s \n", subMap2.toString());

	// 16. NavigableSet<Student> descendingKeySet = tm.descendingKeySet()
	// 현재 정렬된 것을 반대로 정렬 (내림 -> 오름차순, 오름 -> 내림차순)
	NavigableSet<Student> descendingKeySet = tm.descendingKeySet();
	System.out.printf("tm.descendingKeySet : %s \n",tm.descendingKeySet());

	// 17. NavigableMap<Student, Integer> descendingMap = tm.descendingMap()
	// 현재 정렬된 것을 반대로 정렬 (내림 -> 오름차순, 오름 -> 내림차순)
	NavigableMap<Student, Integer> descendingMap = tm.descendingMap();
	System.out.printf("tm.descendingMap : %s \n",tm.descendingMap());
	}
}

