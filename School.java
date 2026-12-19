class Person{
void displayName(){
System.out.println("I am a person");
}
}
class Student extends Person{
void study(){
System.out.println("Student is studying");
}
}
class School{
public static void main(String[] args){
 Person p =new Student();
p.displayName();
Student s=(Student) p;
s.study();
}
}


