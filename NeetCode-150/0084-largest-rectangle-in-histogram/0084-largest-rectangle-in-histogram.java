class Solution 
{
    public int largestRectangleArea(int[] heights) 
    {
        Deque<Integer> stack = new ArrayDeque<>();
        int MaxArea = 0;

        for(int i = 0;i<=heights.length;i++)
        {   int currentheight = (i==heights.length) ? 0 : heights[i];
            while(!stack.isEmpty() && currentheight < heights[stack.peek()])
            {
                int index = stack.pop();
                int height = heights[index];

                int  width;

                if(stack.isEmpty())
                {
                    width = i;
                }
                else
                {
                    width = i - stack.peek()-1;
                }

                int area = height * width;

                 MaxArea = Math.max(MaxArea,area);

            }
            
            if (i < heights.length) 
            {
                stack.push(i);
            }
        }
        return MaxArea;
        
    }
}