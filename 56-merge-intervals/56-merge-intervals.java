class Solution {
    public int[][] merge(int[][] intervals) {
        List<int[]> res = new ArrayList<>();
        int[] ans = new int[2];
       Arrays.sort(intervals, (a,b)->a[0]-b[0]); // min
        int fi = intervals[0][0];
        int li = intervals[0][1];
        for(int[] i : intervals){
            if(i[0]<=li){
                li=Math.max(i[1],li);
            }else{
                ans[0]=fi;
                ans[1]=li;
                res.add(new int[]{fi,li});
                fi=i[0];
                li =i[1];
                System.out.print(ans[0]+"and " +ans[1]);
            }
        }
        // last one will be left out
         ans[0]=fi;
                ans[1]=li;
         System.out.print(ans[0]+"and " +ans[1]);
          res.add(new int[]{fi,li});
       
        return res.toArray(new int[0][]);
    }
}