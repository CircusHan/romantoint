package palindrome_l9;

public class Solution {
	public boolean isPalindrome(int x) {
		String s = String.valueOf(x);
		int length = s.length();
		for (int i = 0; i <length/2; i++) {
			if (s.charAt(i) != s.charAt(length-i-1)) {
				return false;
			}
		}
		return true;
	}
	
	public static void main(String[] args) {
		Solution s = new Solution();
		System.out.println(s.isPalindrome(13455431));
	}
}


