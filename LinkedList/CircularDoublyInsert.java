class CircularDoublyInsert{
	public static class  Node{
		int data;
		Node prv;
		Node next;
		Node(int data){
			this.data=data;

		}
	}
	public static class LinkedList{
		Node head=null,tail=null;
		public void Beg(int data){
			Node temp=new Node(data);
			if (head==null) {
				head=temp;
				tail=temp;
				
			}
			else{
				temp.next=head;
				head.prv=temp;
				
				temp.prv=tail;
				head=temp;
				tail.next=head;
			}

		}
		public void end(int data){
			Node temp=new Node(data);
			if (head==null) {
				head=temp;
				tail=temp;
				
			}
			else{
				temp.prv=tail;
				tail.next=temp;
				tail=temp;
				temp.next=head;
			}

		}
		
		public void display(){
			Node temp=head;
			while(temp.next!=head){
				System.out.print(temp.data+" ");
				temp=temp.next;
			}
			System.out.print(temp.data+" ");

		}

	}
	public static void main(String[] args) {
		LinkedList ll=new LinkedList();
		ll.Beg(1);
		ll.Beg(1);
        ll.Beg(2);
        ll.Beg(3);
        ll.Beg(4);
        ll.end(4);
        ll.end(1);
		ll.end(1);
        ll.end(2);
        
		
		ll.display();

		
	}
}