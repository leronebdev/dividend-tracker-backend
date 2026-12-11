package com.serverside.dt.enums;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Event enum for tracking dividend-related events.
 * Supports case-insensitive lookup by event name string.
 */
public enum EventType {
    DIVIDEND_ADDED(1, "DIVIDEND_ADDED"),
    DIVIDEND_UPDATED(2, "DIVIDEND_UPDATED"),
    DIVIDEND_DELETED(3, "DIVIDEND_DELETED");

    private final int id;
    private final String eventName;

    EventType(int id, String eventName) {
        this.id = id;
        this.eventName = eventName;
    }

    /**
     * Gets the numeric ID for this event.
     * @return the event ID (e.g., 1 for DIVIDEND_ADDED)
     */
    public int getId() {
        return id;
    }

    /**
     * Gets the string name of this event.
     * @return the event name (e.g., "DIVIDEND_ADDED")
     */
    public String getEventName() {
        return eventName;
    }

    @Override
    public String toString() {
        return eventName;
    }

    /**
     * Gets an event by its event name string.
     * Case-insensitive lookup - matches any case variation.
     * 
     * @param eventName the event name to look up (e.g., "DIVIDEND_ADDED", "dividend_added")
     * @return the matching Event enum, or null if not found
     */
    public static EventType fromEventName(String eventName) {
        for (EventType event : values()) {
            if (event.eventName.equalsIgnoreCase(eventName)) {
                return event;
            }
        }
        return null;
    }

    /**
     * Gets an event by its event name string, or throws if not found.
     * 
     * @param eventName the event name to look up
     * @return the matching Event enum
     * @throws IllegalArgumentException if no matching event name exists
     */
    public static EventType fromEventNameOrThrow(String eventName) {
        EventType result = fromEventName(eventName);
        if (result == null) {
            throw new IllegalArgumentException(
                "No Event with name '" + eventName + 
                "' exists. Valid events: " + getAllEventNamesFormatted());
        }
        return result;
    }

    /**
     * Returns all available event names as a List of Strings (immutable).
     * Sorted alphabetically for consistency.
     * 
     * @return immutable list of all event names
     */
    public static List<String> getAllEventNames() {
        return Arrays.stream(values())
            .map(EventType::getEventName)
            .sorted()
            .collect(Collectors.toUnmodifiableList());
    }

    /**
     * Returns a comma-separated string of all available event names for error messages.
     * 
     * @return formatted string like "'DIVIDEND_ADDED', 'DIVIDEND_UPDATED', ..."
     */
    public static String getAllEventNamesFormatted() {
        return Arrays.stream(values())
            .map(e -> "'" + e.getEventName() + "'")
            .sorted()
            .collect(Collectors.joining(", "));
    }

    /**
     * Returns all Event enum constants.
     * Use this when you need the actual enum objects, not just their names.
     * 
     * @return immutable array of all Event enum constants
     */
    public static EventType[] getAllEventEnums() {
        return Arrays.copyOf(values(), values().length); // defensive copy to prevent modification
    }

}