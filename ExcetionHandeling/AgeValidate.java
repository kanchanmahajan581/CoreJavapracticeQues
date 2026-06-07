public class AgeValidate{
    public static void checkAge(int age)throws Exception{
        if(age<18){
            throw new Exception("Not eligable");
        }
        System.out.println("Eligible to vote");

    }
    public static void main(String[] args)
    {
        try{
            checkAge(105);
        }catch(Exception e){
            System.out.println(e.getMessage());
        }
    }
}