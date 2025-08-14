class SelectionSort{
	 public static void main(String[] args) {
		int[] arr={5,7,3,9,1};
		int j,n=5;
		for (int i=0;i<n-1 ;i++ ) {
			int min=i;
			for ( j=i+1;j<n ;j++ ) {
				if(arr[j]<arr[min]){
				min=j;
				}
			}
			if(min!=i){
				int temp=arr[i];
				arr[i]=arr[min];
				arr[min]=temp;

			}
			
		}
		for (int i=0;i<5 ;i++ ) {
			System.out.println(arr[i]);
			
		}

	}

}