package entity;

import entity.Person;
import org.springframework.stereotype.Service;

import javax.annotation.PostConstruct;
import java.util.ArrayList;
import java.util.List;

@Service
public class PersonService {
    private List<Person> people;

    @PostConstruct
    public void init() {
        people = new ArrayList<>();
        people.add(new Person("Jan", "Kowalski"));
        people.add(new Person("Anna", "Nowak"));
    }

    public List<Person> getPeople() {
        return new ArrayList<>(people);
    }

    public Person getPerson(int index) {
        if (index >= 0 && index < people.size()) {
            return people.get(index);
        }
        throw new IndexOutOfBoundsException("Invalid index: " + index);
    }

    public void addPerson(Person person) {
        people.add(person);
    }

    public void setPerson(int index, Person person) {
        if (index >= 0 && index < people.size()) {
            people.set(index, person);
        } else {
            throw new IndexOutOfBoundsException("Invalid index: " + index);
        }
    }

    public void removePerson(int index) {
        if (index >= 0 && index < people.size()) {
            people.remove(index);
        } else {
            throw new IndexOutOfBoundsException("Invalid index: " + index);
        }
    }
}