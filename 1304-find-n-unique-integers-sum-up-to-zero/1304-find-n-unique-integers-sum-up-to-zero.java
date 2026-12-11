class Solution {
    public int[] sumZero(int n) {

        List<Integer> store = new ArrayList<>();

        if (n % 2 != 0) {
            store.add(0);

            for (int i = 1; i <= n / 2; i++) {
                int num = i * -1;
                store.add(i);
                store.add(num);
            }
        } else {
            for (int i = 1; i <= n / 2; i++) {
                int num = i * -1;
                store.add(i);
                store.add(num);
            }
        }
        int[] arr = store.stream().mapToInt(Integer::intValue).toArray();
        // Arrays.sort(arr);
        return arr;

    }
}