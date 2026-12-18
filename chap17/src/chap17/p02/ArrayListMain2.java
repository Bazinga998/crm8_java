package chap17.p02;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class ArrayListMain2 {

	public static void main(String[] args) {
		// List (ArrayList, LinkedList, Vector)
		// String[] al = new String[10];
		ArrayList<String> al = new ArrayList<String>();
		
		//1. Arrays.asList(...) 추가, 삭제가 안된다.
		List<Integer> list = Arrays.asList(1,2,3,4);
		System.out.printf("list size: %d \n", list.size());
		System.out.printf("list toString: %s \n", list.toString());
		//list.add(5);
		//list.remove(0);
		list.set(0, 10);   //수정
		System.out.printf("list toString: %s \n", list.toString());
	}
}
