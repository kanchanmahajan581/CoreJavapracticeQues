public class ThreadJoin extends Thread{

    public void run(){
        System.out.println("Task 1");
        System.out.println("Task 2");
    }
    
}
public class main{
    public static void main(String[] args){
        ThreadJoin t=new ThreadJoin();
        t.start();
        t.join();

        System.out.println("Task 2 Start");
    }
}