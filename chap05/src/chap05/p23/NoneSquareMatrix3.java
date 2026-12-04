package chap05.p23;

public class NoneSquareMatrix3 {

	public static void main(String[] args) {
		// 0행 2칸, 1행 4칸, 2행 3칸
		int[][] ia = new int[][] { { 1, 2 }, { 3, 4, 5, 6 }, { 7, 8, 9 } };

		// 0행 1행 3행
		for (int i = 0; i < ia.length; i++) {
			System.out.printf("*** %d단 *** \n", i);
			// (0행 0~1), (1행 0~3), (2행 0~2)
			for (int j = 0; j < ia[i].length; j++) {
				System.out.printf("ia[%d][%d] = %d \n", i, j, ia[i][j]);

			}
		}
	}
}