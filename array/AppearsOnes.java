class AppearsOnes{
	public static void main(String[] args) {
		int[] arr={1,1,2,5,5};
		int ans=0;
		for (int i=0;i<arr.length ;i++ ) {
			ans=ans^arr[i];
			
		}
		System.out.println(ans);
	}
}