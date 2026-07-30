public class StudentsDetails {
    String name ;
    int age;
    int rollNo;

    public StudentsDetails(String name, int age, int rollNo) {
        this.name = name;
        this.age = age;
        this.rollNo = rollNo;
    }

    @Override
    public String toString() {
        return "Student Details{" +
                "name=" + name +
                ", age=" + age +
                ", rollNo=" + rollNo +
                '}';
    }

    public static void main(String[] args){
        StudentsDetails obj = new StudentsDetails("rahul ", 20, 001);
        System.out.println(obj);
    }
}
