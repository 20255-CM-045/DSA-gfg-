class Solution {
public:
    int getLongestPrefix(string &t) {
        int m = t.length();
        for (int a = m; a >= 1; a--) {
            if (t[a] != t[0]) continue;
            int len = a;
            int x = 0, y = a;
            while (y < m && t[x] == t[y]) {
                x = (x + 1) % len;
                y++;
            }
            if (y == m) {
                return len;
            }
        }
        return -1;
    }
};
