public class Task1MarsWeight {

    static float earthWeightMammadzada = 75.0f;
    static float marsGravityMammadzada = 0.38f;
    static double marsWeightMammadzada;
    static int marsWeightIntMammadzada;
    static char marsWeightCharMammadzada;
    static int mathResultMammadzada;

    public static void main(String[] args) {

        System.out.println("Earth weight: " + earthWeightMammadzada);

        marsWeightMammadzada = earthWeightMammadzada * marsGravityMammadzada;
        System.out.printf("Mars weight (double, 4 decimal places): %.4f%n", marsWeightMammadzada);

        marsWeightIntMammadzada = (int) marsWeightMammadzada;
        System.out.println("Mars weight cast to int: " + marsWeightIntMammadzada);

        marsWeightCharMammadzada = (char) marsWeightIntMammadzada;
        System.out.println("Mars weight int cast to char: " + marsWeightCharMammadzada);

        mathResultMammadzada = marsWeightCharMammadzada + 10;
        System.out.println("Char value + 10 = " + mathResultMammadzada);
    }
}