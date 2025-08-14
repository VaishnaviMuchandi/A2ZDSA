class SDisplay{
	 public static void display(Node head){

	 	while(head!=null){
		System.out.println(head.data);
		head=head.next;
	 }
	}
	public static void displayRecur(Node head){

	 	if (head==null) return;
		System.out.println(head.data);
		displayRecur(head=head.next);
	 
	}
	public static void displayRecurReverse(Node head){

	 	if (head==null) return;
		
		displayRecur(head=head.next);
		System.out.println(head.data);
	 
	}
	public static class Node{
		int data;
		Node next;
		Node(int data){
			this.data=data;
		}
	}
	public static void main(String[] args) {
		Node a=new Node(1);
		Node b=new Node(2);
		Node c=new Node(3);
		Node d=new Node(4);
		a.next=b;
		b.next=c;
		c.next=d;
		display(a);
			displayRecur(a);
			displayRecurReverse(a);
		//Node temp=a;
		

	
	}
}