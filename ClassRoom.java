
package bai10;
public class ClassRoom {
    private String className;
    private Teacher teacher;

    public ClassRoom() {}

    public ClassRoom(String className, Teacher teacher) {
        this.className = className;
        this.teacher = teacher;
    }

    public void display() {
        System.out.println(className + " - " + teacher.getName() + " - " + teacher.getSpecialization());
    }
}
