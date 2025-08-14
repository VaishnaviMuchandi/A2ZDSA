class Length{
	public static void length(Node head){
		int count=0;
		while (head!=null) {
			count=count+1;
			head=head.next;
			
		}
		System.out.println(count);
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
		length(a);

		
	}
}