// 2220. Find All Possible Recipes from Given Supplies
// https://leetcode.com/problems/find-all-possible-recipes-from-given-supplies/
// Difficulty: Medium

class Solution {
    public List<String> findAllRecipes(String[] recipes, List<List<String>> ingredients, String[] supplies) {
        List<String> result = new ArrayList<>();
        Set<String> recipSet = new HashSet<>();
        recipSet.addAll(Arrays.asList(recipes));


        HashMap<String, List<String>> graph = new HashMap<>();
        HashMap<String, Integer> indegree = new HashMap<>();
        for(int i=0; i<recipes.length; i++) {
            for(var ing: ingredients.get(i)) {
                graph.computeIfAbsent(ing, x -> new ArrayList<>()).add(recipes[i]);
                indegree.merge(recipes[i], 1, Integer::sum);
            }
        }

        ArrayDeque<String> queue = new ArrayDeque<>();
        queue.addAll(Arrays.asList(supplies));

        while (!queue.isEmpty()) {
            var top = queue.poll();
            if(recipSet.contains(top)) result.add(top);
            for(var nn : graph.getOrDefault(top, new ArrayList<>())) {
                int newDegree = indegree.get(nn)-1;
                indegree.put(nn, newDegree);
                if(newDegree == 0) queue.add(nn);
            }
        }

        return result;
    }
}
