import java.util.ArrayList;
//CarrierInfo class stores information for each carrier record from supply_chain_manifest to here
public class CarrierInfo {

    private String carrierId;
    private String carrierName;
    private String fleetType;
    //import datatype form ShipmentInfo
    private ArrayList<ShipmentInfo> shipments;

    //constructor to initialize shipment values
    public CarrierInfo(String carrierId,
                       String carrierName,
                       String fleetType) {

        this.carrierId = carrierId;
        this.carrierName = carrierName;
        this.fleetType = fleetType;

        shipments = new ArrayList<>();
    }
    
    //import shipment values stored inside ShipmentInfo
    public void addShipment(ShipmentInfo shipment) {
        shipments.add(shipment);
    }
    
    //getter method
    public String getCarrierId() {
        return carrierId;
    }
    
    public String getCarrierName() {
    return carrierName;
    }
    
    public String getFleetType() {
        return fleetType;
    }

    public ArrayList<ShipmentInfo> getShipments() {
        return shipments;
    }
}