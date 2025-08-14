class CheckIthBitSetNot{
	public static void main(String[] args) {
		int num=13,i=3;
	if (((num>>i)&1)==0) {
		System.out.println("not set");
		
	}
	else{
		System.out.println("set");
	}

	}
}