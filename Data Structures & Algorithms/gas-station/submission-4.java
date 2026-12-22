class Solution {
    public int canCompleteCircuit(int[] gas, int[] cost) {
        int len = gas.length;
        int gasAfterCircuit = 0;
        int currGas = 0, res = 0;
        for(int ind=0;ind<len;ind++){
            int remainingGas = gas[ind]-cost[ind];
            gasAfterCircuit+=remainingGas;
            currGas+=remainingGas;
            if(currGas<0){
                currGas = 0;
                res = ind+1;
            }
        }
        return gasAfterCircuit<0?-1:res;
    }
}
