class Reverse{
    void rev(int arr[],int x,int z){
        if(x>=z){
            return;
        }
       int temp=arr[x];
       arr[x]=arr[z];
       arr[z]=temp;
       rev(arr,x+1,z-1);
    }
    public static void main(String[] args) {
        int arr[]={1,2,3,4,5};
        Reverse obj=new Reverse();
       obj.rev(arr,0,arr.length-1);
       for(int i=0;i<arr.length;i++){
        System.err.println(arr[i]);
       }
        
    }
}