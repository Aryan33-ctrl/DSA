class Solution {
    public int findComplement(int num) {
        StringBuilder binary = new StringBuilder();
        while (num > 0) {
            int rem = num % 2;
            binary.insert(0, rem); 
            num /= 2;
        }
        
        
        for (int i = 0; i < binary.length(); i++) {
            if (binary.charAt(i) == '0') {
                binary.setCharAt(i, '1');
            } else {
                binary.setCharAt(i, '0');
            }
        }

        int decimal = 0;
        for (int i = 0; i < binary.length(); i++) {
            int bit = binary.charAt(i) - '0';
            decimal = decimal * 2 + bit;
        }
        return decimal;
    }
}
