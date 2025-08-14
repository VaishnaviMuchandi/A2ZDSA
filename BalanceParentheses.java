import java.util.*;
class BalanceParentheses{
	
		public static void check( String exe){
			Stack <Character> st =new Stack();
			for (char ch :exe.toCharArray() ) {
				if (ch=='(' || ch=='{' || ch=='[') {
					st.push(ch);

					
				}
				else if (ch==')' || ch=='}' || ch==']') {
					if (st.isEmpty()) {
						System.out.println("Not balanced");
						return;
					}

					char last=st.pop();
					if (ch==')' && last!='('||
					 ch=='}'&& last!='{' || 
					 ch==']'&& last!='[' ) {
					 	System.out.println("not balanced");
						return;
					}
				}
				
			}
			if (st.isEmpty()) {
				System.out.println("balanced");
				
			}
			else{
				System.out.println("not balanced");
			}
		} 

		public static void main(String[] args) {
			String exe="{[()}";
			check(exe);
		}
	}
