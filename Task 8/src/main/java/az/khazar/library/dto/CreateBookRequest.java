package az.khazar.library.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

// What the user sends to the REST API. There is no id: the database creates it.
public record CreateBookRequest(

        @NotBlank(message = "Title is required")
        @Size(max = 200, message = "Title is too long")
        String title,

        @NotBlank(message = "Author is required")
        @Size(max = 255, message = "Author is too long")
        String author,

        // @Pattern ignores null, so @NotNull is needed too.
        @NotNull(message = "ISBN must have 13 digits")
        @Pattern(regexp = "\\d{13}", message = "ISBN must have 13 digits")
        String isbn,

        @Min(value = 1, message = "A book must have at least 1 page")
        int pages
) {
}
