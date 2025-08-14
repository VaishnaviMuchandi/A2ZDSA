class LinearSearch{
	public static void main(String[] args) {
		int arr[]={1,0,2,3,0,0,4,5};
		int search=9;
		int flag=0;
		for (int i=0;i<arr.length ;i++ ) {
			if (arr[i]==search) {
				System.out.println(i);
				flag=1;
				break;
				
			}
			
		}
		if (flag==0) {
			System.out.println("Not Found");
			
		}
	}
}