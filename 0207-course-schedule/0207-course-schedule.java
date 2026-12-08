class Solution {
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        List<List<Integer>> adj = new ArrayList<>();
        
        for(int i = 0 ; i < numCourses ; i ++){
            adj.add(new ArrayList<>());
        }

        int[] inDegree = new int[numCourses];
        for(int[] arr : prerequisites){
            adj.get(arr[1]).add(arr[0]);
            inDegree[arr[0]]++;
        }

        Queue<Integer> q = new LinkedList<>();
        for(int i = 0 ; i < inDegree.length ; i++){
            if(inDegree[i] == 0){
                q.offer(i);
            }
        }

        int count = 0;
        while(!q.isEmpty()){
            int course = q.poll();
            count++;

            for(int i : adj.get(course)){
                inDegree[i]--;
                if(inDegree[i] == 0){
                    q.add(i);
                }
            }
        }

        return count == numCourses;
    }
}