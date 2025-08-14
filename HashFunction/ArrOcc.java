
import java.util.Arrays;

class ArrOcc{
    
    public static void main(String[] args) {
     int   arr[]={1,1,1,9,4,5,6,9,6,6,4};
        int count=1;

        Arrays.sort(arr);

        for(int i=0;i<arr.length-1;i++){
            if(i!=arr.length-1){
            for(int j=i+1;j<arr.length-1;j++){
                if(arr[i]==arr[j]){
                    count++;
                }
                else{
                    break;
                }
               

            }
           System.err.println(arr[i]+" "+count);
           i=i+(count-1);
            }
        }

       
    }
}