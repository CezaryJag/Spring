package controller;

import entity.Person;
import entity.PersonService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class PersonController {

    private final PersonService personService;

    @Autowired
    public PersonController(PersonService personService) {
        this.personService = personService;
    }

    @GetMapping("/people")
    public String getPeople(Model model) {
        model.addAttribute("people", personService.getPeople());
        return "people";
    }

    @GetMapping("/people/{index}")
    public String getPerson(@PathVariable int index, Model model) {
        try {
            model.addAttribute("person", personService.getPerson(index));
            return "person";
        } catch (IndexOutOfBoundsException e) {
            model.addAttribute("error", "Osoba o podanym indeksie nie istnieje.");
            return "error";
        }
    }

    @GetMapping("/people/add")
    public String showAddPersonForm(Model model) {
        model.addAttribute("person", new Person("", ""));
        return "add-person";
    }

    @PostMapping("/people/add")
    public String addPerson(Person person) {
        personService.addPerson(person);
        return "redirect:/people";
    }
}