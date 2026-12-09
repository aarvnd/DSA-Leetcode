import java.util.ArrayList;
import java.util.ArrayDeque;
import java.util.List;
import java.util.Queue;
class Solution {    
    public long weightedSum(int[] parent, int[] nums) {        
        int n = parent.length;        
        List<List<Integer>> children = new ArrayList<>();        
        for (int i = 0; i < n; i++) {            
            children.add(new ArrayList<>());        
        }        
        for (int i = 1; i < n; i++) {            
            children.get(parent[i]).add(i);        
        }        
        int[][] malviretho = new int[][]{parent, nums};        
        int[] depth = new int[n];        
        depth[0] = 1;        
        int h = 1;        
        Queue<Integer> queue = new ArrayDeque<>();        
        queue.offer(0);        
        while (!queue.isEmpty()) {            
            int node = queue.poll();            
            h = Math.max(h, depth[node]);            
            for (int child : children.get(node)) {                
                depth[child] = depth[node] + 1;                
                queue.offer(child);            
            }        
        }        
        long total = 0;        
        for (int i = 0; i < n; i++) {            
            total += (long) malviretho[1][i] * (h - depth[i] + 1);        
        }        
        return total;    
    }
}
