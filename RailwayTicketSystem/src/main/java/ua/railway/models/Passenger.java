package ua.railway.models;

// Encapsulation: fields are private
public class Passenger {
    private String name;
    private String documentId;

    public Passenger(String name, String documentId) {
        this.name = name;
        this.documentId = documentId;
    }

    public String getName() {
        return name;
    }

    public String getDocumentId() {
        return documentId;
    }
}