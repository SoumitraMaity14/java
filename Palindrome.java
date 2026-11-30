

public class Palindrome {
    public static boolean isPalindrome(String name) {
    int left = 0;
    int right = name.length() - 1;

    while (left < right) {
        if (name.charAt(left) != name.charAt(right)) {
            return false;
        }
        left++;
        right--;
    }

    // You must also return true if the loop finishes without mismatches
    return true;
}
    public static void main(String[] args) {
        System.out.println(isPalindrome("MadaM"));
        System.out.println(isPalindrome("121"));
       

        System.out.println(isPalindrome("fhkdjkwjd"));
    }
    
}
