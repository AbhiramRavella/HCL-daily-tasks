
//Design HashSet
class MyHashSet {
    
    private boolean[] storage;

    public MyHashSet() {
        storage = new boolean [1_000_001];
    }
    
    public void add(int key) {
        storage[key] = true;
    }
    
    public void remove(int key) {
        storage[key] = false;
    }
    
    public boolean contains(int key) {
        return storage[key];
    }
} 

// Candies problem
class Solution {
    public List<Boolean> kidsWithCandies(int[] candies, int extra) {
        int maxi = 0;
        for(int candy:candies){
            maxi = Math.max(maxi,candy);
        }
        List<Boolean> result = new ArrayList<>();
        for(int candy: candies){
            if(candy + extra >= maxi){
                result.add(true);
            }else{
                result.add(false);
            }
        }
        return result;
    }
}

//Length of Last Word
class Solution {
    public int lengthOfLastWord(String s) {
        s = s.trim();
        
        int length = 0;
        for (int i = s.length() - 1; i >= 0; i--) {
            if (s.charAt(i) != ' ') {
                length++;
            }
            else if (length > 0) {
                break;
            }
        }
        
        return length;
    }
} 