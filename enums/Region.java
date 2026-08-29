package assignment2.enums;

/**
 * Enum defining all valid region names in the sales system.
 * Using an enum instead of raw strings ensures:
 * - Compile-time checking of valid regions
 * - Type safety across the application
 * - Easy discovery of all valid regions
 * - Compiler catches typos and invalid regions at compile time
 */
public enum Region {
    NORTH("North"),
    SOUTH("South"),
    EAST("East"),
    WEST("West"),
    CENTRAL("Central");

    private final String displayName;

    Region(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }

    /**
     * Converts a string value to the corresponding Region enum.
     * Case-insensitive matching.
     *
     * @param value the string value to convert
     * @return the corresponding Region enum
     * @throws IllegalArgumentException if the value is not a valid region
     */
    public static Region fromString(String value) {
        if (value == null || value.trim().isEmpty()) {
            throw new IllegalArgumentException("Region value cannot be null or empty");
        }

        for (Region region : Region.values()) {
            if (region.name().equalsIgnoreCase(value.trim())) {
                return region;
            }
        }

        throw new IllegalArgumentException("Invalid region: " + value + ". Valid regions are: NORTH, SOUTH, EAST, WEST, CENTRAL");
    }

    /**
     * Checks if a string is a valid region name.
     *
     * @param value the string to validate
     * @return true if the value is a valid region, false otherwise
     */
    public static boolean isValid(String value) {
        if (value == null || value.trim().isEmpty()) {
            return false;
        }

        for (Region region : Region.values()) {
            if (region.name().equalsIgnoreCase(value.trim())) {
                return true;
            }
        }

        return false;
    }
}