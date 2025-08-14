

class PrintNumber{
    void no(int i){
        if(i>5){
           return;
        }
        System.err.println(i);
        no(i+1);

    }
public static void main(String[] args) {
    int n=5;
  PrintNumber obj1=new PrintNumber();
   obj1. no(1);
}


}
