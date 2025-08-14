class Search2D{
	static void search(int[][] arr){
		int n=9;
		int search=7;
		int low=0,high=n-1;
		while(low<=high){
			int mid=(low+high)/2;
			int row=mid/3;
			int column=mid%3;
			if(arr[row][column]==search){
				System.out.println(mid);
				return;
			}
			else if(arr[row][column]<search){
				low=mid+1;
			}s
			else{
				high=mid-1;
			}
		}

	}
	public static void main(String[] args) {
		int[][] arr={{1,2,3},{4,5,6},{7,8,9}};
		search(arr);
	}
}