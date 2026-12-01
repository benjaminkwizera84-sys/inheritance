public class MachineLearning extends AI {

    private String algorithm;

    public MachineLearning(String name, int yearCreated, String algorithm) {
        super(name, yearCreated);
        this.algorithm = algorithm;
    }

    public String getAlgorithm() {
        return algorithm;
    }

    public void setAlgorithm(String algorithm) {
        this.algorithm = algorithm;
    }

    public void learn() {
        System.out.println("Learning using " + algorithm);
    }

    public void displayML() {
        System.out.println("Name: " + getName());
        System.out.println("Year Created: " + getYearCreated());
        System.out.println("Algorithm: " + algorithm);
    }
}
