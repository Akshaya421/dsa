
class Main {
    public static void main(String[] args) {
       CircularQueue q=new CircularQueue(5);
       q.enqueue(10);
       q.enqueue(20);
       q.enqueue(30);
       q.enqueue(40);
       q.enqueue(50);
       q.display();
       System.out.println("dequeue:"+q.dequeue());
       q.display();
       q.enqueue(60); //overflow occur so we use circular queue
       q.display();
       
    }
}
class CircularQueue{
    int capacity;
    int[] arr;
    int front,rear;
    CircularQueue(int size){
        capacity=size;
        front=-1;
        rear=-1;
        arr=new int[capacity];
    }
    public void enqueue(int data){
        if(isFull()){
            System.out.println("Queue is overFlow");
            return ;
        }
        if(isEmpty()){
            rear=0;
            front=0;
        }else{
            //rear++ //static
            rear=(rear+1)%capacity;
        }arr[rear]=data;
    }
        public int dequeue(){
            int pop=0;
            if(isEmpty()){
                System.out.println("Queue is underflow");
                return -1;
            }
            
                 pop=arr[front];
                 if(rear==front){
                     rear=-1;
                     front=-1;
                 }else{
                //front++; //static
                front=(front+1)%capacity;
                 }
            return pop;
        }
    public boolean isFull(){
       // return (rear==capacity-1); //static
       return ((rear+1)%capacity == front);
    }
    public boolean isEmpty(){
        return (front==-1);
    }
    public void display(){
        if(isEmpty()){
        System.out.println("Queue is UnderFlow");
        }
       /*
        for(int i=front; i<=rear; i++){
            System.out.print(arr[i]+" ");
        }
        System.out.println();
        */
        int i=front;
        while(true){
            System.out.print(arr[i]+" ");
            if(i==rear){
                break;
            } 
            i=(i+1)%capacity;
        }
        System.out.println();
    }
}
/*
10 20 30 40 50 
dequeue:10
20 30 40 50 
20 30 40 50 60 
*/
