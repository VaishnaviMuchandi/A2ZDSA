class CircularDoublyDelete{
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
		public void delend(){
			
			if (head==null) {
				System.out.println("empty");
				
			}
			else{
				tail=tail.prv;
			tail.next=head;
			head.prv=tail;
			}

		}
		public void delbeg(){
			
			if (head==null) {
				System.out.println("empty");
				
			}
			else{
				head=head.next;
			head.prv=tail;
			tail.next=head;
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
		
        ll.end(4);
        ll.end(1);
		ll.end(1);
        ll.end(2);
        ll.delbeg();
		ll.delend();
		ll.display();

		
	}
}