
class Main {
    public static void main(String[] args) {
       StaticQueue q=new StaticQueue(5);
       q.enqueue(10);
       q.enqueue(20);
       q.enqueue(30);
       q.enqueue(40);
       q.enqueue(50);
       q.display();
       System.out.println(q.dequeue());
       q.enqueue(60); //overflow occur so we use circular queue
       
    }
}
class StaticQueue{
    int capacity;
    int[] arr;
    int front,rear;
    StaticQueue(int size){
        capacity=size;
        front=-1;
        rear=-1;
        arr=new int[capacity];
    }
    public void enqueue(int data){
        if(isFull()){
            System.out.println("Queue is overFlow");
        }
        if(isEmpty()){
            rear=0;
            front=0;
        }else{
            rear++;
        }arr[rear]=data;
    }
        public int dequeue(){
            int pop=0;
            if(isEmpty()){
                System.out.println("Queue is underflow");
            }
            else{
                 pop=arr[front];
                front++;
                
            }
            return pop;
        }
    public boolean isFull(){
        return (rear==capacity-1);
    }
    public boolean isEmpty(){
        return (front==-1);
    }
    public void display(){
        if(isEmpty()){
        System.out.println("Queue is UnderFlow");
        }
       // int i=front;
        for(int i=front; i<=rear; i++){
            System.out.print(arr[i]+" ");
        }
        System.out.println();
    }
}
/*
10 20 30 40 50 
10
Queue is overFlow
ERROR!
Exception in thread "main" java.lang.ArrayIndexOutOfBoundsException: Index 5 out of bounds for length 5
	at StaticQueue.enqueue(Main.java:37)
	at Main.main(Main.java:14)

=== Code Exited With Errors ===
*/
