
class Solution {
    public int strongPasswordChecker(String password) {
        int n = password.length();

        boolean lower = false, upper = false, digit = false;

        for (char c : password.toCharArray()) {
            if (Character.isLowerCase(c)) lower = true;
            if (Character.isUpperCase(c)) upper = true;
            if (Character.isDigit(c)) digit = true;
        }

        int missing = 0;
        if (!lower) missing++;
        if (!upper) missing++;
        if (!digit) missing++;

        int replace = 0;
        int one = 0;
        int two = 0;

        for (int i = 2; i < n; ) {
            if (password.charAt(i) == password.charAt(i - 1) &&
                password.charAt(i) == password.charAt(i - 2)) {

                int len = 2;
                while (i < n && password.charAt(i) == password.charAt(i - 1)) {
                    len++;
                    i++;
                }

                replace += len / 3;

                if (len % 3 == 0) one++;
                else if (len % 3 == 1) two++;

            } else {
                i++;
            }
        }

        if (n < 6) {
            return Math.max(6 - n, missing);
        }

        if (n <= 20) {
            return Math.max(missing, replace);
        }

        int delete = n - 20;

        replace -= Math.min(delete, one);
        replace -= Math.min(Math.max(0, delete - one), two * 2) / 2;

        replace -= Math.max(0, delete - one - two * 2) / 3;

        return delete + Math.max(missing, replace);
    }
}
