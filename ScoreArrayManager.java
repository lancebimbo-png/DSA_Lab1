// Source code is decompiled from a .class file using FernFlower decompiler (from Intellij IDEA).
public class ScoreArrayManager {
    private int[] scores;
    private int capacity;
    private int size;

    public ScoreArrayManager(int var1) {
        this.capacity = var1;
        this.scores = new int[var1];
        this.size = 0;
    }

    public void addInitial(int var1) {
        if (this.size < this.capacity) {
            this.scores[this.size++] = var1;
        }

    }

    public void display() {
        System.out.print("Scores: [");

        for (int var1 = 0; var1 < this.capacity; ++var1) {
            int var10001 = this.scores[var1];
            System.out.print(var10001 + (var1 < this.capacity - 1 ? ", " : ""));
        }

        System.out.println("] | Active Size: " + this.size + " | Cost: O(n)\n");
    }

    public int getScore(int var1) {
        if (var1 >= 0 && var1 < this.size) {
            System.out.println("Accessed index " + var1 + " = " + this.scores[var1] + " | Cost: O(1)");
            return this.scores[var1];
        } else {
            System.out.println("[Error] Access failed: Index " + var1 + " out of active bounds.");
            return -1;
        }
    }

    public void updateScore(int var1, int var2) {
        if (var1 >= 0 && var1 < this.size) {
            this.scores[var1] = var2;
            System.out.println("Updated index " + var1 + " to " + var2 + " | Cost: O(1)");
        } else {
            System.out.println("[Error] Update failed: Index " + var1 + " out of active bounds.");
        }
    }

    public void insertAt(int var1, int var2) {
        if (this.size >= this.capacity) {
            System.out.println("[Error] Insert failed: Array is full.");
        } else if (var1 >= 0 && var1 <= this.size) {
            for (int var3 = this.size; var3 > var1; --var3) {
                this.scores[var3] = this.scores[var3 - 1];
            }

            this.scores[var1] = var2;
            ++this.size;
            System.out.println("Inserted " + var2 + " at index " + var1 + " | Cost: O(n)");
        } else {
            System.out.println("[Error] Insert failed: Index " + var1 + " out of bounds.");
        }
    }

    public void deleteAt(int var1) {
        if (var1 >= 0 && var1 < this.size) {
            for (int var2 = var1; var2 < this.size - 1; ++var2) {
                this.scores[var2] = this.scores[var2 + 1];
            }

            this.scores[this.size - 1] = 0;
            --this.size;
            System.out.println("Deleted element at index " + var1 + " | Cost: O(n)");
        } else {
            System.out.println("[Error] Delete failed: Index " + var1 + " out of bounds.");
        }
    }

    public static void main(String[] var0) {
        ScoreArrayManager var1 = new ScoreArrayManager(5);
        var1.addInitial(72);
        var1.addInitial(90);
        var1.addInitial(84);
        System.out.println("--- Initial State ---");
        var1.display();
        System.out.println("--- Test 1: Access first and last valid indexes ---");
        var1.getScore(0);
        var1.getScore(2);
        var1.getScore(5);
        var1.display();
        System.out.println("--- Test 2: Insert 88 at index 1 (middle) ---");
        var1.insertAt(1, 88);
        var1.display();
        System.out.println("--- Test 3: Insert 99 at index 0 (front, all shift right) ---");
        var1.insertAt(0, 99);
        var1.display();
        System.out.println("--- Test 4: Update index 1 to 75 ---");
        var1.updateScore(1, 75);
        var1.display();
        System.out.println("--- Test 5: Delete final active element (index 4) ---");
        var1.deleteAt(4);
        var1.display();
        System.out.println("--- Test 6: Reject invalid index and full array ---");
        var1.insertAt(-1, 50);
        var1.insertAt(10, 50);
        var1.updateScore(99, 50);
        var1.insertAt(3, 95);
        var1.insertAt(4, 100);
        var1.display();
        var1.insertAt(5, 105);
    }
}
