// 381. Insert Delete GetRandom O(1) - Duplicates allowed
// https://leetcode.com/problems/insert-delete-getrandom-o1-duplicates-allowed/
// Difficulty: Hard

class RandomizedCollection {

    Random random;
    Map<Integer, HashSet<Integer>> valMap;
    List<Integer> data;
    int dataLen = 0;

    public RandomizedCollection() {
        random = new Random();
        valMap = new HashMap<>();
        data = new ArrayList<>();
    }

    public boolean insert(int val) {
        var rVal = !valMap.containsKey(val);
        if(data.size() <= dataLen) {
            data.add(val);
        }
        else {
            data.set(dataLen, val);
        }
        dataLen++;
        valMap.computeIfAbsent(val, k -> new HashSet<>()).add(dataLen-1);
        return rVal;
    }

    public boolean remove(int val) {
        if(valMap.containsKey(val)) {
            var rEleSet = valMap.get(val);
            var currIdx = rEleSet.iterator().next();
            int valAtEnd = data.get(dataLen-1);
            data.set(currIdx, valAtEnd);
            rEleSet.remove(currIdx);
            if(currIdx != dataLen - 1) {
                valMap.get(valAtEnd).remove(dataLen-1);
                valMap.get(valAtEnd).add(currIdx);
            }
            if(rEleSet.isEmpty()) valMap.remove(val);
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
 * Your RandomizedCollection object will be instantiated and called as such:
 * RandomizedCollection obj = new RandomizedCollection();
 * boolean param_1 = obj.insert(val);
 * boolean param_2 = obj.remove(val);
 * int param_3 = obj.getRandom();
 */
