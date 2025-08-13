
package palindromkelimebulmauygulamasi;

public class QueueYapisi {
    
    Node front;
    Node rear;
    int cnt,size;
    
    
        public QueueYapisi(int size) {
        this.size = size;
        cnt=0;
        front=null;
        rear=null;
        
    }
          boolean isEmpty() {
     return cnt==0;    }

    private boolean isFull() {
     return cnt==size;    }
    
     void enQueue(char ch){
    if(! isFull()){
        Node eleman=new Node(ch);
        if(isEmpty()){
            front=eleman;
            rear=eleman;
        }
        else{
            rear.next=eleman;
            rear=eleman;
            
        }
        cnt++;
    }
    
}
     char dequeue(){
         if(!isEmpty()){
             char ch=front.harf;
             front=front.next;
             cnt--;
             return ch;
         }
         else{
             return '-';
         }
     }





}