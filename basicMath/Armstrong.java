class Armstrong{
    public static void main(String[] args) {
       int number=153;
       int num=number;
      int  n=number;
       int arm = 0;
       int counter=0;
		while (number>0){
			counter++;
			number/=10;
		}
        System.err.println(counter);
		
	while (num>0) {
         int rem= num%10;
            arm+=Math.pow(rem,counter);
            num/=10;
        
    }
if (n==arm){
    System.err.println("Number is palindrome");
}
else{
    System.err.println("Not palindrome");
}
    }
}