}
      
        int closestAncestorWithSameChar = charToNodeStack[charIndex].size() > 1 ? 
            charToNodeStack[charIndex].get(charToNodeStack[charIndex].size() - 2) : 
            parentNode;
        if (closestAncestorWithSameChar >= 0) {
            subtreeSizes[closestAncestorWithSameChar] += subtreeSizes[currentNode];
        }
        charToNodeStack[charIndex].remove(charToNodeStack[charIndex].size() - 1);
    }
            dfs(childNode, currentNode);
        for (int childNode : adjacencyList[currentNode]) {
        // Recursively process all children
      
        charToNodeStack[charIndex].add(currentNode);
        // Push current node onto the stack for its character
      
        int charIndex = characters[currentNode] - 'a';
}