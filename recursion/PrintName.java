

class PrintName{
    void name(int i){
        if(i>5){
           return;
        }
        System.err.println("Vaishu");
        name(i+1);

    }
public static void main(String[] args) {
    int n=5;
  PrintName  obj1=new PrintName();
   obj1. name(1);
}


}
