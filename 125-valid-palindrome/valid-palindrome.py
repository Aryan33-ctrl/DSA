class Solution(object):
    def isPalindrome(self, s):
        s=s.lower()
        clean=""

        for ch in s:
            if ch.isalnum():
                clean+=ch
        
        rev= ""

        for ch in clean:
            rev=ch+rev

        return rev==clean
        """
        :type s: str
        :rtype: bool
        """
        