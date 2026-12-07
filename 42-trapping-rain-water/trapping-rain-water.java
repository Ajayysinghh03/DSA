class Solution {
    public int trap(int[] height) {
        int  n = height.length;
        int[] pge = new int[n];
        int[] nge = new int[n];

        Stack<Integer> st = new Stack<>();
        for(int i=0;i<n;i++){
            while(!st.isEmpty() && st.peek()<=height[i]){
                st.pop();
            }
            if(!st.isEmpty()) pge[i] = st.peek();
            if(st.isEmpty()) st.add(height[i]);
        }

        st.clear();

        for(int i=n-1;i>=0;i--){
            while(!st.isEmpty() && st.peek()<=height[i]){
                st.pop();
            }
            if(!st.isEmpty()) nge[i] = st.peek();
            if(st.isEmpty()) st.add(height[i]);
        }

        int ans = 0;

        for(int i=0;i<n;i++){
            int output = Math.min(pge[i],nge[i]) - height[i];
            if(output>0) ans+=output;
        }

        return ans;
    }
}