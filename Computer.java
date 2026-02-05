
package bai9;
public class Computer {
    private String model;
    private CPU cpu;

    public Computer(String model, CPU cpu) {
        this.model = model;
        this.cpu = cpu;
    }

    public void displayInfo() {
        System.out.println(model + " - " + cpu.brand + " - " + cpu.speed + "GHz");
    }
}
