# 2353. Design a Food Rating System
# https://leetcode.com/problems/design-a-food-rating-system/
# Difficulty: Medium

class FoodRatings:

    def __init__(self, foods: list[str], cuisines: list[str], ratings: list[int]):
        self.lazychanges = {}

        size = len(foods)
        self.cuisineheaps = defaultdict(list)
        self.foodmap = {}
        for i in range(size):
            self.cuisineheaps[cuisines[i]].append((-ratings[i], foods[i]))
            self.foodmap[foods[i]] = cuisines[i]
        
        for h in self.cuisineheaps.values():
            heapq.heapify(h)
        

    def changeRating(self, food: str, newRating: int) -> None:
        h = self.cuisineheaps[self.foodmap[food]]
        heapq.heappush(h, (-newRating, food))
        self.lazychanges[food] = -newRating
        

    def highestRated(self, cuisine: str) -> str:
        h = self.cuisineheaps[cuisine]

        while True:
            htop = h[0]
            if htop[1] in self.lazychanges and htop[0] != self.lazychanges[htop[1]]:
                heapq.heappop(h)
            else:
                return htop[1]

# Your FoodRatings object will be instantiated and called as such:
# obj = FoodRatings(foods, cuisines, ratings)
# obj.changeRating(food,newRating)
# param_2 = obj.highestRated(cuisine)
