import java.util.*;
class NextGreaterElement{
	public static int[] nge(int[] nums){
		int n=nums.length;
		int ngele[] = new int[n];
		Stack<Integer>st=new Stack<>();
		for (int i=n-1;i>=0 ;i-- ) {
			while(!st.isEmpty() && st.peek()<=nums[i]){
				st.pop();

			}
			if (!st.isEmpty()) {
				ngele[i]=st.peek();
				
			}
			else{
				ngele[i]=-1;
			}
			st.push(nums[i]);
			
		}
		return ngele;
	}
	public static void main(String[] args) {
		int arr1[]={5,7,1,2,6,0};
		int arr2[]=nge(arr1);
		for (int j=0;j<arr2.length ;j++ ) {
			System.out.println(arr2[j]);
			
		}
	}
}