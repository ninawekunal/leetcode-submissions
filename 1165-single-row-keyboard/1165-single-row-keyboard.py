class Solution:
    def calculateTime(self, keyboard: str, word: str) -> int:
        keyboard_dict = {}
        for i in range(len(keyboard)):
            keyboard_dict[keyboard[i]] = i
        dist = 0
        prev_loc = 0
        for w in word:
            dist += abs(keyboard_dict[w] - prev_loc)
            prev_loc = keyboard_dict[w]
        return dist
        