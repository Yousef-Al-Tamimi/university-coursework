public class SCESFinalProject
{
    public static void main(String[] args)
    {
        AList students = new AList();

        // student 1
        Student s1 = new Student("20230001", "Ahmad Khaled");
        s1.addCourse(new Course("CS101", "Introduction to Programming"));
        s1.addCourse(new Course("CS102", "Data Structures"));
        students.add(s1);

        // student 2
        Student s2 = new Student("20230002", "Lina Hassan");
        s2.addCourse(new Course("CS201", "Algorithms"));
        s2.addCourse(new Course("CS202", "Operating Systems"));
        students.add(s2);

        // display students and their Courses
        for (int i = 0; i < students.getLength(); i++)
        {
            Student st = (Student) students.getEntry(i);//cast the object to a student type
            System.out.println(st);
            st.displayCourses();
            System.out.println();
        }

        // contains() check
        System.out.println("List contains student 1: " + students.contains(s1));
        System.out.println("List contains student 2: " + students.contains(s2));
    }
}
