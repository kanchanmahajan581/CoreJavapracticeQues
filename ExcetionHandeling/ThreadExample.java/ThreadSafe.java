public class ThreadSafe{

    private int count=0;
    public synchronized void increment(){
        count++;
    }
    public int getCount(){
        return count;
    }   


}
public class Main{

    public static void main(String[] args){
        ThreadSafe t=new ThreadSafe();
        Thread t1=new Thread(()->{
            for(int i=0; i<1000; i++){
                t.increment();
            }
        });

        Thread t2=new Thread(()->{
            for(int i=0; i<1000; i++){
                t.increament();
            }
        })
        t1.start();
        t2.start();

        t1.join();
        t2.join();

        System.out.println("Counter"+t.getCount());

    }

}