

class Factorial{
    int fact=1;
    void no(int i){
        if(i<1){
            System.err.println(fact);
           return ;
        }
         fact=fact*i;
       
        no(i-1);

    }
public static void main(String[] args) {
    int n=5;
  Factorial obj1=new Factorial();
   obj1. no(5);
}


}
