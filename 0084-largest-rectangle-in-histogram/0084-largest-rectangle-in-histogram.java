class Solution {
    public int largestRectangleArea(int[] heights) {
        Stack<Integer> s = new Stack<>();
        int ans=0;
        int n=heights.length;
        int r[] = new int[heights.length];
        int l[] = new int[heights.length];
        //Calculating the next smaller right
        for(int i=n-1;i>=0;i--){
            while(!s.isEmpty() && heights[s.peek()]>heights[i]){
                s.pop();
            }
            r[i] = s.isEmpty()? n : s.peek();
            s.push(i);
        }
        //Calculating the next smaller left 
        while(!s.isEmpty()){//Here we are cleaning the stack if there are any values left 
            s.pop();
        }
        for(int i=0; i<heights.length;i++){
            while(!s.isEmpty() && heights[s.peek()]>=heights[i]){
                s.pop();
            }
             l[i] = s.isEmpty() ? -1 : s.peek();
            s.push(i);
        }
        for(int i=0;i<heights.length;i++){
            int width=r[i]-l[i]-1;
            int currarea=heights[i]* width;
            ans=Math.max(ans,currarea);
        }
        return ans;
    }
}