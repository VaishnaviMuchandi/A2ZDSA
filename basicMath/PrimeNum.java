class PrimeNum{
    public static void main(String[] args) {
    
    
        int num=7;
        int counter=0;

        if(num==0 || num==1){
            System.err.println("Not prime");
        }
        for(int i=2;i<num;i++)
        {
            if(num%i==0){
                counter++;
                break;
                
            }
            
        }
        if (counter>0){
                System.err.println("not prime");
            }
            else{
                System.err.println("prime");
            }
    }

}