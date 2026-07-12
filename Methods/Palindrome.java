package Methods;

public class Palindrome {
    public static void main(String[] args){
        System.out.println(palindrome(122));
    }
    static boolean palindrome(int n) {
        int real = n;
        int digit;
        int res = 0;
        while (n > 0) {
            digit = n % 10;
            res = res * 10 + digit;
            n = n / 10;
        }
        return real==res;
    }
}
