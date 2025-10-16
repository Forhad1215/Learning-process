package BasicStructureOfOOP;

public class StaticVsInstanceVariableMain {
    public static void main(String[] args) {
        StudentDetailsStaticVsInstance s1 = new StudentDetailsStaticVsInstance();
        StudentDetailsStaticVsInstance s2 = new StudentDetailsStaticVsInstance();
        StudentDetailsStaticVsInstance s3 = new StudentDetailsStaticVsInstance();

        StudentDetailsStaticVsInstance. university = "City university";

        s1.studentName = "Forhad";
        s1.studentDepertment = "CSE";

        s2.studentName = "Tihan";
        s2.studentDepertment = "Fashion";
        
        s3.studentName = "Claudia";
        s3.studentDepertment = "Medical";

        s1.printDetails();
        s2.printDetails();
        s3.printDetails();

    }
}
