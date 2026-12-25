package az.khazar.library.exception;

import java.util.Map;

// Every error has this JSON shape. fieldErrors is null when no field is wrong.
public record ErrorResponse(int status, String message, Map<String, String> fieldErrors) {
}
