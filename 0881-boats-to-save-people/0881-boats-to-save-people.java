class Solution {
    public int numRescueBoats(int[] people, int limit) {
        Arrays.sort(people);
        int countBoat = 0;
        int si = 0;
        int ei = people.length - 1;

        while (si <= ei) {
            if (people[si] + people[ei] <= limit) {
                si++; 
            }
            ei--;
            countBoat++;
        }

        return countBoat;
    }
}
