from collections import Counter


class Solution:
    def isAnagram(self, s: str, t: str) -> bool:
        # Two strings are anagrams iff they have identical character counts
        return Counter(s) == Counter(t)



        