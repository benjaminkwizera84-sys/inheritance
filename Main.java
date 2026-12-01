public class Main {

    public static void main(String[] args) {

        // Parent object
        AI ai = new AI("General AI", 1956);
        ai.think();

        // Child object
        MachineLearning ml = new MachineLearning("ML Model", 2025, "Neural Network");
        ml.think();   // inherited from AI
        ml.learn();   // its own method
        ml.displayML();
    }
}
