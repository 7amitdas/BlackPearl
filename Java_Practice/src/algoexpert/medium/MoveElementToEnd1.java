package algoexpert.medium;

import java.util.ArrayList;
import java.util.List;

/**
 * Move Element To End Solution 1
 * {@link} https://www.algoexpert.io/questions/move-element-to-end
 * 
 * @author Amit Das
 */

public class MoveElementToEnd1 {

	public static List<Integer> moveElementToEnd(List<Integer> array, int toMove) {
		// Write your code here.
		int toMoveIdx = 0;
		int repIdx = 0;
		while (toMoveIdx < array.size() && repIdx < array.size()) {
			if (array.get(repIdx) != toMove) {
				Integer temp = array.get(toMoveIdx);
				array.set(toMoveIdx, array.get(repIdx));
				array.set(repIdx, temp);
				toMoveIdx++;
			}
			repIdx++;
		}
		return array;
	}

	public static void main(String[] args) {
		List<Integer> in1 = new ArrayList<>(List.of(2, 1, 2, 2, 2, 3, 4, 2));
		List<Integer> retList1 = moveElementToEnd(in1, 2); // 1, 3, 4, 2, 2, 2, 2, 2
		System.out.println(retList1);
	}
}
