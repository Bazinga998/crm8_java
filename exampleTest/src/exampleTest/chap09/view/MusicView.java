package exampleTest.chap09.view;

import java.util.Scanner;

import exampleTest.chap09.controller.MusicController;

public class MusicView {
	private MusicController mc;
	private Scanner scan;
	
	public MusicView() {
		mc = new MusicController();
		scan = new Scanner(System.in);
	}
	
	public void muiscMenu() {
		boolean exitFlag = false;
		while (!exitFlag) {
			System.out.printf("1.마지막위치에서 곡추가 \n"
					+ "2.첫위치에서 곡추가 \n"
					+ "3.전체 곡목록 출력 \n"
					+ "4.특정 곡 검색 \n"
					+ "5.특정 곡 수정 \n"
					+ "6.곡명 오름차순 정렬 \n"
					+ "7.가수명 내림차순 정렬 \n"
					+ "8.종료 \n >>");
			int no = Integer.parseInt(scan.nextLine());
			
			switch (no) {
			case 1:
				System.out.printf("1.마지막위치에서 곡추가 \n");
				break;
			case 2:
				System.out.printf("2.첫위치에서 곡추가 \n");
				break;
			case 3:
				System.out.printf("3.전체 곡목록 출력 \n");
				break;
			case 4:
				System.out.printf("4.특정 곡 검색 \n");
				break;
			case 5:
				System.out.printf("5.특정 곡 수정 \n");
				break;
			case 6:
				System.out.printf("6.곡명 오름차순 정렬 \n");
				break;
			case 7:
				System.out.printf("7.가수명 내림차순 정렬 \n");
				break;
			case 8:
				exitFlag = true;
				if (scan != null) {
					scan.close();
				}
				break;

			default:
				System.out.printf("올바른 번호를 입력하세요. \n");
				break;
			}
		}
	}
}
