
package bai8;
public class Main {
    public static void main(String[] args) {
        Employee e = new Employee(1, "Nam");
        Department d = new Department("IT", e);
        d.display();
    }
}
