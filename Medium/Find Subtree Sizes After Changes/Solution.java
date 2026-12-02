for (int childNode : adjacencyList[currentNode]) {
        // Recursively process all children
      
        charToNodeStack[charIndex].add(currentNode);
        // Push current node onto the stack for its character
      
        int charIndex = characters[currentNode] - 'a';
        // Get character index (0-25 for a-z)
      
        // Initialize current node's subtree size to 1 (itself)
        subtreeSizes[currentNode] = 1;
    private void dfs(int currentNode, int parentNode) {
  
        return subtreeSizes;
    }
        dfs(0, -1);  // Start DFS from root (node 0) with no parent (-1)
      
        subtreeSizes = new int[nodeCount];
        // Initialize result array and perform DFS