class SDelete{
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
		

		public void deleteBeg(){
			if (head == null) {
            System.out.println("List is empty, nothing to delete.");
            return;
        }

        if (head == tail) { // Only one element in the list
            head = null;
            tail = null;
            return;
        }
			head=head.next;
			size--;

		}

		public void deleteAtPosition(int idx){
			Node temp=head;
			for (int i=1;i<idx-1 ;i++ ) {
				temp=temp.next;
			}
			temp.next=temp.next.next;
			size--;

		}

		public void deleteEnd(){
			Node temp=head;
			if (head == null) {
            System.out.println("List is empty, nothing to delete.");
            return;
        }

        if (head == tail) { // Only one element in the list
            head = null;
            tail = null;
            return;
        }
			while (temp.next!=tail) {
				temp=temp.next;
				
			}
			temp.next=null;
			tail=temp;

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
		ll.InsertAtEnd(4);
		ll.InsertAtEnd(5);
		ll.display();
		System.out.println();
		System.out.println();
		ll.deleteBeg();
		ll.deleteAtPosition(2);
		ll.deleteEnd();
		ll.display();

		

		
	}
}