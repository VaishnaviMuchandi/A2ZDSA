class CheckSorted{
	public static void main(String[] args) {
		int arr[]={1,2,3,4,5,1,2};
		boolean flag=true;
		for (int i=1;i<arr.length ;i++ ) {
			if(arr[i]<arr[i-1]){
				 flag=false;
				break;
			}
			
		}
		System.out.println(flag);
	}
}