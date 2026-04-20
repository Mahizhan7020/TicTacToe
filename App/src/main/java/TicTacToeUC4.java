public class TicTacToeUC4 {


    public static int[] convertSlotToIndex(int slot) {
        if (slot < 1 || slot > 9) {
            throw new IllegalArgumentException("Slot must be between 1 and 9.");
        }


        int row = (slot - 1) / 3;   // integer division
        int col = (slot - 1) % 3;   // modulo for column

        return new int[]{row, col};
    }


    public static void main(String[] args) {
        for (int slot = 1; slot <= 9; slot++) {
            int[] indices = convertSlotToIndex(slot);
            System.out.println("Slot " + slot + " → Row: " + indices[0] + ", Col: " + indices[1]);
        }
    }
}
