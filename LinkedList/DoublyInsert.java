class DoublyInsert{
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
				head=temp;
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
			}

		}
		public void AtPosition(int data,int idx){
			Node temp=new Node(data);
			Node t=head;
			for (int i=1;i<idx-1 ;i++ ) {
				t=t.next;

				
			}

				temp.prv=t;
				t.next.prv=temp;
				temp.next=t.next;
				t.next=temp;

		}
		public void display(){
			Node temp=head;
			while(temp!=null){
				System.out.print(temp.data+" ");
				temp=temp.next;
			}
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
        ll.AtPosition(10,3);
		
		ll.display();

		
	}
}