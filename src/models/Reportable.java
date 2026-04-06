package models;

public interface Reportable {
    default String generateReport() {
        return this.toString();
    }
}
