class Solution {
    
    public List<Integer> findClosestElements(int[] arr, int k, int x) {
        
        // Soln 1: Using Max Heap.
        
        List<Integer> l=new ArrayList();
        if(arr.length==0)
            return l;
        PriorityQueue<int[]> p=new PriorityQueue<int[]>((a,b)->{
            if(a[0]==b[0])
                return a[1]-b[1];
            else
                return a[0]-b[0]; 
        });
        
        for(int i=0;i<arr.length;i++)
        {
            int[] a=new int[]{Math.abs(x-arr[i]),i};
            p.add(a);
        }
        while(k>0)
        {
            int[] b=p.poll();
            l.add(arr[b[1]]);
            k--;
        }
        Collections.sort(l);
        return l;
        
        
        
        
    }
}