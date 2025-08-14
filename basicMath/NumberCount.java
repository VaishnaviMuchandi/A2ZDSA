class NumberCount{
	public static void main(String[] args) {
		int number=1234;
		int counter=0;
		while (number>0){
			counter++;
			number/=10;
		}
		System.out.println(counter);
	}
}