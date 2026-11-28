package org.example;

import org.example.enums.ElevatorAssignStrategy;
import org.example.enums.ElevatorRequestDirection;
import org.example.interfaces.ElevatorAssignmentStrategy;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ElevatorManagementSystem {
    public static void main(String[] args) {

        System.out.println("Hello world Elevator Management System!");
        List<Elevator> elevatorList = new ArrayList<>();
        for(int i=0; i<4; i++){
            elevatorList.add(new Elevator());
        }
        Map<ElevatorAssignStrategy, ElevatorAssignmentStrategy> strategies = new HashMap<>();
        strategies.put(ElevatorAssignStrategy.NEAREST_APPROACHING_ELEVATOR, new NearestApproachingElevatorStrategy());

        //users should be able to request elevators
        ElevatorController elevatorController = new ElevatorController(elevatorList, strategies);
        Elevator elevator = elevatorController.requestElevator(ElevatorRequestDirection.UP, 4, ElevatorAssignStrategy.NEAREST_APPROACHING_ELEVATOR);


        //once the user enters the elevator, they can put the floor they want to go
        int targetFloor = 8;
        elevatorController.selectFloor(elevator, targetFloor);

        for(int tick = 0; tick < 40; tick++) {
            elevatorController.stepAll();

            if(tick == 2){
                elevatorController.requestElevator(ElevatorRequestDirection.DOWN, 2, ElevatorAssignStrategy.NEAREST_APPROACHING_ELEVATOR);
            }
            if(tick == 3){
                elevatorController.requestElevator(ElevatorRequestDirection.DOWN, 6, ElevatorAssignStrategy.NEAREST_APPROACHING_ELEVATOR);
            }
        }

        for(Elevator elevator1: elevatorList){
            System.out.println("elevator: " + elevator1.getElevatorId() + "at floor: " + elevator1.getCurrentFloor());
        }
    }
}