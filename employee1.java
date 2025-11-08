class employee {
    int empno; 
    String name;
    float sal;
    employee() {
        System.out.println("*****");
        empno = 101;
        name = "Aashish";
        sal = 5000f;
    }
    void displayDetails() {
        System.out.println(empno + " | " + name + "|" + sal);
    }
}
public class employee1 {
    public static void main(String[] args) {
        employee w1 = new employee();
        employee w2 = new employee();
        employee w3 = new employee();
        w1.displayDetails();
        w2.displayDetails();
        w3.displayDetails();
    }
}
