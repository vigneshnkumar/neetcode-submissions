class Solution:
    def isPalindrome(self, s: str) -> bool:
        # Keep only letters/digits, lowercased, then compare with its reverse
        stripped = "".join(char for char in s if char.isalnum()).lower()
        return stripped == stripped[::-1]


        