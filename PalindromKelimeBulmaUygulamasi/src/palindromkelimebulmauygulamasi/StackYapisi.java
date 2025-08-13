
package palindromkelimebulmauygulamasi;

public class StackYapisi {
    
    int size ,cnt;
   Node top;    // en üst düğüm

    public StackYapisi(int size) {
        this.size = size;
        cnt=0;
        top=null;
    }
    
    void push (char ch){
         Node eleman =new Node(ch);
         if(isFull()){
            System.out.println("stack dolu");}
        else{
             if(isEmpty()){
                 top=eleman;
             }
             else{
                 eleman.next=top;
                 top=eleman;
             }
         }
    cnt++;
    }
    char pop(){
        if(!isEmpty()){
            char harf=top.harf;
            top=top.next;
            cnt--;
            return harf;
        }
        else{
            return '-';
        }
    }
    boolean isFull(){
       return cnt==size;
   } 
   boolean isEmpty(){
       return cnt==0;
   }
}
