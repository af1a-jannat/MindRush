public class Instructions {

    // game-এর নিয়ম পর্দায় দেখায়
    // static = object না বানিয়েই Instructions.show() লিখে ডাকা যায়
    public static void show() {
        System.out.println();
        System.out.println("--- Instructions ---");
        System.out.println("MindRush is a memory practice game.");
        System.out.println("1. Choose a challenge: Number, Word or Color Memory.");
        System.out.println("2. Choose a difficulty: Easy (3 items), Medium (5) or Hard (7).");
        System.out.println("3. The items are shown for a few seconds, then hidden.");
        System.out.println("4. Type what you remember and press Enter.");
        System.out.println("5. Score = correct items x difficulty number");
        System.out.println("   (Easy = 1, Medium = 2, Hard = 3).");
        System.out.println("6. Your best score is saved as your high score.");
        System.out.println();
        System.out.println("Note: MindRush is only a practice game.");
        System.out.println("It does not prove that it improves memory.");
    }
}