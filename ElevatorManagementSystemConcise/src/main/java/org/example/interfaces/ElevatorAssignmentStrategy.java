package org.example.interfaces;

import org.example.Elevator;
import org.example.enums.ElevatorAssignStrategy;
import org.example.enums.ElevatorRequestDirection;

import java.util.List;

public interface ElevatorAssignmentStrategy {
    Elevator assignElevator(List<Elevator> elevators, ElevatorRequestDirection requestDirection, int requestFloor);
}
