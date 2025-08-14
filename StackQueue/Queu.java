class Queu {
    int max = 10;
    int[] q = new int[max];
    int front = -1, rear = -1;

    void inq(int x) {
        if (front >= max - 1) {
            System.out.println("Queue is full");
        } else {
            front++;
            q[front] = x;
            if (rear == -1) {
                rear++;
            }
        }
    }

    void dq() {
        if (rear == -1 || rear > front) {
            System.out.println("Queue is empty");
            rear = -1;
            front = -1;
        } else {
            rear++;
        }
    }

    void display() {
        if (rear == -1 || rear > front) {
            System.out.println("Queue is empty");
        } else {
            for (int i = rear; i <= front; i++) {
                System.out.print(q[i] + " ");
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        Queu queue = new Queu();
        queue.inq(1);
        queue.inq(2);
        queue.inq(3);
        queue.display();
        queue.dq();
        queue.display();
    }
}
