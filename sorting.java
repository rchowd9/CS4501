public interface sortStrategy
{
    void sort (MyList list);
}

public class bubbleSort implements sortStrategy
{
    public void sort(MyList list) 
    {
        int n = list.size();
        for (int i = 0; i < n - 1; i++) 
        {
            for (int j = 0; j < n - i - 1; j++) 
            {
                if (list.get(j) > list.get(j + 1)) 
                {
                    list.swap(j, j + 1);
                }
            }
        }
        System.out.println("List was sorted using a bubble sort");
    }
}

public class MyList 
{
    private SortStrategy sortStrategy;

    public void setSortStrategy(SortStrategy strategy) 
    {
        this.sortStrategy = strategy;
    }

    public void performSort() 
    {
        if (sortStrategy != null) 
        {
            sortStrategy.sort(this);
        }
    }
}

MyList list = new MyList();
list.setSortStrategy(new BubbleSort()); 
list.performSort();