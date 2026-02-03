public class MyQueue {
    private int capacity;
    private int queueArr[];
    private int head = 0;
    private int tail = -1;
    private int currentsize = 0;
    public MyQueue(int currentsize) {
        this.capacity = currentsize;
        queueArr = new int[capacity];
    }
   public boolean isQueueFull(){
        boolean status = false;
        if(currentsize == capacity){
            status = true;
        }
        return status;
    }
    public boolean isQueueEmpty(){
        boolean status = false;
        if(currentsize == 0){
            status = true;
        }
        return status;
    }
    public void enqueue(int data){
        if(isQueueFull()){
            System.out.println("Queue is full");
        }else{
            tail =  (tail + 1) % capacity;
            queueArr[tail] = data;
            currentsize++;
            System.out.println("Enqueued: " + data);
        }
    }
    public void dequeue() {
        if (isQueueEmpty()) {
            System.out.println("Underflow ! Unable to remove element from Queue");
        } else {
            head++;
            if (head == capacity - 1) {
                System.out.println("Pop operation done ! removed: " + queueArr[head - 1]);
                head = 0;
            } else {
                System.out.println("Pop operation done ! removed: " + queueArr[head - 1]);
            }
            currentsize--;
        }
    }
    public void display(){
        if(isQueueEmpty()){
            System.out.println("Underflow ! Queue is empty");
        }else{
            int temp = head;
            for(int i = head; i != tail; i++){
                int item = queueArr[temp];
                System.out.println(item);
                temp = (temp + 1) % capacity;
            }
        }
    }


}
