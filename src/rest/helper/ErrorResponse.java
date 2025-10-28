package rest.helper;

public class ErrorResponse {
    private String errorId;          // Interne ID des Fehlers
    private String errorCode;        // Kurzbezeichnung des Fehlers
    private String message;
    private String errorTimestamp;   // Zeitpunkt des Fehlers (z.B. ISO 8601 Format)
    private String errorSummary;     // Kurze Zusammenfassung
    private String errorDetails;     // Detaillierte Beschreibung
    private int statusCode;          // HTTP-Statuscode

    // Konstruktor
    public ErrorResponse(String errorId, String errorCode, String errorTimestamp,
                       String errorSummary, String errorDetails, int statusCode) {
        this.errorId = errorId;
        this.errorCode = errorCode;
        this.errorTimestamp = errorTimestamp;
        this.errorSummary = errorSummary;
        this.errorDetails = errorDetails;
        this.statusCode = statusCode;
    }

    // Getter-Methoden
    public String getErrorId() {
        return errorId;
    }

    public String getErrorCode() {
        return errorCode;
    }
    
    public String getMessage() {
        return errorCode;
    }

    public String getErrorTimestamp() {
        return errorTimestamp;
    }

    public String getErrorSummary() {
        return errorSummary;
    }

    public String getErrorDetails() {
        return errorDetails;
    }

    public int getStatusCode() {
        return statusCode;
    }

    // Optional: toString() Methode für eine schöne Ausgabe
    @Override
    public String toString() {
        return "ErrorReport{" +
                "errorId='" + errorId + '\'' +
                ", errorCode='" + errorCode + '\'' +
                ", message='" + message + '\'' +
                ", errorTimestamp='" + errorTimestamp + '\'' +
                ", errorSummary='" + errorSummary + '\'' +
                ", errorDetails='" + errorDetails + '\'' +
                ", statusCode=" + statusCode +
                '}';
    }
}