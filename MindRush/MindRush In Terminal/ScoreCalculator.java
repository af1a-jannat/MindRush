public class ScoreCalculator {

    // Score = ঠিক item × difficulty নম্বর (Easy 1, Medium 2, Hard 3)
    // static = object না বানিয়েই ScoreCalculator.calculate(...) লিখে ডাকা যায়
    public static int calculate(int correct, int level) {
        return correct * level;
    }
}