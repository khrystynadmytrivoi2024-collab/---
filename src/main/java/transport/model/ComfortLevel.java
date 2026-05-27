package transport.model;

public enum ComfortLevel {
    LOW("Низький"), MEDIUM("Середній"), HIGH("Високий"), LUXURY("Люкс");
    private final String name;
    ComfortLevel(String name) { this.name = name; }
    @Override public String toString() { return name; }
}