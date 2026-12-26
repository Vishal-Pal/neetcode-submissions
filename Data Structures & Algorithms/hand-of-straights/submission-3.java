class Solution {
    public boolean isNStraightHand(int[] hand, int groupSize) {
        int len = hand.length;
        if(len%groupSize != 0){
            return false;
        }
        Arrays.sort(hand);
        Map<Integer, Integer> count = new HashMap<>();
        for(int card:hand){
            count.put(card, count.getOrDefault(card,0)+1);
        }
        for(int card:hand){
            if(count.get(card)==0){
                continue;
            }
            for(int val=card;val<card+groupSize;val++){
                int freq = count.getOrDefault(val,0);
                if(freq==0){
                    return false;
                }
                count.put(val, freq-1);
            }
        }
        return true;
    }
}

/***

Sorting hand - O(nlogn)
Iterating over each card
Then iterating over each group
O(n*n/groupSize) ~ O(n^2)
Best case - O(nlogn) ,Worst case -O(n^2)
        0 1 2 3 4 5 6 7
hand = [1,2,4,2,3,5,3,4], groupSize = 4


[1,2,3,4]  [2,3,4,5]

Check #1  - Array length should be divisible by group size



[1,2,3,3,4,5,6,7]

hand
[1,2,4,2,3,5,3,4]
sort
[1,2,2,3,3,4,4,5]

[1,2,3,4]
[2,3,4,5]
2 choices -> Add it to group 1 -> And the current group size is less than group size and When this element is the previous element +1
or Add it to group 2-> When group 2 is empty or this element is the previous element +1


[1,2,3,3,4,5,6,7]

[1,2,3,4]
[3]

noOfGroups = len/groupSize


2D List - groups
I'll iterate over hands
And then for every hands i, I'll try to add it in one of the groups
To be added in a group -
Either the group is empty or group size is less than groupSize and this element is 1 greater than the previous element in group
I'll keep a boolean isAdded to track whether the current element is added to any group
If by this procedure, we aren't able to add it in any group
We can immediately return false;
**/
