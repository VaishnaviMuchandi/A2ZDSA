class SInsert{
	public static class Node{
		int data;
		Node next;
		Node(int data){
			this.data=data;
		}
	}
	public static class LinkedList{
	  Node head=null,tail=null;
	  int size=0;
	  public  void InsertAtEnd(int data){
	  	Node temp =new Node(data);
	  	if (head==null) {
	  		head=temp;
	  		
	  	}
	  	else{
	  		tail.next=temp;
	  	}
	  	tail=temp;
	  	size++;
	  }
		
		public void InsertAtBeg(int data){
			Node temp=new Node(data);
			if (head==null) {
				head=tail=temp;
				
			}
			else{
				temp.next=head;
				head=temp;
			}
			size++;

		}
		public void InsertAtPosition(int idx,int data){
			Node temp=new Node(data);
			Node temp1=head;
			for (int i=1;i<idx-1 ;i++ ) {
				temp1=temp1.next;
				
			}
			temp.next=temp1.next;
			temp1.next=temp;
			size++;
		}
		public void getElement(int idx){
			Node temp=head;
			for (int i=1;i<idx ;i++ ) {
				temp=temp.next;

			}
			System.out.println(temp.data);
			return;
		}
		void display(){
			Node temp=head;
			while(temp!=null){
				System.out.println(temp.data);
				temp=temp.next;

			}
		}
	}
	public static void main(String[] args) {
		LinkedList ll=new LinkedList();
		ll.InsertAtEnd(1);
		ll.InsertAtEnd(2);
		ll.InsertAtEnd(3);
		ll.InsertAtBeg(0);
		ll.InsertAtPosition(3,3);
		ll.display();
		System.out.println();
		ll.getElement(2);
		System.out.println(ll.size);

		
	}
}