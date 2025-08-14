class SecondLargest{
	public static void main(String[] args) {
		int arr[]={1,2,2,2,2,2};
		int largest=arr[0];
		int second=arr[0];
		for (int i=0;i<arr.length ;i++ ) {
			
			if (arr[i]>largest) {
				second=largest;
				largest=arr[i];

				
			}


			
		}
		System.out.println(second);
	}
}