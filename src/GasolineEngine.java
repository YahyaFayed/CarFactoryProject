public class GasolineEngine implements Engine{
    private int internalSpeed;
    @Override
    public void increase(){
        internalSpeed++;
    }
    @Override
    public void decrease(){
        internalSpeed--;
    }
    @Override
    public void reactToSpeed(int carCurrentSpeed){
        if (internalSpeed > carCurrentSpeed){
            decrease();
        }
        else if  (internalSpeed < carCurrentSpeed){
            increase();
        }

    }
}
