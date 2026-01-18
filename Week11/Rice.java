package Week11;

public class Rice extends Crop implements Transportable{
    
    public Rice(double landArea){
        super("Rice", "Monsoon", landArea);
    }
    
       @Override
    public double calculateYield() {
        return landArea * 4.5;
    }

    @Override
    public double calculateWaterRequirement() {
        return landArea * 1600;
    }
    
    @Override
    public double calculateTransportCost(){
        return landArea * 500;
    }
    
    @Override
    public String getTransportMethod(){
        return "Trucks";
    }
    
}