public class Course 
{
    private String code;
    private String title;

    public Course(String code, String title)
    {
        this.code = code;
        this.title = title;
    }

    public String getCode()
    {
        return code;
    }

    public String getTitle() 
    {
        return title;
    }

    @Override
    public String toString() 
    {
        return code + " - " + title;
    }

    @Override
    public boolean equals(Object obj)//compare two Course objects to see if they are equal
    {
        if (this == obj)
            return true;

        if (!(obj instanceof Course)) 
            return false;

        Course other = (Course) obj;
        return code.equals(other.code) && title.equals(other.title);
    }

    @Override
    public int hashCode()
    {
        return java.util.Objects.hash(code, title);
    }

}
