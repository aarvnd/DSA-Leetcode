import java.util.*;

class Solution {
    public String findSmallestRegion(
            List<List<String>> regions,
            String region1,
            String region2
    ) {
        Map<String, String> parent = new HashMap<>();

        
        for (List<String> regionList : regions) {
            String parentRegion = regionList.get(0);

            for (int i = 1; i < regionList.size(); i++) {
                parent.put(regionList.get(i), parentRegion);
            }
        }

        
        Set<String> ancestors = new HashSet<>();

        while (region1 != null) {
            ancestors.add(region1);
            region1 = parent.get(region1);
        }

        
        while (!ancestors.contains(region2)) {
            region2 = parent.get(region2);
        }

        return region2;
    }
}
