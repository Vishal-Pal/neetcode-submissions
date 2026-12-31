class Solution {
    public boolean mergeTriplets(int[][] triplets, int[] target) {
        boolean xExists = false, yExists = false, zExists = false;
        // Check whether solution is possible at all
        for (int[] triplet : triplets) {
            if (triplet[0] == target[0]) {
                xExists = true;
            }
            if (triplet[1] == target[1]) {
                yExists = true;
            }
            if (triplet[2] == target[2]) {
                zExists = true;
            }
        }
        if (!xExists || !yExists || !zExists) {
            return false;
        }
        return canMerge(triplets, target, new int[3], 0);
    }

    private boolean canMerge(int[][] triplets, int[] target, int[] currTriplet, int ind) {
        if (currTriplet[0] == target[0] && currTriplet[1] == target[1] && currTriplet[2] == target[2]) {
            return true;
        }
        if(ind == triplets.length){
            return false;
        }
        int[] dup = new int[3];
        int[] triplet = triplets[ind];
        dup[0] = Math.max(currTriplet[0], triplet[0]);
        dup[1] = Math.max(currTriplet[1], triplet[1]);
        dup[2] = Math.max(currTriplet[2], triplet[2]);
        return canMerge(triplets, target, currTriplet, ind+1) || canMerge(triplets, target, dup, ind+1);
    }
}

/***


We can apply the operation once for a particular pair (i,j)
There is no benefit of choosing same (i, j) again as it will yield same result



When will no answer exist?

If the [x,y,z] of target do not exist inside the triplets (ai,bi,ci) whether in the same triplet or
different ones

That is immaterial



*/
