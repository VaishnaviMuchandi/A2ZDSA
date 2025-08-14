class Palindrome{
    boolean  rev(String str,int start,int end){
        if(start>=end){
            return true;
        }
      if(str.charAt(start)!=str.charAt(end)){
       return false;
      }
      
       
       return  rev(str,start+1,end-1);

    }
    public static void main(String[] args) {
      String  str="aba";
       Palindrome p=new Palindrome();
       
         if(p.rev(str,0,str.length()-1)){
            System.err.println("Palindrome");
         }
       
        System.err.println(str);
    }
}