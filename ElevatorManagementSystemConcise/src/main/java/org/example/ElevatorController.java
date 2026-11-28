package org.example;

import org.example.enums.ElevatorAssignStrategy;
import org.example.enums.ElevatorRequestDirection;
import org.example.interfaces.ElevatorAssignmentStrategy;

import java.util.List;
import java.util.Map;

public class ElevatorController {
    private final Map<ElevatorAssignStrategy, ElevatorAssignmentStrategy> strategies;
    private final List<Elevator> elevators;
    public ElevatorController(List<Elevator> elevators, Map<ElevatorAssignStrategy, ElevatorAssignmentStrategy> strategies){
        this.strategies = strategies;
        this.elevators = elevators;
    }

    public Elevator requestElevator(ElevatorRequestDirection elevatorRequestDirection, int requestFloor, ElevatorAssignStrategy strategy){
        Elevator elevator = strategies.get(strategy).assignElevator(elevators, elevatorRequestDirection, requestFloor);
        System.out.println("Elevator: " + elevator.getElevatorId() + "assigned to go to floor " + requestFloor);
        elevator.addRequest(requestFloor);
        return elevator;
    }

    public void selectFloor(Elevator elevator, int targetFloor){
        elevator.addRequest(targetFloor);
    }

    public void stepAll(){
        for(Elevator elevator: elevators){
            elevator.step();
        }
    }
}

