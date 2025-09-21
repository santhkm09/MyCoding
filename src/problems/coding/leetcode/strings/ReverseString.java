package problems.coding.leetcode.strings;

public class ReverseString {
    public static String rev(String s){
        String rev ="";
        for(int i=s.length()-1; i>=0; i--){
            rev= rev + s.charAt(i);
        }
        return rev;
    }
    public static String reverse(String str) {
        return new StringBuilder(str).reverse().toString();
    }
    public static void main(String[] args) {
        String s= "santhosh";
        String r= rev(s);
        System.out.println(r);
        System.out.println(reverse(s));
    }
}
