
package bai8;
public class Department {
    private String deptName;
    private Employee employee;

    public Department(String deptName, Employee employee) {
        this.deptName = deptName;
        this.employee = employee;
    }

    public void display() {
        System.out.println(deptName + " - " + employee.id + " - " + employee.name);
    }
}
