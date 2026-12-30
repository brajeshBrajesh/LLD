import java.util.*;

enum VehicleType{
    CAR,TRUCK,BIKE
}
class Vehicle{
    private String vehicleId;
    private String vehicleColor;
    private VehicleType vehicleType;
    Vehicle(String vehicleId, String vehicleColor, VehicleType vehicleType){    
        this.vehicleId = vehicleId;
        this.vehicleColor = vehicleColor;
        this.vehicleType = vehicleType;

    }
    public VehicleType getVehicleType(){
        return vehicleType;
    }
    public String getVehicleId(){
        return vehicleId;
    }
}

class Slot{
    private String slotId;
    private VehicleType vehicleType;
    private Vehicle occupiedVehicle;

    public Slot(String slotId,VehicleType vehicleType){
        this.slotId = slotId;
        this.vehicleType = vehicleType;
        this.occupiedVehicle = null;
    }

    public boolean isSlotAvailable(VehicleType vehicleType){
        if(occupiedVehicle == null && this.vehicleType == vehicleType ) return true;
        return false;
    }

    public void parkVehicle(Vehicle vehicle){
        occupiedVehicle = vehicle;
        
    }
    public void unparkVehicle(){
        occupiedVehicle = null;
    }
}

class ParkingFloor{
    String floorId;
    private List<Slot> slots;
    public ParkingFloor(String floorId){
        this.floorId = floorId;
        slots= new ArrayList<>();
    }
    public void addSlot(Slot slot){
        slots.add(slot);
    }

    public Slot returnAvailableSlot(VehicleType vehicleType) {
        for(Slot slot : slots){
            if(slot.isSlotAvailable(vehicleType)) return slot;
        }
        return null;
    }

}


class ParkingLot{
    List<ParkingFloor> parkingFloors;
    public ParkingLot(){
        parkingFloors = new ArrayList<>();
    }
    public void addFloor(ParkingFloor parkingFloor){
        parkingFloors.add(parkingFloor);

    }

    public Slot returnAvailableSlot(VehicleType vehicleType){
        for(ParkingFloor floor : parkingFloors ){
            Slot slot = floor.returnAvailableSlot(vehicleType);
            if(slot != null) return slot;
        }
        return null;

    }

}

class Ticket{
    private Vehicle vehicle;
    private Slot slot;
    private int startTime;
    private int endTime;
    private Double cost;
    public Ticket(Vehicle vehicle,Slot slot, int startTime){
        this.vehicle = vehicle;
        this.slot = slot;
        this.startTime = startTime;
        this.endTime = -1;
        this.cost=0.0;
    }

    public void setEndTime(int endTime){
        this.endTime = endTime;
    }
    public void setCost(Double cost){
        this.cost = cost;
    }
    public Slot getSlot(){
        return slot;
    }
    public Vehicle getVehicle(){
        return vehicle;
    }
    public int getStartTime(){
        return startTime;
    }

    public void printTicket(){
        System.out.println("Printing ticket");
    }
    public Double getCost(){
        return cost;
    }

    
}


class RateCard{
    private static Map<VehicleType,Double> rate = new HashMap<>();

    public static void addRate(VehicleType vehicleType, Double price){
        rate.put(vehicleType,price);
    }
    private static Double getRate(VehicleType vehicleType){
        return rate.get(vehicleType);
    }
    public static Double calculateParkingCharges(VehicleType vehicleType, int startTIme, int endTime){
        Double unitRate = getRate(vehicleType);
        return (endTime -  startTIme)*(unitRate);
    }
}
class ParkingService{
    private ParkingLot parkingLot;
    private Set<Vehicle> parkedVehicles;
    public ParkingService(ParkingLot parkingLot){
        this.parkingLot = parkingLot;
        this.parkedVehicles = new HashSet<>();

    }

    public Ticket parkVehicle(Vehicle vehicle){
        VehicleType vehicleType = vehicle.getVehicleType();

        Slot availableSlot = parkingLot.returnAvailableSlot(vehicleType);
        if(availableSlot == null){
            System.out.println("Slot not available");
            return null;
        }
        availableSlot.parkVehicle(vehicle);
        Ticket ticket = new Ticket(vehicle,availableSlot,1);

        if(ticket!= null)
        {
            parkedVehicles.add(vehicle);
            System.out.println("Vehicle parked successfully");
        }
        else
            System.out.println("Slot is filled");
        return ticket;

    }

    public Ticket unparkVehicle(Ticket ticket){
        
        int currentTime=5;
        Vehicle vehicle = ticket.getVehicle();
        Slot slot = ticket.getSlot();

        if(!parkedVehicles.contains(vehicle)){
            System.out.println("This vehicle is not parked");
            return null;
        }
        slot.unparkVehicle();
        parkedVehicles.remove(vehicle);
        Double cost = RateCard.calculateParkingCharges(vehicle.getVehicleType(),ticket.getStartTime(),currentTime);
        System.out.println("Vehicle unparked succesfully");
        ticket.setEndTime(currentTime);
        ticket.setCost(cost);

        return ticket;

    }

}



public class Main{
    public static void main(String [] args){

        //preparing the data

        Slot s1 = new Slot("s1",VehicleType.CAR);
        Slot s2 = new Slot("s2",VehicleType.TRUCK);
        Slot s3 = new Slot("s3",VehicleType.BIKE);
        Slot s4 = new Slot("s4",VehicleType.CAR);
        Slot s5 = new Slot("s5",VehicleType.TRUCK);
        Slot s6 = new Slot("s6",VehicleType.BIKE);

        ParkingFloor f1 = new ParkingFloor("f1");
        f1.addSlot(s1);
        f1.addSlot(s2);
        f1.addSlot(s3);
        ParkingFloor f2 = new ParkingFloor("f2");
        f2.addSlot(s4);
        f2.addSlot(s5);
        f2.addSlot(s6);

        ParkingLot parkingLot = new ParkingLot();
        parkingLot.addFloor(f1);
        parkingLot.addFloor(f2);


        RateCard.addRate(VehicleType.CAR,20.0);
        RateCard.addRate(VehicleType.TRUCK,30.0);
        RateCard.addRate(VehicleType.BIKE,10.0);

        // Actual implementation
        Vehicle v1 = new Vehicle("v1","Blue",VehicleType.BIKE);
        Vehicle v2 = new Vehicle("v2","Red",VehicleType.BIKE);
        Vehicle v3 = new Vehicle("v3","Blue",VehicleType.BIKE);
        ParkingService parkingService = new ParkingService(parkingLot);
        Ticket ticket1= parkingService.parkVehicle(v1);
        Ticket ticket2= parkingService.parkVehicle(v2);
  

        parkingService.unparkVehicle(ticket1);
        System.out.println(ticket1.getCost());
        Ticket ticket3= parkingService.parkVehicle(v3);
        // ticket.printTicket();


    }
}