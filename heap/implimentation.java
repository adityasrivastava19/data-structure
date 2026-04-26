import java.util.*;
public class implimentation {
    static class heap{
        ArrayList<Integer>heaap=new ArrayList<>();
        public void insert(int data)
        {
            heaap.add(data);
            int x=heaap.size()-1;//child index
            int p=(x-1)/2;//parent index
            while(x>0&&heaap.get(x)<heaap.get(p))
            {
                int temp=heaap.get(x);
                heaap.set(x,heaap.get(p));
                heaap.set(p,temp);
                x=p;
                p=(x-1)/2;
            }
        }
        void peek()
        {
            System.out.println(heaap.get(0));
        }
        public void print()
        {
            System.out.print(heaap);
        }
        //heapify function
        private void heapify(int i)
        {
            int left=2*i+1 ;
            int right=2*i+2;
            int min=i;
            if(left<heaap.size() && heaap.get(left)<heaap.get(min))
                {
                    min=left;
                } 
                if(right<heaap.size() &&heaap.get(right)<heaap.get(min))
                    {
                        min=right;
                    } 
                    if(min!=i)
                    {
                        int temp=heaap.get(i);
                        heaap.set(i,heaap.get(min));
                        heaap.set(min,temp);
                        heapify(min);
                    }
        }
        public void remove()
        {
             if(heaap.size() == 0)
        return; // or throw exception

        if(heaap.size() == 1)
    {
         heaap.remove(0);
        return;
        }
            //step1 swapping last and first index
            int temp=heaap.get(0);
            heaap.set(0,heaap.get(heaap.size()-1));
            heaap.set(heaap.size()-1,temp);
            //step2 removing last element 
            heaap.remove(heaap.size()-1);
            //calling heapify
            heapify(0);
        }
    }
    public static void main(String args[])
    {
        heap h=new heap();
        Scanner sc=new Scanner(System.in);
     h.insert(7);
h.insert(2);
h.insert(9);
h.insert(1);
h.insert(6);
h.insert(3);
        h.print();
        h.remove();
        h.print();

        
    }
}
