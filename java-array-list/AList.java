public class AList implements ListInterface {

    Object entry[]; 
    private int length;
    int max_size=50; 

    public AList()    
    {
        length=0;
        entry=new Object[max_size];
    }

    public AList(int maxSize)
    {
        length=0;
        entry=new Object[maxSize];
    }

    @Override
    public boolean isFull()
    {
        boolean full=false;
        if(length==entry.length)
        {
            full=true;
        }
            return full;
    }

    @Override
    public boolean add(Object newEntry)
    {   
        boolean isSuccessful=true;
        if(!isFull())
        {
            entry[length]=newEntry;
            length++;
        }
        else{
            isSuccessful=false;
        }
        return isSuccessful;
    }

    @Override
    public boolean add(int position ,Object newEntry)
    {
        boolean isSuccessful=true;
        if(!isFull() && position>=0 && position<=length)
        {
            makeRoom(position);
            entry[position]=newEntry;
            length++;
        }
        else
            isSuccessful=false;
        return isSuccessful;
    }

    private void makeRoom(int position)  
    {
        for(int i =length; i>position ;i--)
        {
            entry[i]=entry[i-1];
        }
    }

    @Override
    public boolean isEmpty()
    {
        return length==0;
    }

    @Override
    public Object remove(int position)
    {
        Object removedObject=null;
        if(!isEmpty() && position>=0 && position<length)
        {
            removedObject=entry[position];
            if(position<length-1)
                removeGap(position);

            length--;
        }
         return removedObject;
    }

    private void removeGap(int position)
    {
        for(int i=position;i<length-1;i++)
        {
            entry[i]=entry[i+1];
        }
    }

    @Override
    public boolean replace(int position, Object newEntry)
    {
        boolean isSuccessful=true;
        if(!isEmpty() && position<length && position>=0)
        {
            entry[position]=newEntry;
        }
        else
            isSuccessful=false;
        return isSuccessful;
    }

    @Override
    public Object getEntry(int position)
    {
        Object result = null;
        if(!isEmpty() && position<length && position>=0)
        {
            result = entry[position];
        }
        return result;
    }

    @Override
    public boolean contains(Object Entry)
    {
        for(int i=0; i<length ;i++)
        {
            if(Entry==null ? entry[i]==null : Entry.equals(entry[i]))
                return true;
        }
        return false;
    }

    @Override
    public void display(){
        for(int i=0;i<length;i++)
        {
            System.out.println(entry[i]);
        }
        
    }

    @Override
    public int getLength()
    {
        return length;
    }

    @Override
    public void clear()
    {
        length=0;
    }
}
