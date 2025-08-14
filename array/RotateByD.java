class RotateByD{
	static void reverse(int arr[],int start,int end){
		while(start<end){
		int temp=arr[start];
		arr[start]=arr[end];
		arr[end]=temp;
		start++;
		end--;
	}
}
	static void arry(int arr[],int d){
		int n=arr.length;
		d=d%n;
		if (d==0) return;
		reverse(arr,0,d);
		reverse(arr,d+1,n-1);
		reverse(arr,0,n-1);
	}
	public static void main(String[] args) {
		int arr[]={1,2,3,4,5};
		int d=2;
		arry(arr,d);
		for (int i=0;i<arr.length ;i++ ){
			System.out.println(arr[i]);
		}

	}
}