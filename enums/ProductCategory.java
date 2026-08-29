package assignment2.enums;

/**
 * Enum defining all valid product categories in the sales system.
 * Using an enum instead of raw strings ensures:
 * - Compile-time checking of valid categories
 * - Type safety across the application
 * - Easy discovery and extension of product categories
 * - Compiler catches typos and invalid categories at compile time
 */
public enum ProductCategory {
    ELECTRONICS("Electronics"),
    CLOTHING("Clothing"),
    FURNITURE("Furniture"),
    FOOD("Food"),
    SPORTS("Sports");

    private final String displayName;

    ProductCategory(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }

    /**
     * Converts a string value to the corresponding ProductCategory enum.
     * Case-insensitive matching.
     *
     * @param value the string value to convert
     * @return the corresponding ProductCategory enum
     * @throws IllegalArgumentException if the value is not a valid category
     */
    public static ProductCategory fromString(String value) {
        if (value == null || value.trim().isEmpty()) {
            throw new IllegalArgumentException("ProductCategory value cannot be null or empty");
        }

        for (ProductCategory category : ProductCategory.values()) {
            if (category.name().equalsIgnoreCase(value.trim())) {
                return category;
            }
        }

        throw new IllegalArgumentException("Invalid product category: " + value + ". Valid categories are: ELECTRONICS, CLOTHING, FURNITURE, FOOD, SPORTS");
    }

    /**
     * Checks if a string is a valid product category name.
     *
     * @param value the string to validate
     * @return true if the value is a valid category, false otherwise
     */
    public static boolean isValid(String value) {
        if (value == null || value.trim().isEmpty()) {
            return false;
        }

        for (ProductCategory category : ProductCategory.values()) {
            if (category.name().equalsIgnoreCase(value.trim())) {
                return true;
            }
        }

        return false;
    }
}