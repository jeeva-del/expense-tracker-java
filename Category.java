public enum Category {
    FOOD, TRAVEL, BILLS, SHOPPING, EDUCATION, OTHER;

    public static Category from(String s) {
        try { return valueOf(s.trim().toUpperCase()); }
        catch (Exception e) { return OTHER; }
    }
}
