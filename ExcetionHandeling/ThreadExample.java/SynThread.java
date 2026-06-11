public class SynThread extends Thread{

    Counter c;
    public SynThread(Counter c){
        this.c=c;
    }

    public void run(){
        c.display(Thread.currentThread().getName());

    }

}

public class Counter(){
    public synchronized void display(String name){
        for(int i=1; i<=5; i++){
            System.out.println(name+" "+i);
        }
    }
}
public class Main{

    public static void main(String[] args){
        SynThread t1=new SynThread(c);
        SynThread t2=new SynThread(c);

        t1.start();
        t2.start();
    }

}