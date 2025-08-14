class LastOcc{
	
	public static void main(String[] args) {
		int arr[]={1,2,3,4,4,4,4,4,7,8,9};
		int n=arr.length-1,low=0,high=n,search=4;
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

System.out.println(ans);

	}
}
