package core;

import models.Vehicle;
import models.Electric;
import models.TwoWheeler;
import exceptions.ParkingLotFullException;
import exceptions.VehicleNotFoundException;
import java.time.*;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.stream.Collectors;



public class ParkingLot {
    private int capacity;
    private Queue<String> availableSlots = new LinkedList<>();
    private Map<String, ParkingDetails> activeParkings = new HashMap<>();
    private Set<String> activeVehicleNumbers = new HashSet<>();

    public ParkingLot(int capacity) {
        this.capacity = capacity;
        for (int i = 1; i <= capacity; i++) {
            availableSlots.add("P" + i);
        }
    }

    public void parkVehicle(Vehicle vehicle) throws Exception {
        if (activeVehicleNumbers.contains(vehicle.getVehicleNumber())) {
            throw new Exception("Vehicle already parked.");
        }
        if (availableSlots.isEmpty()) {
            throw new ParkingLotFullException("No parking slots available.");
        }
        String slot = availableSlots.poll();
        activeVehicleNumbers.add(vehicle.getVehicleNumber());
        activeParkings.put(vehicle.getVehicleNumber(), new ParkingDetails(vehicle, slot));

        System.out.println("Vehicle added: " + vehicle.getVehicleNumber() + " | Slot: " + slot +
                " | Entry Time: " + formatTime(vehicle.getEntryTime()));
    }

    public void unparkVehicle(String vehicleNumber) throws VehicleNotFoundException {
        ParkingDetails details = activeParkings.get(vehicleNumber);
        if (details == null) throw new VehicleNotFoundException("Vehicle not found!");

        Vehicle vehicle = details.vehicle;
        LocalDateTime exitTime = LocalDateTime.now();
        Duration duration = Duration.between(vehicle.getEntryTime(), exitTime);
        double fee = vehicle.calculateFee(duration);

        System.out.println("Vehicle exited: " + vehicleNumber +
                " | Duration: " + formatDuration(duration) +
                " | Fee: ₹" + fee);

        availableSlots.add(details.slotNumber);
        activeParkings.remove(vehicleNumber);
        activeVehicleNumbers.remove(vehicleNumber);
    }

    public void showCurrentlyParkedVehicles() {
        activeParkings.values().forEach(pd -> {
            System.out.println(pd.vehicle.getVehicleNumber() + " - " + pd.vehicle.getClass().getSimpleName()
                    + " | Since: " + formatTime(pd.entryTime));
        });
    }

    public void generateAdminReport() {
        long electricCount = activeParkings.values().stream()
                .filter(pd -> pd.vehicle instanceof Electric)
                .count();

        long twoWheelerOver3Hrs = activeParkings.values().stream()
                .filter(pd -> pd.vehicle instanceof TwoWheeler)
                .filter(pd -> Duration.between(pd.entryTime, LocalDateTime.now()).toHours() > 3)
                .count();

        Map<String, Long> typeCount = activeParkings.values().stream()
                .collect(Collectors.groupingBy(pd -> pd.vehicle.getClass().getSimpleName(), Collectors.counting()));

        System.out.println("[Admin Report]");
        System.out.println("- Total Vehicles Parked: " + activeParkings.size());
        System.out.println("- Electric Vehicles: " + electricCount);
        System.out.println("- 2-Wheelers > 3 hours: " + twoWheelerOver3Hrs);
        typeCount.forEach((type, count) ->
                System.out.println("- " + type + ": " + count));
    }

    private String formatTime(LocalDateTime time) {
        return time.format(DateTimeFormatter.ofPattern("hh:mm a"));
    }

    private String formatDuration(Duration d) {
        long hrs = d.toHours();
        long mins = d.toMinutes() % 60;
        return hrs + " hour(s) " + mins + " mins";
    }
}
