public class Employeeid{

    public void validateEmployeeId(int id)throws Exception{
        if(id<=0){
            throw new Exception("Invaild Id");
        }
        System.out.println("you enter a Valid id");
    }

    public static void main(String[] args){
        Employeeid em=new Employeeid();

        try{
            em.validateEmployeeId(0);
        }catch(Exception e){
            System.out.println(e.getMessage());
        }

    }
}