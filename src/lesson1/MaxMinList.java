package lesson1;
import java.util.ArrayList;
import java.util.List;
public class MaxMinList extends ArrayList<Integer> {
    public int min ()
    {
        if (this.isEmpty())
        {
            throw new IllegalArgumentException("Nhập lai đi sai rồi ");

        }
        int min= this.get(0);
        for(int i = 0; i< this.size(); i++)
        {
            if(this.get(i)<min)
            {
                min = this.get(i);
            }
        }
        return min;
    }
    public int max()
    {
        if (this.isEmpty())
        {
            throw new IllegalArgumentException("Nhập lai đi sai rồi ");
        }
        int max = this.get(0);
        for (int i =0; i < this.size(); i++)
        {
            if(this.get(i)>max)
            {
                max= this.get(i);
            }
        }
        return max;
    }
}
