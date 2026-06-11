import java.util.TreeSet;
import java.util.Comparator;
public class ComparatorTree{
    int id;
    String empName;
    double salary;

    public ComparatorTree(int id , String empName, double salary){
        this.id=id;
        this.empName=empName;
        this.salary=salary;
    }

    public String toString(){
        return id+" "+empName+" "+salary;
    } 


    
}

public class EmployeeTest{
    public static void main(String[] args){
        TreeSet<ComparatorTree> emp=new TreeSet<>(Comparator.comparingDouble(e->e.salary));

        emp.add(new ComparatorTree(101,"Kanchan" , 60000));
        emp.add(new ComparatorTree(105,"Mital", 50000));

        for(ComparatorTree e:emp)
        {
            System.out.println(e);
        } 
    }
}