public class Factory {

    public Car createCar(EngineType type) {
        return new Car(createEngine(type));
    }

    public void replaceEngine(Car car, EngineType type) {
        car.setEngine(createEngine(type));
    }

    private Engine createEngine(EngineType type) {
        if (type == EngineType.GASOLINE) {
            return new GasolineEngine();
        } else if (type == EngineType.ELECTRIC) {
            return new ElectricEngine();
        } else {
            return new HybridEngine();
        }
    }
}