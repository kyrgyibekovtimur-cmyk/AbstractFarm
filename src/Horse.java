public class Horse extends Animals{
    private String colour;

    public Horse(int weight, int age, String gender, String nickName, String colour) {
        super(weight, age, gender, nickName);
        this.colour = colour;

    }

    @Override
    public String toString() {
        return "Horse{" +
                "colour='" + colour + '\'' +
                "} " + super.toString();
    }
}



