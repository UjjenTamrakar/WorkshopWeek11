package Week11;

public class CropCalculator{

    public static void main(String[] args){

        Crop[] crops= {
                new Rice(20),
                new Wheat(13),
                new Maize(8)
            };
        
            for (int i = 0; i < crops.length; i++){
                crops[i].displayCropInfo();
                Transportable transport = (Transportable) crops[i];
                System.out.println("Transportation Method: " + transport.getTransportMethod());
                System.out.println("Transportation Cost: " + transport.calculateTransportCost());

        }
    }
}