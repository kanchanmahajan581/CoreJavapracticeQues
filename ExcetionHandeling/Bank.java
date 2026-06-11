public class Bank{
    static double balance=1000;   

    public static void withDraw(double amount) throws Exception{

        if(amount>balance){
            throw new Exception("Insufficent");
        }
        else{
            balance= balance-amount;
            System.out.print("remaining balance"+balance);
        }  

    }
    public static void main(String[] args){
        try{
            withDraw(500);
        }catch(Exception e){
            System.out.println(e.getMessage());
        }
    }
}