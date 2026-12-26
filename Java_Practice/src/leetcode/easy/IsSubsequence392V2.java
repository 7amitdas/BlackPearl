package leetcode.easy;

/**
 * Coding Interview Questions </br>
 * 392. Is Subsequence Solution 2 </br>
 * {@link} https://leetcode.com/problems/is-subsequence
 *
 * @author Amit Das
 */
public class IsSubsequence392V2 {

	public boolean isSubsequence(String s, String t) {
		int sp = 0;
		int tp = 0;

		while (sp < s.length() && tp < t.length()) {
			if (s.charAt(sp) == t.charAt(tp)) {
				sp++;
			}
			tp++;
		}
		return sp == s.length();
	}

	public static void main(String[] args) {
		IsSubsequence392V2 p = new IsSubsequence392V2();
		String s1 = "abc";
		String t1 = "ahbgdc";
		boolean isSubSeq1 = p.isSubsequence(s1, t1);
		System.out.println(isSubSeq1);

		String s2 = "axc";
		String t2 = "ahbgdc";
		boolean isSubSeq2 = p.isSubsequence(s2, t2);
		System.out.println(isSubSeq2);

		String s3 = "";
		String t3 = "ahbgdc";
		boolean isSubSeq3 = p.isSubsequence(s3, t3);
		System.out.println(isSubSeq3);
	}
}