class Solution {
    public List<Boolean> checkIfPrerequisite(int numCourses, int[][] prerequisites, int[][] queries) {
      int indeg[] = new int[numCourses];
      ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
      for(int i = 0; i<numCourses; i++){
        adj.add(new ArrayList<>());
      }
      for(int i = 0; i<prerequisites.length; i++){
        int u = prerequisites[i][0];
        int v = prerequisites[i][1];
        adj.get(u).add(v);
        indeg[v]++;
      }
      Queue<Integer> q = new LinkedList<>();
      for(int i = 0; i<indeg.length; i++){
        if(indeg[i]==0) q.add(i);
      }
    
     HashSet<Integer>[] map = new HashSet[numCourses];

    for (int i = 0; i < numCourses; i++) {
            map[i] = new HashSet<>();
        }
      while(!q.isEmpty()){
        int node = q.poll();
        for(int i = 0; i<adj.get(node).size(); i++){
            int neigh = adj.get(node).get(i);
            map[neigh].add(node);
            map[neigh].addAll(map[node]);

                indeg[neigh]--;

            if (indeg[neigh] == 0) {
                    q.add(neigh);
                }
      }
      }
      List<Boolean> ans = new ArrayList<>();

        for (int[] query : queries) {
            int u = query[0];
            int v = query[1];

            ans.add(map[v].contains(u));
        }

        return ans;

    }
}