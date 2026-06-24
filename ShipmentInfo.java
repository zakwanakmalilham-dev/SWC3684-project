public class ShipmentInfo {
    //ShipmentInfo class stores information for each shipment record from supply_chain_manifest to here
    private String shipmentId;
    private String packageType;
    private int ecoPriorityScore;
    private String dispatchDate;
    private int estimatedTransitTime;
    private double carbonTaxCost;
    //constructor to initialize shipment values
    public ShipmentInfo(String shipmentId,
                        String packageType,
                        int ecoPriorityScore,
                        String dispatchDate,
                        int estimatedTransitTime,
                        double carbonTaxCost) {

        this.shipmentId = shipmentId;
        this.packageType = packageType;
        this.ecoPriorityScore = ecoPriorityScore;
        this.dispatchDate = dispatchDate;
        this.estimatedTransitTime = estimatedTransitTime;
        this.carbonTaxCost = carbonTaxCost;
    }

    // getters method to retrieve shipment values from supply_chain_manifest
    public String getShipmentId(){
        return shipmentId;
    }
    
    public String getPackageType(){
        return packageType;
    }
    
    public int getEcoPriorityScore(){
        return ecoPriorityScore;
    }
    
    public String getDispatchDate(){
        return dispatchDate;
    }
    
    public int getEstimatedTransitTime(){
        return estimatedTransitTime;
    }
    
    public double getCarbonTaxCost(){
        return carbonTaxCost;
    }
}