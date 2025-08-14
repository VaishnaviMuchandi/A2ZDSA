
class ConsucutiveOnes{
	
	public static void main(String[] args) {
		int count=0,maxCount=0;
		int arr[]={1,0,1,1,1,1,0,0,1,1};
		for (int i=0;i<arr.length ;i++ ) {
			if (arr[i]!=0) {
				count++;
				maxCount=Math.max(maxCount,count);

				
			}
			else {
				count=0;
				
			}
			
		}
		System.out.println(maxCount);
	}
}