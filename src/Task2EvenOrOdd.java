public class Task2EvenOrOdd {

    public static void main(String[] args) {

        int randomNumber = (int) (Math.random() * 100) + 1;
        System.out.println("Generated random number between 1 and 100: " + randomNumber);

        int modulo = randomNumber % 2;
        System.out.println("Modulo 2 result: " + modulo);

        if (modulo == 0) {
            System.out.println(randomNumber + " is an even number");
        } else {
            System.out.println(randomNumber + " is an odd number");
        }
    }
}