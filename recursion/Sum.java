

class Sum{
    int sum=0;
    void no(int i){
        if(i<1){
            System.err.println(sum);
           return ;
        }
         sum=sum+i;
       
        no(i-1);

    }
public static void main(String[] args) {
    int n=5;
  Sum obj1=new Sum();
   obj1. no(5);
}


}
