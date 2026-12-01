}
      
        // Find the closest ancestor with the same character
        // If stack has more than 1 element, the second-to-last is the closest ancestor
        // Otherwise, use the parent node
        int closestAncestorWithSameChar = charToNodeStack[charIndex].size() > 1 ? 
            charToNodeStack[charIndex].get(charToNodeStack[charIndex].size() - 2) : 
            parentNode;
      
        // Add current node's subtree size to its closest ancestor with same character
        if (closestAncestorWithSameChar >= 0) {
            subtreeSizes[closestAncestorWithSameChar] += subtreeSizes[currentNode];
        }
      
        // Pop current node from the character stack (backtrack)
        charToNodeStack[charIndex].remove(charToNodeStack[charIndex].size() - 1);
    }
}