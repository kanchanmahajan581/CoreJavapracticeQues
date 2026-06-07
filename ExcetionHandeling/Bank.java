public class Bank{
    static double balance=1000;   

    public static void withDraw(double amount){

        if(amount>balance){
            throw new Exception("Insufficent");
        }
        else{
            System.out.print("done");
        }  

    }
    public static void main(String[] args){
        try{
            withDraw(2000);
        }catch(Exception e){
            System.out.println(e.getMessage());
        }
    }
}