class Solution {
    public String frequencySort(String s) {
        Map<Character , Integer> map = new HashMap<>();
        StringBuilder sb = new StringBuilder();
        for(int i = 0 ; i < s.length() ; i++)
        {
            char c = s.charAt(i);
            map.put(c , map.getOrDefault(c , 0) + 1);
        }

        PriorityQueue<int []> pq = new PriorityQueue<>((a , b) -> b[1] - a[1]);
        for(char key : map.keySet())
        {
            int[] pair = new int[2];
            pair[0] = key;
            pair[1] = map.get(key);
            pq.offer(pair);
        }

        while(!pq.isEmpty())
        {
            int[] arr = pq.poll();
            for(int i = 0 ; i < arr[1] ; i++)
            {
                sb.append((char)arr[0] + "");
            }
        }
        return sb.toString();
    }
}