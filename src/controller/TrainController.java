package controller;

import model.entity.Train;
import factory.TrainPrototype;
import view.IView;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * Train Controller - handles train search and availability operations.
 * Part of Controller layer - orchestrates train business logic.
 * Demonstrates Single Responsibility Principle (SRP).
 */
public class TrainController {
    private IView view;
    private TrainPrototype trainPrototype;

    public TrainController(IView view) {
        this.view = view;
        this.trainPrototype = new TrainPrototype();
    }

    public List<Train> searchTrains(String source, String destination, LocalDateTime date) {
        List<Train> availableTrains = new ArrayList<>();

        Map<String, Train> prototypes = trainPrototype.getAllPrototypes();

        for (Train train : prototypes.values()) {
            if (matchesRoute(train, source, destination)) {
                Train scheduledTrain = train.clone();
                
                scheduledTrain.setDepartureTime(
                    LocalDateTime.of(date.toLocalDate(), train.getDepartureTime().toLocalTime())
                );
                scheduledTrain.setArrivalTime(
                    LocalDateTime.of(date.toLocalDate(), train.getArrivalTime().toLocalTime())
                );

                availableTrains.add(scheduledTrain);
            }
        }

        if (availableTrains.isEmpty()) {
            view.displayMessage("No trains found for the given route.");
        } else {
            view.displayList("Available Trains", availableTrains);
        }

        return availableTrains;
    }

    private boolean matchesRoute(Train train, String source, String destination) {
        return train.getSource().equalsIgnoreCase(source) && 
               train.getDestination().equalsIgnoreCase(destination);
    }

    public Train getTrainByNumber(String trainNumber) {
        Map<String, Train> prototypes = trainPrototype.getAllPrototypes();
        
        for (Train train : prototypes.values()) {
            if (train.getTrainNumber().equals(trainNumber)) {
                return train.clone();
            }
        }
        
        view.displayError("Train not found: " + trainNumber);
        return null;
    }

    public boolean checkAvailability(Train train, int requiredSeats) {
        if (train == null) {
            view.displayError("Invalid train.");
            return false;
        }

        boolean available = train.getAvailableSeats() >= requiredSeats;
        
        if (available) {
            view.displayMessage("Seats available: " + train.getAvailableSeats());
        } else {
            view.displayError("Only " + train.getAvailableSeats() + " seats available. " +
                             "You requested " + requiredSeats + " seats.");
        }

        return available;
    }

    public List<Train> getAllTrains() {
        List<Train> trains = new ArrayList<>();
        Map<String, Train> prototypes = trainPrototype.getAllPrototypes();
        
        for (Train train : prototypes.values()) {
            trains.add(train.clone());
        }

        return trains;
    }

    public TrainPrototype getTrainPrototype() {
        return trainPrototype;
    }
}
