class Employee {
    String name = "Haritha";
    int salary = 45000;
}

class Manager extends Employee {
    String name = "Priya";

    void display() {
        System.out.println("Child name: " + name);
        System.out.println("Parent name: " + super.name);
        System.out.println("Salary: " + super.salary);
    }
}

class Main {
    public static void main(String[] args) {
        Manager m = new Manager();
        m.display();
    }
}

