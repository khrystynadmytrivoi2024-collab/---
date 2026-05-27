package transport.model;

public enum WagonType {
    KUPE("Купе"), PLATSKART("Плацкарт"), LUX("Люкс"), BUSINESS("Бізнес");
    private final String name;
    WagonType(String name) { this.name = name; }
    @Override public String toString() { return name; }
}