import java.io.*;

class Student implements Serializable {
    private static final long serialVersionUID = 1L;  // version control
    private int id;
    private String name;
    private double marks;

    public Student(int id, String name, double marks) {
        this.id = id;
        this.name = name;
        this.marks = marks;
    }

    @Override
    public String toString() {
        return "Student [ID=" + id + ", Name=" + name + ", Marks=" + marks + "]";
    }
}

public class StudentSerialization {
    public static void main(String[] args) {
        String filename = "student.dat";

        // --- Serialization ---
        Student s1 = new Student(101, "Mani", 88.5);
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(filename))) {
            oos.writeObject(s1);
            System.out.println("✅ Student object serialized successfully!");
        } catch (IOException e) {
            e.printStackTrace();
        }

        // --- Deserialization ---
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(filename))) {
            Student s2 = (Student) ois.readObject();
            System.out.println("✅ Student object deserialized successfully!");
            System.out.println("Deserialized Object: " + s2);
        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
        }
    }
}