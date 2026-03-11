public class Task3LegoContainers {

    public static void main(String[] args) {

        int amountOfBricks = 73;
        System.out.println("Amount of Lego bricks: " + amountOfBricks);

        int containerCapacity = 8;
        System.out.println("Container capacity: " + containerCapacity);

        int fullContainers = amountOfBricks / containerCapacity;
        System.out.println("Number of full containers: " + fullContainers);

        int remainingBricks = amountOfBricks % containerCapacity;
        System.out.println("Bricks in the not full container: " + remainingBricks);

        int totalContainers = fullContainers + (remainingBricks > 0 ? 1 : 0);
        System.out.println("Total containers (full and not full): " + totalContainers);
    }
}