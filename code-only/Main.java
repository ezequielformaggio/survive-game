
import java.util.ArrayList;

public class Main {

    public static void main(String[] args) throws InterruptedException {

        ArrayList<Tangible> components = new ArrayList<>();

        Map map = new Map(10,10);

        Food food = new Food("B", new Coordinates(2, 4));
        components.add(food);

        LivingCreature player = new LivingCreature(
            100,
            new Coordinates(9,9),
            100,
            100,
            "P",
            100,
            100,
            100
        );
        components.add(player);

        Clock clock = new Clock();

        boolean running = true;

        System.out.println("Starting...");
        
        while (running) {

            clock.advanceTime();
            map.update(components);
            player.update(components);
            
            player.hungry--;
            player.water--;
            player.sleep--;

            if (player.hungry <= 0 || player.water <= 0 || player.health <= 0) {
                System.out.println("Game over at time " + clock.time);
                running = false;
            }

            map.print();

            clearConsole();
        }

        
    }

    public static void clearConsole() throws InterruptedException {
        Thread.sleep(5000);
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }
}
