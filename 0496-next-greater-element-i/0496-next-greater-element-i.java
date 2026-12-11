class Solution {
    public int[] nextGreaterElement(int[] nums1, int[] nums2) {
        Stack<Integer> st = new Stack<>();
        int n1 = nums1.length;
        int n2 = nums2.length;

        int[] res = new int[n2];
        int[] fres = new int[n1];
        Arrays.fill(res, -1);
        st.push(0);

        for(int i = 1; i < n2; i++){
            while(!st.isEmpty() && nums2[st.peek()] < nums2[i]){
                res[st.peek()] = nums2[i];
                st.pop();
            }
            st.push(i);
        }

        HashMap<Integer, Integer> hm = new HashMap<>();

        for(int i = 0; i < n2; i++){
            hm.put(nums2[i], res[i]);
        }

        for(int i = 0; i < n1; i++){
            fres[i] = hm.get(nums1[i]);
        }
        return fres;
    }
}