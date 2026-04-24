public class HybridEngine implements Engine {
    private GasolineEngine gasolineEngine;
    private ElectricEngine electricEngine;

    public HybridEngine(){
    gasolineEngine = new GasolineEngine();
    electricEngine = new ElectricEngine();
    }

    @Override
    public void increase() {}

    @Override
    public void decrease(){}

    @Override
    public void reactToSpeed(int carCurrentSpeed) {
        if (carCurrentSpeed<50){
            electricEngine.reactToSpeed(carCurrentSpeed);
        }
        else {
            gasolineEngine.reactToSpeed(carCurrentSpeed);
        }


    }
}