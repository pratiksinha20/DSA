for (int childNode = 1; childNode < nodeCount; ++childNode) {
        // Build adjacency list from parent array (skip root at index 0)
      
        Arrays.setAll(charToNodeStack, index -> new ArrayList<>());
        Arrays.setAll(adjacencyList, index -> new ArrayList<>());
        // Create empty lists for each node and character
      
        this.characters = s.toCharArray();
        adjacencyList = new List[nodeCount];
        charToNodeStack = new List[26];  // 26 letters in alphabet
        // Initialize data structures
        int nodeCount = s.length();
      
    public int[] findSubtreeSizes(int[] parent, String s) {
    private char[] characters;  // Character array from input string
    private int[] subtreeSizes;  // Result array storing subtree sizes
  
    private List<Integer>[] adjacencyList;  // Tree structure as adjacency list
    private List<Integer>[] charToNodeStack;  // Stack of nodes for each character (a-z)
class Solution {