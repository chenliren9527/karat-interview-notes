package com.example.access;

import java.util.HashMap;
import java.util.Map;

/**
 * Tracks whether an employee is currently inside the office.
 * IN is accepted only when the employee is outside; OUT only when inside.
 * Callers may invoke {@code enter}, {@code exit} and {@code isInside} concurrently.
 */
public class EntryExitTracker {

    private final Map<String, Boolean> inside;

    public EntryExitTracker() {
        this(new HashMap<>());
    }

    EntryExitTracker(Map<String, Boolean> inside) {
        this.inside = inside;
    }

    public synchronized boolean enter(String employeeId) {
        if (Boolean.TRUE.equals(inside.get(employeeId))) {
            return false;
        }
        inside.put(employeeId, true);
        return true;
    }

    public synchronized boolean exit(String employeeId) {
        if (!Boolean.TRUE.equals(inside.get(employeeId))) {
            return false;
        }
        inside.put(employeeId, false);
        return true;
    }

    public synchronized boolean isInside(String employeeId) {
        return Boolean.TRUE.equals(inside.get(employeeId));
    }
}
