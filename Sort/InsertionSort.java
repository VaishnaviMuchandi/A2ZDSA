class InsertionSort{
	public static void main(String[] args) {
		int[] arr={5,7,3,9,1};
		int j,n=5;
		for (int i=1;i<n ;i++ ) {
			int temp=arr[i];
			 j= i-1;
			while(j>=0 && arr[j]>temp){
				arr[j+1]=arr[j];
				j--;
			}
			
			arr[j+1]=temp;
		}
		for (int i=0;i<5 ;i++ ) {
			System.out.println(arr[i]);
			}
		
	}
	
}