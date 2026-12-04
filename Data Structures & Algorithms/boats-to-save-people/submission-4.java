class Solution {
    public int numRescueBoats(int[] people, int limit) {

        Arrays.sort(people);
        int high=people.length-1;
        int low=0;
        int boats=0;
        
        while(high>=low){
        if((people[high]+people[low])<=limit){
            boats++;
            high--;
            low++;
        }else{
            boats++;
            high--;
        }
        }
        return boats;

    }
}