}
      
        return result;
    }

    /**
     * Find operation with path compression for Union-Find.
     * @param x The node to find the root for
     * @return The root representative of the node's group
     */
    private int find(int x) {
        // Path compression: make all nodes point directly to root
        if (parent[x] != x) {
            parent[x] = find(parent[x]);
        }
        return parent[x];
    }
}