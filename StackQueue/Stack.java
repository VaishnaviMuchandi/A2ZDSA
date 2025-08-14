class Stack{
		
		int max=10,top =-1;
		int stk[max];
		static void push(int x){
			if (top>=max) {
				System.out.println("StackOverflowError");
			}
			else{
				top=top+1;
				stk[top]=x;
			}

		}
		static void pop(){
			if (top==-1) {

				System.out.println("StackEmpty");
			}
			else{
				top--;
			}

		}
		static void top(){
			if (top==-1) {

				System.out.println("StackEmpty");
			}
			else{
				System.out.println(stk[top]);
			}
		}
		static void size(){
			System.out.println(top++);
		}
		static void printt(){
			for (i=0;i<max ;i++ ) {
				System.out.println(stk[i]);
			}
		}
	public static void main(String[] args) {
		push(1);
		push(2);
		printt();
	

	}
}