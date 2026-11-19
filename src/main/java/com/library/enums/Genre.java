package main.java.com.library.enums;

public enum Genre {
    ROMAN("ROMAN"),
    SCIENCE_FICTION("SCIENCE_FICTION"),
    HISTOIRE("HISTOIRE"),
    BIOGRAPHIE("BIOGRAPHIE"),
    POESIE("POESIE"),
    DOCUMENTAIRE("DOCUMENTAIRE");

    private final String description;

    Genre(String description) {
        this.description = description;
    }

    public String getDescription() {
        return description;
    }

}
