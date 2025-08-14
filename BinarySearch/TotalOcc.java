class TotalOcc{
	public static int first(int[] arr,int search){
		int n=arr.length-1,low=0,high=n;
		int ans=-1;
		while (low<=high) {
			int mid=(low+high)/2;
			if (arr[mid]>=search) {
				ans=mid;
				high=mid-1;
				
			}
			else{
				low=mid+1;
			}
			
		}

	return ans;
	}
	public static int last(int[] arr,int search){
		int n=arr.length-1,low=0,high=n;
		int ans=-1;
		while (low<=high) {
			int mid=(low+high)/2;
			if (arr[mid]<=search) {
				ans=mid;
				low=mid+1;
				
			}
			else{
				high=mid-1;
			}
			
		}
		return ans;

	}
	public static void main(String[] args) {
		int arr[]={1,2,3,4,4,4,4,4,7,8,9};
		int search=4;
		int a=first(arr,search);
		int b=last(arr,search);
		int total=(b-a)+1;
		System.out.println(total);
		

	}
}