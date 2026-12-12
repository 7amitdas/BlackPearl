package leetcode.medium;

/**
 * LeetCode Problems
 * 
 * 2. Add Two Numbers Solution 1 </br>
 * {@link} https://leetcode.com/problems/add-two-numbers/
 * 
 * @author Amit Das
 */
public class AddTwoNumbers {
	public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
		ListNode sumNode = new ListNode(0);
		int carryDigit = 0;
		ListNode currentNode = sumNode;
		while (l1 != null || l2 != null || carryDigit > 0) {
			int sumNodeValue = carryDigit;
			int l1Value = (l1 != null) ? l1.val : 0;
			int l2Value = (l2 != null) ? l2.val : 0;

			int sum = l1Value + l2Value + carryDigit;
			sumNodeValue = sum % 10;
			carryDigit = sum / 10;
			l1 = (l1 != null) ? l1.next : null;
			l2 = (l2 != null) ? l2.next : null;

			currentNode.next = new ListNode(sumNodeValue);
			currentNode = currentNode.next;
		}
		return sumNode.next;
	}

	public static void main(String[] args) {
		AddTwoNumbers t = new AddTwoNumbers();

		ListNode l1 = new ListNode(2);
		l1.next = new ListNode(4, new ListNode(3)); // 243
		ListNode l2 = new ListNode(5);
		l2.next = new ListNode(6, new ListNode(4)); // 564
		ListNode result1 = t.addTwoNumbers(l1, l2);
		System.out.println(result1);// 342, 465 = 807

		ListNode l3 = new ListNode(0);
		ListNode l4 = new ListNode(0);
		ListNode result2 = t.addTwoNumbers(l3, l4);
		System.out.println(result2);// 0, 0 = 0

		// l1 = [9,9,9,9,9,9,9], l2 = [9,9,9,9]
		ListNode l5 = new ListNode(9);
		l5.next = new ListNode(9, new ListNode(9, new ListNode(9, new ListNode(9, new ListNode(9, new ListNode(9))))));

		ListNode l6 = new ListNode(9);
		l6.next = new ListNode(9, new ListNode(9, new ListNode(9)));
		ListNode result3 = t.addTwoNumbers(l5, l6);
		System.out.println(result3);// 9999999, 9999 = 89990001

		// l1 = [6,4,5,0,4,4,9,4,1], l2 = [3,8,8,0,3,0,1,4,8]
		ListNode l7 = new ListNode(6);
		l7.next = new ListNode(4, new ListNode(5,
				new ListNode(0, new ListNode(4, new ListNode(4, new ListNode(9, new ListNode(4, new ListNode(1))))))));

		ListNode l8 = new ListNode(3);
		l8.next = new ListNode(8, new ListNode(8,
				new ListNode(0, new ListNode(3, new ListNode(0, new ListNode(1, new ListNode(4, new ListNode(8))))))));
		ListNode result4 = t.addTwoNumbers(l7, l8);
		System.out.println(result4);// 645044941, 388030148 = 924174099

	}
}