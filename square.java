class Square{
	public static void main(String[] args) 
{
	int i,j;
	/*for (i=0;i<6 ;i++ ) {
		for (j=0;j<6 ;j++ ) {
			System.out.print("*");

			
		}
		System.out.println();
				
			}	
			*/
			/*

	for (i=0;i<6 ;i++ ) {
		for (j=0;j<i ;j++ ) {
			System.out.print("*");
			
		}
		System.out.println();
			
		}
		*/
		/*

	for (i=0;i<6 ;i++ ) {
		for (j=0;j<i ;j++ ) {
			System.out.print(j);
			
		}
		System.out.println();
			
		}
		*/
		
/*
	for (i=6;i>0 ;i-- ) {
		for (j=0;j<i ;j++ ) {
			System.out.print("*");
			
		}
		System.out.println();
			
		}
		*/
		/*

		for (i=6;i>0 ;i-- ) {
		for (j=0;j<i ;j++ ) {
			System.out.print(j);
			
		}
		System.out.println();
	}
*/
 
 /*
	for (i=0;i<6 ;i++ ) {
		for (j=0;j<6-i-1 ;j++ ) {
			System.out.print(" ");
			
		}
		for (j=0;j<i ;j++ ) {
			System.out.print("*"+" ");
		}
		for (j=0;j<6-i-1 ;j++ ) {
			System.out.print(" ");
		}
		System.out.println();
		
	}
	*/
	/*
	for (i=0;i<6 ;i++ ) {
		for (j=0;j<6-i-1 ;j++ ) {
			System.out.print(" ");
			
		}
		for (j=0;j<2*i+1 ;j++ ) {
			System.out.print("*"+" ");
		}
		for (j=0;j<6-i-1 ;j++ ) {
			System.out.print(" ");
		}
		System.out.println();
		
	}
	*/
	/*
	for (i=0;i<6 ;i++ ) {
		for (j=0;j<i ;j++ ) {
			System.out.print(" ");
			
		}
		for (j=0; j<2*6-(2*i+1) ;j++ ) {
			System.out.print("*");
		}
		for (j=0;j<i ;j++ ) {
			System.out.print(" ");
		}
		System.out.println();
		
	}
	*/
	/*
	for (i=0;i<6 ;i++ ) {
		for (j=0;j<i ;j++ ) {
			System.out.print("*");
			
		}
		System.out.println();
	}
	for (i=5;i>0 ;i-- ) {
		for (j=0;j<i ;j++ ) {
			System.out.print("*");
			
		}
		System.out.println();
	}
	*/
	/*
int start=1;
	for (i=0;i<6 ;i++ ) {
		
		if (i%2==0) {
			start=1;
			
		}
		else {
			start=0;
		}
		for (j=0;j<=i;j++ ) {
			System.out.print(start);
			start=1-start;
			
		}
		System.out.println();
	}
	*/

	for (i=0;i<6 ;i++ ) {
		for (j=0;j<i ;j++ ) {
			System.out.print(j);
			
		}
		for (j=0; j<2*6-(2*i+1) ;j++ ) {
			System.out.print("");
		}
		for (j=i;j<0 ;j++ ) {
			System.out.print(" ");
		}
		System.out.println();
		
	}

	}
}