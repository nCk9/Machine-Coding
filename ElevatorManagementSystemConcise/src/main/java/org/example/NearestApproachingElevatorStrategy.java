package org.example;

import org.example.enums.ElevatorDirection;
import org.example.enums.ElevatorRequestDirection;
import org.example.interfaces.ElevatorAssignmentStrategy;

import java.util.List;

import static java.lang.Math.abs;

public class NearestApproachingElevatorStrategy implements ElevatorAssignmentStrategy {

    @Override
    public Elevator assignElevator(List<Elevator> elevators, ElevatorRequestDirection requestDirection, int requestFloor) {
        Elevator bestFit = null;
        int minDistance = Integer.MAX_VALUE;
        //for nearest approaching elevator, if some elevator is going more up than current floor, or
        //if some elevator is going more down than the current floor, then assign it,
        //also check if any elevator is idle, it can be a good candidate
        for(Elevator elevator: elevators){
            if(elevator.getElevatorDirection().toString().equals(requestDirection.toString())){
                if(ElevatorDirection.UP.toString().equals(requestDirection.toString()) && requestFloor >= elevator.getCurrentFloor()){
                    if(minDistance > abs(requestFloor - elevator.getCurrentFloor())){
                        minDistance = abs((requestFloor - elevator.getCurrentFloor()));
                        bestFit = elevator;
                    }
                }else if(ElevatorDirection.DOWN.toString().equals(requestDirection.toString()) && requestFloor <= elevator.getCurrentFloor()){
                    if(minDistance > abs(requestFloor - elevator.getCurrentFloor())){
                        minDistance = abs((requestFloor - elevator.getCurrentFloor()));
                        bestFit = elevator;
                    }
                }
            }

            if(elevator.getElevatorDirection().toString().equals(ElevatorDirection.IDLE.toString())){
                if(minDistance > abs(requestFloor - elevator.getCurrentFloor())){
                    minDistance = abs((requestFloor - elevator.getCurrentFloor()));
                    bestFit = elevator;
                }
            }
        }

        if(bestFit == null){
            for(Elevator elevator: elevators){ //assign the closest elevator irrespective of direction
                if(minDistance > abs((requestFloor - elevator.getCurrentFloor()))){
                    minDistance = abs((requestFloor - elevator.getCurrentFloor()));
                    bestFit = elevator;
                }
            }
        }
        return bestFit;
    }


}
