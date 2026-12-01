    public static void main(String[] args) {
        int[][] nums = new int[3][4];

        // 1. Fill the array using standard loops (needed for row/column math)
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 4; j++) {
                nums[i][j] = (i + 1) * (j + 1);
            }
        }

        // 2. Print the array as a 3x4 grid using enhanced for-loops
        for (int[] n : nums) {
            for (int m : n) {
                System.out.print(m + " "); // Print numbers side-by-side
            }
            System.out.println(); // Move to the next line after each row
        }
    }
