int root = find(i);
            List<Character> component = componentCharacters[root];
    
            charArray[i] = component.remove(component.size() - 1);
        }
      
        return String.valueOf(charArray);
    }
    private int find(int x) {
        if (parent[x] != x) {
            parent[x] = find(parent[x]);
        }
        return parent[x];
    }
}