package org.example;

import org.example.enums.ElevatorDirection;

import java.util.*;

public class Elevator {
    private final String elevatorId;
    private int currentFloor;
    private ElevatorDirection elevatorDirection;

    private final TreeSet<Integer> upRequests;
    private final TreeSet<Integer> downRequests;

    public Elevator(){
        this.elevatorId = UUID.randomUUID().toString();
        this.currentFloor = 0;
        this.elevatorDirection = ElevatorDirection.IDLE;
        this.upRequests = new TreeSet<>();
        this.downRequests = new TreeSet<>(Comparator.reverseOrder());
    }

    public ElevatorDirection getElevatorDirection(){
        return this.elevatorDirection;
    }

    public int getCurrentFloor(){
        return this.currentFloor;
    }

    public String getElevatorId(){
        return elevatorId;
    }

    public void addRequest(int targetFloor){
        if(currentFloor == targetFloor){
            System.out.println("Elevator is already at the requested floor!");
//            return; you should not return here. if you return then elevator will not come to IDLE state even though its IDLE
        }

        if(targetFloor > currentFloor){
            upRequests.add(targetFloor);
        }else{
            downRequests.add(targetFloor);
        }

        if (elevatorDirection == ElevatorDirection.IDLE){
            elevatorDirection = (targetFloor > currentFloor) ? ElevatorDirection.UP : ElevatorDirection.DOWN;
        }
    }

    public void step(){
        //imitate the transitions a lift will make

        if(elevatorDirection == ElevatorDirection.UP){
            currentFloor++;
            System.out.println("Elevator" + elevatorId + "moving UP to floor" + currentFloor);

            if(upRequests.remove(currentFloor)) { //served this request
                System.out.println("Elevator " + elevatorId + " has opened at floor" + currentFloor);
            }

            if(upRequests.isEmpty()){
                elevatorDirection = downRequests.isEmpty() ? ElevatorDirection.IDLE : ElevatorDirection.DOWN;
            }
        }else if(elevatorDirection == ElevatorDirection.DOWN){
            currentFloor--;
            System.out.println("Elevator" + elevatorId + "moving Down to floor" + currentFloor);

            if(downRequests.remove(currentFloor)){
                System.out.println("Elevator " + elevatorId + " has opened at floor" + currentFloor);
            }
            if(downRequests.isEmpty()){
                elevatorDirection = upRequests.isEmpty() ? ElevatorDirection.IDLE : ElevatorDirection.UP;
            }
        }
    }
}
