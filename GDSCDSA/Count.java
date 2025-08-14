class Count{
	public static void main(String[] args) {
		String s1="vaishnavi";
		int Count=0;

		for (int i=0;i<s1.length() ;i++ ) {

			if(s1.charAt(i) == 'v') 
			{
				Count++;
				
			}

		}
		System.out.println(Count);
	}
}