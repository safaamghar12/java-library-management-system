package main.java.com.library.enums;

public enum Genre {
    ROMAN("description ROMAN"),
    SCIENCE_FICTION("description SCIENCE_FICTION"),
    HISTOIRE("description HISTOIRE"),
    BIOGRAPHIE("description BIOGRAPHIE"),
    POESIE("description POESIE"),
    DOCUMENTAIRE("description DOCUMENTAIRE");

    private final String description;

    Genre(String description) {
        this.description = description;
    }

    public String getDescription() {
        return description;
    }

}
