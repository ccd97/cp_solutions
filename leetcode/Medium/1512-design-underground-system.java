// 1512. Design Underground System
// https://leetcode.com/problems/design-underground-system/
// Difficulty: Medium

import java.util.ArrayList;
import java.util.HashMap;

class UndergroundSystem {

    class Travel {
        String inStation;
        String outStation;
        int inTime = -1;
        int outTime = -1;
    }

    Map<String, Map<String, long[]>> gph = new HashMap<>();
    Map<Integer, Travel> tMap = new HashMap<>();

    public UndergroundSystem() {

    }

    private void calc(Travel t) {
        if(t.inTime != -1 && t.outTime != -1) {
            if(!gph.containsKey(t.inStation)) {
                gph.put(t.inStation, new HashMap<>());
            }
            var inMap = gph.get(t.inStation);
            if(!inMap.containsKey(t.outStation)) {
                inMap.put(t.outStation, new long[]{0,0});
            }
            long[] vals = gph.get(t.inStation).get(t.outStation);
            vals[0] = vals[0] + t.outTime - t.inTime;
            vals[1]++;
            gph.get(t.inStation).put(t.outStation, vals);
            t.inTime = -1;
            t.outTime = -1;
        }
    }

    public void checkIn(int id, String stationName, int t) {
        Travel trv = (tMap.containsKey(id)) ? tMap.get(id) : new Travel();
        trv.inTime = t;
        trv.inStation = stationName;
        tMap.put(id, trv);
        calc(trv);
    }

    public void checkOut(int id, String stationName, int t) {
        Travel trv = (tMap.containsKey(id)) ? tMap.get(id) : new Travel();
        trv.outTime = t;
        trv.outStation = stationName;
        tMap.put(id, trv);
        calc(trv);
    }

    public double getAverageTime(String startStation, String endStation) {
        if(!gph.containsKey(startStation) || !gph.get(startStation).containsKey(endStation)) {
            return 0.0;
        }
        long[] vals = gph.get(startStation).get(endStation);
        return 1.0*vals[0]/vals[1];
    }
}
