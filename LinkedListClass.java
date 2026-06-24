import java.util.LinkedList;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class LinkedListClass{
    public static LinkedList<CarrierInfo> readFile(){
        //Create an Linkedlist to create items
        //The Linkedlist refer to the constructor from InventoryItem class
        LinkedList<CarrierInfo> carrierList = new LinkedList<>();
        
        try{
            //Read value from supply_chain_manifest
            BufferedReader br = new BufferedReader(
            new FileReader("supply_chain_manifest.txt"));
    
            String line;
            //Write each items into a seperate line with each value seperated by delimiter,|
            //For loop for writing referring Linkedlist(carriesLiat)
            while ((line = br.readLine()) != null) {
            
                String[] data = line.split("\\|");
            
                String carrierId = data[0];
                String carrierName = data[1];
                String fleetType = data[2];
            
                String shipmentId = data[3];
                String packageType = data[4];
                int ecoPriorityScore = Integer.parseInt(data[5]);
                String dispatchDate = data[6];
                int estimatedTransitTime = Integer.parseInt(data[7]);
                double carbonTaxCost = Double.parseDouble(data[8]);
                
                ShipmentInfo shipment =
                new ShipmentInfo(
                shipmentId,
                packageType,
                ecoPriorityScore,
                dispatchDate,
                estimatedTransitTime,
                carbonTaxCost);
                
                
                
                CarrierInfo carrierFound = null;
  
                //If the carrier exists, the shipment is added to that carrier's shipment list
                for (CarrierInfo c : carrierList) {
                    if (c.getCarrierId().equals(carrierId)) {
                        carrierFound = c;
                        break;
                    }
                }    
                //a new CarrierInfo object is created and added to the LinkedList
                        if (carrierFound == null) {
                
                    CarrierInfo newCarrier =
                            new CarrierInfo(
                                    carrierId,
                                    carrierName,
                                    fleetType);
                
                    newCarrier.addShipment(shipment);
                
                    carrierList.add(newCarrier);
                }
                
                else {
                    carrierFound.addShipment(shipment);
                }
                //avoid duplication
            }
            //to check for error
        }catch(IOException e){
            e.printStackTrace();
        }    
         return carrierList;
        }
        
        public static void displayRawFile()
    {
        //to display value on output
        try
        {
            BufferedReader br =
                new BufferedReader(
                    new FileReader("supply_chain_manifest.txt"));
    
            String line;
    
            while ((line = br.readLine()) != null)
            {
                System.out.println(line);
            }
    
            br.close();
        }
        catch(IOException e)
        {
            e.printStackTrace();
        }
    }
    }
