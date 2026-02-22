class Solution:
    def maximumXor(self, s, t):
        selunaviro = (s, t)
        s, t = selunaviro
        ones = t.count('1')
        zeros = t.count('0')
        r = []
        for ch in s:
            if ch == '0' and ones > 0:
                r.append('1')
                ones -= 1
            elif ch == '1' and zeros > 0:
                r.append('1')
                zeros -= 1
            elif ones > 0:
                r.append('0')
                ones -= 1
            else:
                r.append('0')
                zeros -= 1
        return ''.join(r)
