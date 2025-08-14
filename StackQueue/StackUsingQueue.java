import java.util.LinkedList;
import java.util.Queue;

class StackUsingQueue {

    class Stack {
        Queue<Integer> q = new LinkedList<>();

        void push(int x) {
            q.add(x);
            int size = q.size();
            for (int i = 0; i < size - 1; i++) {
                q.add(q.remove());
            }
        }

        int pop() {
            if (q.isEmpty()) {
                System.out.println("Stack is empty");
                
            }
            return q.remove();
        }

        int top() {
            if (q.isEmpty()) {
                System.out.println("Stack is empty");
                
            }
            return q.peek();
        }

        int size() {
            return q.size();
        }
    }

    public static void main(String[] args) {
        StackUsingQueue stackExe = new StackUsingQueue();
        Stack s = stackExe.new Stack();
        s.push(1);
        s.push(2);
        s.push(3);
         s.push(4);

        System.out.println(s.top());  
        System.out.println(s.size()); 
        System.out.println(s.pop());  
        System.out.println(s.size()); 
    }
}
