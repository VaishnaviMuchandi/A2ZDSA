class BubbleSort{
	public static void main(String[] args) {
		int[] arr={5,7,3,9,1};
		int j,n=5;
		for (int i=0;i<n-1 ;i++ ) {
			int flag=0;
			for (j=0;j<n-1-i; j++) {

				if (arr[j]>arr[j+1] ){
					int temp=arr[j];
					arr[j]=arr[j+1];
					arr[j+1]=temp;
					flag=1;
				}
			}
			if (flag==0) {
				break;
				
			}
		}
		for (int i=0;i<5 ;i++ ) {
			System.out.println(arr[i]);
			}
	}

}