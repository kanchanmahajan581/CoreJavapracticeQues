public class Employeemangment{

    private String empName;
    private int empId;
    private double salary;

    public String getEmpName(){
        return empName;
    }
    public void setEmpName(String empName){
        this.empName=empName;
    }
    public int getEmpId(){
        return empId;
    }
    public void setEmpId(int empId){
        this.empId=empId;
    }
    public double getSalary(){
        return salary;
    }
    public void setSalary(double salary){
        this.salary=salary;
        if(salary<=0){
            throw new IllegalArgumentException("This is the invaild value");
        }
        System.out.println("This is the vaild number");
    }

    public static void main(String[] args){

        Employeemangment emp=new Employeemangment();
        

        try{
            emp.setSalary(0);
        }catch(IllegalArgumentException e){
            System.out.println(e.getMessage());
        }finally{
            System.out.println("dhgfdjhjhgkhkj");
        }


    }
}