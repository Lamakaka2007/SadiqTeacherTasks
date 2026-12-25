package az.khazar.library.controller;

import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ModelAttribute;

// Data that every page needs: ${siteName} works in all templates.
@ControllerAdvice
public class CommonData {

    @ModelAttribute("siteName")
    public String siteName() {
        return "Khazar Library";
    }
}
