class CountSetBit{
	public static void main(String[] args) {
		int num=13,count=0;
		while(num!=1){
			if (num%2==1) {
				count+=1;
				
			}
			num=num>>1;
		}
		if (num==1) {
			count+=1;
			
		}

		System.out.println(count);
	}
}