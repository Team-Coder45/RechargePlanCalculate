package inheritance.medium.program;

class College {
    private String name;
    private String location;

    public College(String name, String location) {
        super();
        this.name = name;
        this.location = location;
    }

    @Override
    public String toString() {
        return "College [name=" + name + ", location=" + location + "]";
    }
}

class Student1 {
    private int id;
    private String name;
    private String address;
    private College clg; // HAS-A relation

    public Student1(int id, String name, String address, College clg) {
        super();
        this.id = id;
        this.name = name;
        this.address = address;
        this.clg = clg;
    }

    @Override
    public String toString() {
        return "Student [id=" + id + ", name=" + name + ", address=" + address + ", clg=" + clg + "]";
    }
}

public class AggregrationDemo {
    public static void main(String[] args) {
        College c1 = new College("VIT", "Vellore");
        c1 = null;
        c1 = new College("NIT", "Hyderabad");

        Student1 s1 = new Student1(1, "Scott", "Ameerpet", c1);
        System.out.println(s1);

        Student1 s2 = new Student1(2, "Smith", "S R Nagar", c1);
        System.out.println(s2);
    }
}