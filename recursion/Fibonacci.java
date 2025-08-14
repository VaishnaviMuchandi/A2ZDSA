class Fibonacci{
    int fibo(int n){
       if(n<=1){
            return n;
        }
        return fibo(n-1)+fibo(n-2);

    }
    public static void main(String[] args) {
        int n=10;                                                                                                                                                                                                                                                                                                           
        Fibonacci fb=new Fibonacci();
        for(int i=0;i<n;i++){
      System.err.print(fb.fibo(i)+" ");  
        }    
    }

}