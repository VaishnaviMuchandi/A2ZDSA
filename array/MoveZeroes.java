class MoveZeroes{
	public static void main(String[] args) {
		int arr[]={1,0,2,3,0,0,4,5};
		int j=0;
		for (int i=0;i<arr.length ;i++ ){
			if (arr[i]!=0) {
				arr[j]=arr[i];
				j++;

								
			}

	}
	while(j<arr.length){
				arr[j]=0;
				j++;
			}
	for (int v=0;v<arr.length ;v++ ){
			System.out.println(arr[v]);
		}

}

}