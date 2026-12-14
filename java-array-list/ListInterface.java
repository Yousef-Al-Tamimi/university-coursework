public interface ListInterface
{
    public boolean add( Object newEntry);

    public boolean add(int position, Object newEntry);

    public boolean isEmpty();

    public boolean isFull();

    public int getLength();

    public Object remove(int position);

    public boolean replace(int position ,Object newEntry);

    public Object getEntry(int position);

    public boolean contains(Object Entry);

    public void display();

    public void clear();

    
}