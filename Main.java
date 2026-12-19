class Employee{
void work(){
System.out.println("Employee is working");
}
}
class Manager extends Employee{
void manage(){
System.out.println("Manager is managing the team");
}
}
class Main{
public static void main(String[] args){
Employee e = new Manager();
Manager m =(Manager) e;
m.manage();
m.work();
}
}

