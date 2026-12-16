class Solution {
    public int maxArea(int[] heights) {
        int len = heights.length;
        int l = 0, r = len-1, max = 0 ;
        while (l < r) {
            int leftBar = heights[l], rightBar = heights[r];
            int area = (r-l) * Math.min(leftBar, rightBar);
            max = Math.max(area, max);
            if (leftBar <= rightBar) l++;
            else r--;
        }
        return max;
    }
}
