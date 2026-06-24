import java.util.LinkedList;
import java.util.Queue;
import java.util.Stack;
import java.util.ArrayList;
import java.util.List;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class Phase3 {

    public static void main(String[] args) {
        
        // =================================================================
        // PHASE 1: READ DATA FROM TXT FILE
        // =================================================================
        System.out.println("Reading data from file...");
        

        LinkedList<CarrierInfo> carrierList = readFromFile("supply_chain_manifest.txt"); 

        
        // =================================================================
        // PHASE 2: DISTRIBUTE INTO QUEUES
        // =================================================================
        Queue<CarrierInfo> queue1 = new LinkedList<>();
        Queue<CarrierInfo> queue2 = new LinkedList<>();
        Queue<CarrierInfo> queue3 = new LinkedList<>();

        // Distribute carriers based on the total number of shipments they have
        for (CarrierInfo carrier : carrierList) {
            int shipmentCount = carrier.getShipments().size();

            if (shipmentCount <= 2) {
                queue1.add(carrier);
            } else if (shipmentCount <= 4) {
                queue2.add(carrier);
            } else {
                queue3.add(carrier);
            }
        }

        
        // =================================================================
        // PHASE 3: STEP 1 - CREATE THE STACK
        // =================================================================
        System.out.println("\n=========================================");
        System.out.println("     STARTING CARRIER DEPARTURE PROCESS   ");
        System.out.println("=========================================\n");

        Stack<CarrierInfo> dispatchedStack = new Stack<>();

        // --- PHASE 3: STEP 3 ---
        // Round-robin processing loop: Repeat until ALL queues are empty
        while (!queue1.isEmpty() || !queue2.isEmpty() || !queue3.isEmpty()) {
            processQueue(queue1, dispatchedStack);
            processQueue(queue2, dispatchedStack);
            processQueue(queue3, dispatchedStack);
        }

        // --- PHASE 3: STEP 4 & 5 ---
        // Display the final departure log by popping from the stack (LIFO order)
        System.out.println("\n=========================================");
        System.out.println("           FINAL DEPARTURE LOG           ");
        System.out.println("=========================================");

        while (!dispatchedStack.isEmpty()) {
            // Pop the top carrier off the stack
            CarrierInfo carrier = dispatchedStack.pop();

            double totalTax = 0;

            // Loop through carrier's shipments to calculate total carbon tax
            for (ShipmentInfo shipment : carrier.getShipments()) {
                totalTax += shipment.getCarbonTaxCost();
            }

            // Displaying carrier details formatted cleanly
            System.out.println("Carrier Name   : " + carrier.getCarrierName());
            System.out.println("Fleet Type     : " + carrier.getFleetType());
            System.out.println("Total Shipments: " + carrier.getShipments().size());
            System.out.printf("Total Carbon Tax: RM %.2f\n", totalTax);
            System.out.println("-----------------------------------------");
        }
        
        System.out.println(">>> Departure log processing complete. <<<");
    }

    // --- PHASE 3: STEP 2 ---
    // Helper method to process a batch of up to 5 carriers from a single queue
    public static void processQueue(Queue<CarrierInfo> queue, Stack<CarrierInfo> dispatchedStack) {
        int count = 0;

        // Process until either the queue runs dry or we hit the batch limit of 5
        while (!queue.isEmpty() && count < 5) {
            // Remove from front of the queue
            CarrierInfo carrier = queue.poll();

            System.out.println(carrier.getCarrierName() + " cleared for departure.");

            // Push into the stack
            dispatchedStack.push(carrier);

            count++;
        }
    }


    // =================================================================
    // PARSING LOGIC TAILORED TO YOUR TXT FORMAT
    // =================================================================
    public static LinkedList<CarrierInfo> readFromFile(String fileName) {
        LinkedList<CarrierInfo> temporaryList = new LinkedList<>();
        
        try (BufferedReader br = new BufferedReader(new FileReader(fileName))) {
            String line;
            while ((line = br.readLine()) != null) {
                // Split line using the pipe symbol "|"
                String[] data = line.split("\\|");
                
                if (data.length < 9) continue; // Skip malformed lines
                
                String carrierId = data[0];
                String carrierName = data[1];
                String fleetType = data[2];
                
                String shipmentId = data[3];
                String packageType = data[4];
                int ecoPriorityScore = Integer.parseInt(data[5]);
                String dispatchDate = data[6];
                int estimatedTransitTime = Integer.parseInt(data[7]);
                double carbonTaxCost = Double.parseDouble(data[8]); // Last column is Carbon Tax

                // Create a shipment object
                ShipmentInfo shipment = new ShipmentInfo(
                    shipmentId,
                    packageType,
                    ecoPriorityScore,
                    dispatchDate,
                    estimatedTransitTime,
                    carbonTaxCost
                );

                // Check if we have already created this carrier in our list
                CarrierInfo existingCarrier = null;
                for (CarrierInfo c : temporaryList) {
                    if (c.getCarrierName().equals(carrierName)) {
                        existingCarrier = c;
                        break;
                    }
                }

                if (existingCarrier != null) {
                    existingCarrier.addShipment(shipment);
                } else {
                    CarrierInfo newCarrier =
                    new CarrierInfo(
                        carrierId,
                        carrierName,
                        fleetType
                    );
                    newCarrier.addShipment(shipment);
                    temporaryList.add(newCarrier);
                }
            }
        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
        }

        return temporaryList;
    }
}