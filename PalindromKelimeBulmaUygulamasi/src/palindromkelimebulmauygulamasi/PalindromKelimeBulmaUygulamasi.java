
package palindromkelimebulmauygulamasi;

import java.util.Scanner;


public class PalindromKelimeBulmaUygulamasi {


    public static void main(String[] args) {
          Scanner scan=new Scanner(System.in);
          QueueYapisi que =new QueueYapisi(100);
          StackYapisi st=new StackYapisi(100);
          String kelime;
          System.out.println("kelime girin : ");kelime=scan.nextLine();
          int n=kelime.length();
           char[] harfler=kelime.toCharArray();
           int i=0;
           while(i<n){
               st.push(harfler[i]);
               que.enQueue(harfler[i]);
               i++;
           }
        boolean sonuc=true;
        
        while(!que.isEmpty()){
          if(st.pop()!=que.dequeue()) {
              sonuc=false;break;
          }
        }
        if(sonuc){
            System.out.println(kelime+ " palindromikdir");
        }
        else{
            System.out.println(kelime+ " palindrom degildir");
        }
    }
    
}
