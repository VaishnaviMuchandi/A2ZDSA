class DoublyDelete{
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
			}

		}
		public void BegDel(){
			head=head.next;
			head.prv=null;
		}
		public void EndDel(){
			tail=tail.prv;
			tail.next=null;
		}
		public void AtPosition(int idx){
			Node t=head;
			for (int i=1;i<idx-1 ;i++ ) {
				t=t.next;

				
			}
			t.next.next.prv=t;
			t.next=t.next.next;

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
		ll.end(1);
		ll.end(2);
		ll.end(3);
        ll.end(4);
        ll.end(5);
       ll. AtPosition(3);
        ll.BegDel();
        ll.EndDel();
		
		ll.display();

		
	}
}