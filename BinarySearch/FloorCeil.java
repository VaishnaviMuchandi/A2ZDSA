class FloorCeil{
	static void floor(int arr[],int num){
		int low=0,high=arr.length-1,ans=7;
		while(low<=high){
			int mid=(low+high)/2;
			if (arr[mid]<=num) {
				ans=arr[mid];
				low=mid+1;
				
			}
			else{
				high=mid-1;
			}

		}
System.out.println(ans);

	}
	static void ceil(int arr[],int num){
		int low=0,high=arr.length-1,ans=7;
		while(low<=high){
			int mid=(low+high)/2;
			if (arr[mid]>=num) {
				ans=arr[mid];
				high=mid-1;
				
			}
			else{
				low=mid+1;
			}

		}
System.out.println(ans);
	}
	public static void main(String[] args) {
		int arr[]={1,2,3,4,4,7,8,9};
		int num=6;
		floor(arr,num);
		ceil(arr,num);
	}
}






