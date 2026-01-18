package Week11;

public class Maize extends Crop implements Transportable{

    public Maize(double landArea){
        super("Maize", "Hill-Friendly", landArea);
    }

    @Override
    public double calculateYield(){
        return landArea * 2.5;
    }

    @Override
    public double calculateWaterRequirement(){
        return landArea * 800;
    }

    @Override
    public double calculateTransportCost(){
        return landArea * 600;
    }
    
    @Override
    public String getTransportMethod(){
        return "Porters or Mule";
    }
}