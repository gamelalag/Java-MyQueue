public class app {
    static void main() {
        MyQueue myQueue = new MyQueue(4);
        myQueue.enqueue(5);
        myQueue.enqueue(6);
        myQueue.enqueue(7);
        myQueue.enqueue(8);
        myQueue.display();
    }
}
