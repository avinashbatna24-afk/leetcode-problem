class Solution {
    public long calculateScore(String[] inst, int[] values) {
        long score = 0;
        int i = 0;
        boolean[] visited = new boolean[inst.length];
        while(i>=0 && i<inst.length && !visited[i]){
            visited[i] = true;
            if("add".equals(inst[i])){
                score+=values[i];
                i++;

            }
            else{
                i+=values[i];
            }
        }
        return score;
    }
}