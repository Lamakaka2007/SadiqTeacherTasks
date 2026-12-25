package az.khazar.library.controller;

import az.khazar.library.dto.BookForm;
import az.khazar.library.exception.DuplicateIsbnException;
import az.khazar.library.service.BookService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

// Web pages: the methods return the name of a file in templates/.
@Controller
@RequestMapping("/books")
public class BookPageController {

    private final BookService bookService;

    public BookPageController(BookService bookService) {
        this.bookService = bookService;
    }

    @GetMapping
    public String list(Model model) {
        model.addAttribute("pageTitle", "Our Books");
        model.addAttribute("books", bookService.findAllDetails());
        return "books";
    }

    @GetMapping("/{id}")
    public String details(@PathVariable Long id, Model model) {
        model.addAttribute("book", bookService.findDetailsById(id));
        return "book-details";
    }

    @GetMapping("/new")
    public String showForm(Model model) {
        model.addAttribute("book", new BookForm());
        return "book-form";
    }

    // BindingResult must stand right after the form: it holds the errors of that form.
    @PostMapping
    public String save(@Valid @ModelAttribute("book") BookForm form,
                       BindingResult result,
                       RedirectAttributes ra) {
        if (result.hasErrors()) {
            return "book-form";
        }

        try {
            bookService.create(form.toRequest());
        } catch (DuplicateIsbnException ex) {
            // Show this error under the ISBN field, like the other errors.
            result.rejectValue("isbn", "duplicate", ex.getMessage());
            return "book-form";
        }

        // A flash attribute lives for one redirect, so the message appears only once.
        ra.addFlashAttribute("message", "The book was saved.");
        return "redirect:/books";
    }
}
