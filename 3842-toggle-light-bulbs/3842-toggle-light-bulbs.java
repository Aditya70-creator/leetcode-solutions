import java.util.*;

class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        Set<Integer> on = new TreeSet<>();

        for (int bulb : bulbs) {
            if (on.contains(bulb)) {
                on.remove(bulb);
            } else {
                on.add(bulb);
            }
        }

        return new ArrayList<>(on);
    }
}