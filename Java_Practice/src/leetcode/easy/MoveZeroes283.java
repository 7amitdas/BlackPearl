package leetcode.easy;

import java.util.Arrays;

/**
 * Coding Interview Questions </br>
 * 283. Move Zeroes Solution 1 </br>
 * {@link} https://leetcode.com/problems/move-zeroes
 *
 * @author Amit Das
 */
public class MoveZeroes283 {

	public void moveZeroes(int[] nums) {
		int zeroNoIdx = -1;
		int nonZeroIdx = -1;
		int numIdx = 0;

		while (numIdx < nums.length) {
			if (nums[numIdx] == 0 && zeroNoIdx == -1) {
				zeroNoIdx = numIdx;
				nonZeroIdx = numIdx + 1;
				while (nonZeroIdx < nums.length) {
					if (nums[nonZeroIdx] != 0) {
						nums[numIdx] = nums[nonZeroIdx];
						nums[nonZeroIdx] = 0;
						zeroNoIdx = -1;
						break;
					}
					nonZeroIdx++;
				}
			}
			numIdx++;
		}
	}

	public static void main(String[] args) {
		MoveZeroes283 p = new MoveZeroes283();
		int[] nums1 = new int[] { 0, 1, 0, 3, 12 }; // 1,3,12,0,0
		p.moveZeroes(nums1);
		System.out.println(Arrays.toString(nums1));

		int[] nums2 = new int[] { 0, 0, 0, 1, 3 }; // 1,3,0,0,0
		p.moveZeroes(nums2);
		System.out.println(Arrays.toString(nums2));

		int[] nums3 = new int[] { 1, 2, 0, 3, 0 }; // 1,2,3,0,0
		p.moveZeroes(nums3);
		System.out.println(Arrays.toString(nums3));

		int[] nums4 = new int[] {};
		p.moveZeroes(nums4);
		System.out.println(Arrays.toString(nums4));

		int[] nums5 = new int[] { 0 };
		p.moveZeroes(nums5);
		System.out.println(Arrays.toString(nums5));

		int[] nums6 = new int[] { 1 };
		p.moveZeroes(nums6);
		System.out.println(Arrays.toString(nums6));
	}
}