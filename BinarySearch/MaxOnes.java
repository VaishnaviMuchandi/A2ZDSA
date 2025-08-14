class MaxOnes{
	static void max(int[][]arr){
		int countMax=0,index=-1;
		for (int i=0;i<arr.length ;i++ ) {
			for (int j=0;j<arr[i].length;j++ ) {
				int ones=0
				if (arr[i][j]==1) {
					 ones++;

				}
				
			}

			if (ones>countMax) {
				countMax=ones;
				index=i;
				
			}
		}
		System.out.println(index);

	}
	public static void main(String[] args) {
	int[][] arr={{0,0,0,1,1},{0,0,1,1,1},{0,1,1,1,1},{1,1,1,1,1}};
	max(arr);	
	}
}