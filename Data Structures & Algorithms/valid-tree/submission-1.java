class Solution {
    public boolean validTree(int n, int[][] edges) {
        if(edges.length != n-1) return false;
        if (! countComponent(n, edges)) return false ;
        return true;
        
        
    }
    public boolean countComponent(int n ,int[][] edges){
        if(edges.length == 0) return true;
        Map<Integer,List<Integer>> hm = new HashMap<>();
        for(int i = 0; i <n ; i++){
            hm.put(i, new ArrayList<>());
        }
        for (int i = 0; i < edges.length ;i++){
            hm.putIfAbsent(edges[i][0], new ArrayList<>());
            hm.putIfAbsent(edges[i][1], new ArrayList<>());

            hm.get(edges[i][0]).add(edges[i][1]);
            hm.get(edges[i][1]).add(edges[i][0]);            
        }
        Set<Integer> visit = new HashSet<>();
        dfs(hm ,edges[0][0],visit);
        for(int i = 0;i<edges.length;i++){
            if(!visit.contains(edges[i][0])){
                return false;
            }
            if (!visit.contains((edges[i][1]))){
                return false;
            }
        }
        return true;
    }
    public void dfs(Map<Integer,List<Integer>> hm, int start , Set<Integer> visit){
        // if(row <0 || col< 0 || row >= grid.length || col >= grid[0].length) {
        //     return;
        // }
        if (visit.contains(start)){
            return;
        }

        visit.add(start);

        for (int i = 0 ; i < hm.getOrDefault(start,new ArrayList<>()).size();i++){
            dfs(hm , hm.getOrDefault(start,new ArrayList<>()).get(i),visit);
        }
        
    }
    
}
