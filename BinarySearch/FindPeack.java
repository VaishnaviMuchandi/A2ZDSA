class FindPeack{
	static void find(int[]arr,int n){
 		if (n==1) {
 			System.out.println("1");
 			return;
 			
 		}
 		if (arr[0]>arr[1]) {
 			System.out.println("1");
 			return;
 			
 		}
 		if (arr[n-1]<arr[n-2]) {
 			System.out.println(n-1);
 			return;
 			
 		}

 		int low=1,high=n-2;
 		while (low<=high){
 			int mid=(low+high)/2;
 			if (arr[mid+1]<arr[mid]&&arr[mid-1]<arr[mid] ){
 				System.out.println(mid);
 				return;

 			}
 			else if(arr[mid]>arr[mid-1]){
 				low=mid+1;
 			}
 			else{
 				high=mid-1;
 			}
 		}

		}
	public static void main(String[] args) {
		int arr[]={1,2,3,5,4,7,8,9};
		int n=arr.length;
		
		find(arr,n);

	}
}