class CircularSinglyDelete{
	public static class  Node{
		int data;
		
		Node next;
		Node(int data){
			this.data=data;

		}
	}
	public static class LinkedList{
		Node head=null,tail=null;
		public void end(int data){
			Node temp=new Node(data);
			if (head==null) {
				head=temp;
				tail=temp;
				
			}
			else{
				tail.next=temp;
				tail=temp;
				temp.next=head;

			}
		}
		public void Beg(){
			
			if (head==null) {
				System.out.println("empty");
				
			}
			else{
				head=head.next;
				tail.next=head;

			}
		}
		
		void display(){
			Node temp=head;
			while (temp.next!=head) {
				System.out.println(temp.data);
				temp=temp.next;
				
			}
		}
		
		}
	public static void main(String[] args) {
		LinkedList ll=new LinkedList();

		ll.end(1);
		ll.end(2);
		ll.end(3);
        ll.end(4);
        ll.end(5);
        ll.Beg();
        ll.display();
		
		
	}
}