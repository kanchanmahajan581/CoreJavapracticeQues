public class PrintEvenOdd extends Thread{

    public void run(){
        for(int i=2; i<=10; i+=2){
            System.out.println("Even"+i);
        }
    }

}
public class main(){
    public static void main(String[]args){
        PrintEvenOdd e=new PrintEvenOdd();
        e.start();

    }
}