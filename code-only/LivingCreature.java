
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;

public class LivingCreature extends Tangible {
    int health;
    int age;
    int strenght;
    int sleep;
    int hungry;
    int water;
    String name;

    public LivingCreature(int age, Coordinates coordinates, int health, int hungry, String name, int sleep, int strenght, int water) {
        this.age = age;
        super.coordinates = coordinates;
        this.health = health;
        this.hungry = hungry;
        this.name = name;
        super.reference = name;
        this.sleep = sleep;
        this.strenght = strenght;
        this.water = water;
    }

    public int getHealth() {
        return health;
    }

    public int getAge() {
        return age;
    }

    public int getStrenght() {
        return strenght;
    }

    public int getSleep() {
        return sleep;
    }

    public int getHungry() {
        return hungry;
    }

    public int getWater() {
        return water;
    }

    public String getName() {
        return name;
    }

    public boolean isClose(Coordinates coordinates) {
        int diffx = this.coordinates.x - coordinates.x;
        int diffy = this.coordinates.y - coordinates.y;
        return diffx < 1 && diffy < 1;
    }

    public void update(ArrayList<Tangible> components) {
        List<Food> foods = components.stream()
            .filter(Food.class::isInstance)
            .map(Food.class::cast)
            .toList();        
    
        if(foods.stream().anyMatch(f -> isClose(f.getCoordinates()))) {
            this.coordinates = new Coordinates(0, 0);
        } else {
            int random1 = ThreadLocalRandom.current().nextInt(1, 9);
            int random2 = ThreadLocalRandom.current().nextInt(1, 9);
            this.coordinates = new Coordinates(random1, random2);
        }
        
    }

}