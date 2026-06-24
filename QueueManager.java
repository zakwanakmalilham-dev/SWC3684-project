import java.util.*;

public class QueueManager
{

    // Queue declarations
    private static Queue<CarrierInfo> queue1;
    private static Queue<CarrierInfo> queue2;
    private static Queue<CarrierInfo> queue3;

    public QueueManager()
    {
        queue1 = new LinkedList<>();
        queue2 = new LinkedList<>();
        queue3 = new LinkedList<>();
    }

    // Sort carriers into queues
    public void sortCarriers(LinkedList<CarrierInfo> carrierList)
    {
        boolean sendToQueue1 = true;

        for (CarrierInfo carrier : carrierList)
        {
            int shipmentCount = carrier.getShipments().size();

            if (shipmentCount > 3)
            {
                queue3.add(carrier);
            }
            else
            {
                if (sendToQueue1)
                {
                    queue1.add(carrier);
                }
                else
                {
                    queue2.add(carrier);
                }
                sendToQueue1 = !sendToQueue1;
            }
        }
    }

    // Display all queues
    public void displayAllQueues()
    {
        displayQueue("REGIONAL MICRO-DISTRIBUTION QUEUE", queue1);
        displayQueue("CROSS-BORDER EXPRESS QUEUE", queue2);
        displayQueue("INDUSTRIAL BULK LOGISTICS FLEET", queue3);
    }

    // Display one queue
    private static void displayQueue(String title, Queue<CarrierInfo> queue)
    {
        System.out.println("========= " + title + " ==========");

        for (CarrierInfo carrier : queue)
        {
            System.out.println("Carrier Name : " + carrier.getCarrierName());
            System.out.println("Fleet Type   : " + carrier.getFleetType());

            double totalCarbonTax = 0;
            System.out.println("Shipments:");

            for (ShipmentInfo shipment : carrier.getShipments())
            {
                System.out.println("   " + shipment.getShipmentId());
                totalCarbonTax += shipment.getCarbonTaxCost();
            }

            System.out.println("Total Carbon Tax Cost : RM " + totalCarbonTax);
            System.out.println();
        }
    }
    
 
    public static void main(String[] args)
    {
        LinkedList<CarrierInfo> carrierList =
        LinkedListClass.readFile();
        
        QueueManager qm = new QueueManager();
        
        qm.sortCarriers(carrierList);
        
        qm.displayAllQueues();
    }
}