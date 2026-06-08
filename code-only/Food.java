public class Food extends Tangible {
    String name;

    public Food(String name, Coordinates coordinates) {
        this.name = name;
        super.reference = name;
        super.coordinates = coordinates;
    }

    public String getName() {
        return name;
    }

}
