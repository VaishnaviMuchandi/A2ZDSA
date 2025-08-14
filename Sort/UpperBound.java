class UpperBound{
	
	 static void Search(int arr[],int high,int low){
		int ans=8;
		int search=5;
		while (low<=high){
			int mid=(low+high)/2;
			if(arr[mid]>search){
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
		int arr[]={1,2,3,5,4,7,8,9};
		int n=arr.length;
		int high=n-1,low=0;
		Search(arr,high,low);

	}
}
