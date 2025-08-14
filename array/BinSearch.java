class BinSearch{
	public static void main(String[] args) {
		int arr[]={1,2,3,4,7,8,11,12,19};
		int search=3;
		int high=arr.length-1;
		int low=0;
		while (low<=high) {
			int mid=(low+high)/2;
			if (arr[mid]==search) {
				System.out.println(mid+1);
				break;
				
			}
			else if (search<arr[mid]) {
				high=mid-1;
				
			}
			else{
				low=mid+1;
			}
		}
		

	}
}