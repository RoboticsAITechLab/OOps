class Employee{
     String name;
     int Eid;
     float salary;

     static int count = 1;


    Employee() {

        Eid = 101;
        name = "Ashish";
        salary = 45000;

    }

    void displayemp(){
        System.out.println(Eid + "::" + name + "::" + salary);
    }

     
}

public class act1 {
    public static void main(String[] args) {

        Employee emp1 = new Employee();
        emp1.displayemp();

        Employee.count++;

        System.out.println("Total Employees: " + emp1.count);

    }

}
