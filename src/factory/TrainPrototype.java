package factory;

import model.entity.Train;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

/**
 * Prototype Pattern implementation for cloning train schedules.
 * Part of Factory layer - manages train prototypes.
 */
public class TrainPrototype {
    private Map<String, Train> trainPrototypes;

    public TrainPrototype() {
        trainPrototypes = new HashMap<>();
        initializePrototypes();
    }

    private void initializePrototypes() {
        Train rajdhani = new Train(
            "12301", 
            "Rajdhani Express", 
            "New Delhi", 
            "Mumbai",
            LocalDateTime.of(2026, 1, 21, 16, 30),
            LocalDateTime.of(2026, 1, 22, 8, 30),
            500
        );
        trainPrototypes.put("RAJDHANI", rajdhani);

        Train shatabdi = new Train(
            "12002",
            "Shatabdi Express",
            "Chennai",
            "Bangalore",
            LocalDateTime.of(2026, 1, 21, 6, 0),
            LocalDateTime.of(2026, 1, 21, 11, 0),
            400
        );
        trainPrototypes.put("SHATABDI", shatabdi);

        Train garibRath = new Train(
            "12909",
            "Garib Rath",
            "Delhi",
            "Kolkata",
            LocalDateTime.of(2026, 1, 21, 20, 0),
            LocalDateTime.of(2026, 1, 22, 14, 30),
            600
        );
        trainPrototypes.put("GARIBRATH", garibRath);
    }

    public Train getTrainSchedule(String prototypeKey, LocalDateTime departureTime, LocalDateTime arrivalTime) {
        Train prototype = trainPrototypes.get(prototypeKey.toUpperCase());
        if (prototype == null) {
            throw new IllegalArgumentException("Train prototype not found: " + prototypeKey);
        }

        Train clonedTrain = prototype.clone();
        clonedTrain.setDepartureTime(departureTime);
        clonedTrain.setArrivalTime(arrivalTime);
        
        return clonedTrain;
    }

    public Train getTrainSchedule(String prototypeKey) {
        Train prototype = trainPrototypes.get(prototypeKey.toUpperCase());
        if (prototype == null) {
            throw new IllegalArgumentException("Train prototype not found: " + prototypeKey);
        }
        return prototype.clone();
    }

    public void addPrototype(String key, Train train) {
        trainPrototypes.put(key.toUpperCase(), train);
    }

    public Map<String, Train> getAllPrototypes() {
        return new HashMap<>(trainPrototypes);
    }
}
