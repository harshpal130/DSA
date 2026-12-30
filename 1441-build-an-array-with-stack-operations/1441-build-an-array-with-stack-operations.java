class Solution {
    public List<String> buildArray(int[] target, int n) {
        List<String>ans = new ArrayList<>();
        Stack<Integer>st = new Stack<>();
        int j=0;
        for(int i=1;i<=n;i++){
            st.push(i);
            if(j==target.length){
                return ans;
            }
            ans.add("Push");

            if(j<target.length && target[j]!=st.peek()){
                st.pop();
                ans.add("Pop");
            }else{
                j++;
            }
        }
        return ans;
    }
}