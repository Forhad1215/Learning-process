package BasicStructureOfOOP;

public class StudentDetailsStaticVsInstance {
    String studentName;
    String studentDepertment;
    static String university;

    void printDetails(){
        System.out.println(studentName+" study at "+studentDepertment+" department at "+ university);
    }
}
