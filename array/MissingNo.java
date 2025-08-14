class MissingNo{
	public static void main(String[] args) {
		int arr[]={1,2,3,5,4,7};
		int n=arr.length+1;
		int sum=(n*(n+1))/2;
		//System.out.println(sum);
		for (int i=0;i<arr.length ;i++ ) {
			sum-=arr[i];
			
		}
		System.out.println(sum);
	}
}