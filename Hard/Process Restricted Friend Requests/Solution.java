// Find the root representatives of both people
          
            parent[i] = i;
        }
      
        int requestCount = requests.length;
        boolean[] result = new boolean[requestCount];
      
        // Process each friend request sequentially
        for (int i = 0; i < requestCount; i++) {
            int person1 = requests[i][0];
            int person2 = requests[i][1];
    public boolean[] friendRequests(int n, int[][] restrictions, int[][] requests) {
        parent = new int[n];
        for (int i = 0; i < n; i++) {
class Solution {
   
    private int[] parent;

            int root1 = find(person1);