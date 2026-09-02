// 380. Insert Delete GetRandom O(1)
// https://leetcode.com/problems/insert-delete-getrandom-o1/
// Difficulty: Medium

class RandomizedSet {

    Random random;
    HashMap<Integer, Integer> valMap;
    List<Integer> data;
    int dataLen = 0;

    public RandomizedSet() {
        random = new Random();
        valMap = new HashMap<>();
        data = new ArrayList<>();
    }

    public boolean insert(int val) {
        if(!valMap.containsKey(val)) {
            if(data.size() <= dataLen) {
                data.add(val);
            }
            else {
                data.set(dataLen, val);
            }
            dataLen++;
            valMap.put(val, dataLen-1);
            return true;
        }
        return false;
    }

    public boolean remove(int val) {
        if(valMap.containsKey(val)) {
            int currIdx = valMap.get(val);
            int valAtEnd = data.get(dataLen-1);
            data.set(currIdx, valAtEnd);
            valMap.put(valAtEnd, currIdx);
            valMap.remove(val);
            dataLen--;
            return true;
        }
        return false;
    }

    public int getRandom() {
        int rint = random.nextInt(dataLen);
        return data.get(rint);
    }
}

/**
 * Your RandomizedSet object will be instantiated and called as such:
 * RandomizedSet obj = new RandomizedSet();
 * boolean param_1 = obj.insert(val);
 * boolean param_2 = obj.remove(val);
 * int param_3 = obj.getRandom();
 */
