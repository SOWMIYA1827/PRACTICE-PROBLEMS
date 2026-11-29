class Solution {

    public void appendGroup(int num, StringBuilder sb,
            String[] sName, String[] dName,
            HashMap<Integer, String> storage) {

        if (num >= 100) {
            int temp = num / 100;
            sb.append(sName[temp - 1]);
            sb.append(" Hundred");
            num %= 100;
        }

        if (num >= 11 && num <= 19) {
            if (sb.length() > 0 &&
                    sb.charAt(sb.length() - 1) != ' ') {
                sb.append(" ");
            }
            sb.append(storage.get(num));
        } else if (num >= 10) {
            int temp = num / 10;

            if (sb.length() > 0 &&
                    sb.charAt(sb.length() - 1) != ' ') {
                sb.append(" ");
            }

            sb.append(dName[temp - 1]);
            num %= 10;
        }

        if (num >= 1 && num <= 9) {
            if (sb.length() > 0 &&
                    sb.charAt(sb.length() - 1) != ' ') {
                sb.append(" ");
            }

            sb.append(sName[num - 1]);
        }
    }

    public String numberToWords(int num) {
        if (num == 0) {
            return "Zero";
        }

        int[] value = { 1000000000, 1000000, 1000 };
        String[] Name = { "Billion", "Million", "Thousand" };

        String[] sName = { "One", "Two", "Three", "Four", "Five", "Six", "Seven", "Eight", "Nine" };

        String[] dName = { "Ten", "Twenty", "Thirty", "Forty", "Fifty", "Sixty", "Seventy", "Eighty", "Ninety" };

        HashMap<Integer, String> storage = new HashMap<>();
        storage.put(11, "Eleven");
        storage.put(12, "Twelve");
        storage.put(13, "Thirteen");
        storage.put(14, "Fourteen");
        storage.put(15, "Fifteen");
        storage.put(16, "Sixteen");
        storage.put(17, "Seventeen");
        storage.put(18, "Eighteen");
        storage.put(19, "Nineteen");

        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < value.length; i++) {
            if (num >= value[i]) {
                int temp = num / value[i];

                if (sb.length() > 0) {
                    sb.append(" ");
                }
                appendGroup(temp, sb, sName, dName, storage);

                sb.append(" ").append(Name[i]);
                num %= value[i];
            }
        }

        if (num > 0) {

            if (sb.length() > 0) {
                sb.append(" ");
            }

            appendGroup(num, sb, sName,
                    dName, storage);
        }

        return sb.toString().trim();

    }
}