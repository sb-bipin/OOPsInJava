class TeachingPerson {

    TeachingPerson() {
        System.out.println("TeachingPerson default constructor");
    }

    TeachingPerson(String name) {
        System.out.println("TeachingPerson parameterized constructor: Name = " + name);
    }
}

class MasterStudent extends TeachingPerson {

    MasterStudent() {
        this(101);
        System.out.println("MasterStudent default constructor");
    }

    MasterStudent(int roll) {
        super("Bipin The Great");
        System.out.println("MasterStudent parameterized constructor: Roll = " + roll);

    }

    void showOutput() {
        System.out.println("Method called from instance");
    }

}

public class ConstructorChaining {
    public static void main(String[] args) {
        MasterStudent s = new MasterStudent();
        s.showOutput();
    }
}
