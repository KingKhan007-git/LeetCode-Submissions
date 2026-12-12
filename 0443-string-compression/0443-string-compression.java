
class Solution {
    public int compress(char[] chars) {

        int read = 0;
        int write = 0;

        while (read < chars.length) {

            char current = chars[read];
            int count = 0;

            while (read < chars.length && chars[read] == current) {
                read++;
                count++;
            }

            chars[write] = current;
            write++;

            if (count > 1) {
                String num = String.valueOf(count);

                for (int k = 0; k < num.length(); k++) {
                    chars[write] = num.charAt(k);
                    write++;
                }
            }
        }

        return write;
    }
}
