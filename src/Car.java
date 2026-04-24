public class Car {
    private int speed;
    private Engine engine;
    public void setEngine(Engine engine) {
        this.engine = engine;
    }
    public Car(Engine engine) {
        this.engine = engine;
        this.speed = 0;
    }

    public void startEngine(){
        speed=0;
        engine.reactToSpeed(speed);
    }
    public void stopEngine() {
        speed = 0;
        engine.reactToSpeed(speed);
    }

    public void accelerate() {
        if (speed < 200) {
            speed += 20;
            if (speed > 200) {
                speed = 200;
            }
            engine.reactToSpeed(speed);
        }
    }

    public void brake() {
        if (speed > 0) {
            speed -= 20;
            if (speed < 0) {
                speed = 0;
            }
            engine.reactToSpeed(speed);
        }
    }

}
