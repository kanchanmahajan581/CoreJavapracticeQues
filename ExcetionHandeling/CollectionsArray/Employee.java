import java.util.List;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
public class Employee{
    int id;
    String name;
    double salary;

    public Employee(int id , String name, double salary){
        this.id=id;
        this.name=name;
        this.salary=salary;
    }

    @Override
    public String toString(){
        return id+" "+name+" "+salary;
    }
}

public class EmployeeSort{
    public static void main(String[] args){
        List<Employee> ls = new ArrayList<>();
        ls.add(new Employee(101 , "Kanchan" , 60000));
        ls.add(new Employee(102 , "Mital", 12000));
        ls.add(new Employee(103, "jaya", 15000));

        Collections.sort(ls, new Comparator<Employee>());

        @Override
        public int compare(Employee e1 , Employee e2){
            return Double.compare(e1.salary , e2.salary);

        }
        System.out.print(ls);
    }
}