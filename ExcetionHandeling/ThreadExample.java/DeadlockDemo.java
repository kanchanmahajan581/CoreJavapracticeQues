public class DeadlockDemo{

    private static Object lock2;
    public static void main(String[]args){
        Object lock1 = null;
        Thread t1=new Thread(()->{
            synchronized(lock1){
                System.out.println("Thraed 1 lock 1");
            }
            synchronized(lock2){
                System.out.println("Thread 1 lock 2");
            }
        });
        Thread t2=new Thread(()->{
            synchronized(lock2){
                System.out.println("Thread 2 lock 1");
            }
            synchronized(lock1){
                System.out.println("Thread 1 lock 2");
            }
        });

        t1.start();
        t2.start();
    }
}