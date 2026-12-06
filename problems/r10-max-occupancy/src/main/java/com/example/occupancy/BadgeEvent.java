package com.example.occupancy;

public record BadgeEvent(String employeeId, Type type, int minute) {

    public enum Type { IN, OUT }
}
