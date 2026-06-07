public class Divides{
    int a=2;
    int b=0;

    public void divide(){
        try{
            int div=a/b;
        }catch(ArithmeticException e){
            System.out.println("This is the Arthmtaic"+e);
        }finally{
            System.out.println("Finallly block execute");
        }
        System.out.println("Program continues...");

    }

    public static void main(String[] args) {
        Divides d= new Divides();
        d.divide();

        System.out.print("gchjdgfjhgkgj");

    }}


