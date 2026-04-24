//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Factory factory = new Factory();
        Car car = factory.createCar(EngineType.HYBRID);

        car.startEngine();
        car.accelerate();
        car.accelerate();
        car.accelerate();
        car.brake();
        car.stopEngine();

        System.out.println("Program finished successfully");

    }
}