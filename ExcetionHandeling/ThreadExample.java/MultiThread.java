public class MultiThread extends Thread{

        int sum=0;
        public void sum(){
            for(int i=1; i<=100; i++){
                sum +=1;
            }
        }
        System.out.println("Sum = " +sum);

}

public class main{
    public static void main(String[]args){
        MultiThread t=new MultiThread();
        t.start();

    }
}