package leetcode.easy;

/**
 * Coding Interview Questions </br>
 * 392. Is Subsequence Solution 1 </br>
 * {@link} https://leetcode.com/problems/is-subsequence
 *
 * @author Amit Das
 */
public class IsSubsequence392 {

	public boolean isSubsequence(String s, String t) {
		int idxTraversed = 0;
		int charFound = 0;

		if (s == null || s.isEmpty()) {
			return true;
		}

		for (int i = 0; i < s.length(); i++) {
			int resultIdx = t.indexOf(s.charAt(i), idxTraversed);
			if (resultIdx != -1) {
				idxTraversed = resultIdx + 1;
				charFound++;
			}
			if (charFound == s.length()) {
				return true;
			}
		}
		return false;
	}

	public static void main(String[] args) {
		IsSubsequence392 p = new IsSubsequence392();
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