public class Student 
{
    private String id;
    private String name;
    private AList Courses;

    public Student(String id, String name) 
    {
        this.id = id;
        this.name = name;
        this.Courses = new AList();
    }

    public void addCourse(Course course) 
    {
        Courses.add(course);
    }

    public void removeCourse(int position) 
    {
        Courses.remove(position);
    }

    //display
    public void displayCourses() 
    {
        System.out.println("Courses for " + name + " (" + id + "):");
        for (int i = 0; i < Courses.getLength(); i++) {
            Course c = (Course) Courses.getEntry(i);
            System.out.println(" - " + c);
        }
    }

    @Override
    public String toString()
    {
        return name + " (" + id + ")";
    }
}
