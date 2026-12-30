class Solution {
    public String kthDistinct(String[] arr, int k) {

        Stack<String> st = new Stack<>();

        for(int i = arr.length - 1; i >= 0; i--) {
            int count = 0;

            for(int j = 0; j < arr.length; j++) {
                if(arr[i].equals(arr[j])) {
                    count++;
                }
            }

            if(count == 1) {
                st.push(arr[i]);
            }
        }

        while(st.size() > 0) {
            String s = st.pop();
            k--;

            if(k == 0) {
                return s;
            }
        }

        return "";
    }
}