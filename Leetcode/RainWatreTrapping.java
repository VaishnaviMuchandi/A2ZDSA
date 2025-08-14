class RainWatreTrapping{
	public static void main(String[] args) {
		int[] arr={2,4,3,2,4};
		int n=arr.length;
		int[] left= new int[n];
		int[] right= new int[n];
		left[0]=arr[0];
		right[n-1]=arr[n-1];
		if (n<=2) {
			System.out.println("nowater");
			return;
			
		}
		for (int i=1;i<n ;i++ ) {
			left[i]=Math.max(left[i-1],arr[i]);

		}
		for (int j=n-2;j>=0 ;j-- ) {
			right[j]=Math.max(right[j+1],arr[j]);
		
		}
		int res=0;
		for (int i=1;i<n-1 ;i++ ) {
			res+=Math.min(left[i],right[i])-arr[i];
			
		}

		System.out.println(res);


	}
}