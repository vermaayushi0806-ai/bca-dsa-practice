class palindrome{
  public static boolean isPalindrome(int n){
      if(n<0)return false;
      int original = n;
      int rev = 0;
      while(n>0){
       int digit = n % 10;
       rev = rev * 10 +digit;
       n = n / 10;
     }
    return original == rev;
  }
  public static void main(String[]args){
    System.out.println(isPalindrome(1221));
    System.out.println(isPalindrome(123));
  }
}
  
