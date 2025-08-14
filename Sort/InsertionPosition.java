class InsertionPosition{
	static void search(int arr[],int high,int low){
			int insert=2;
			int n=7,ans=7;
			while(low<=high){
				int mid=(low+high)/2;
				if(arr[mid]>=insert){
				ans=mid;
				high=mid-1;
			}
			else{
				low=mid+1;
			}

			}
			System.out.println(ans);

		}
	public static void main(String[] args) {
		int arr[]={1,3,5,4,7,8,9};
		int n=arr.length;
		int high=n-1,low=0;
		search(arr,high,low);

	}
}