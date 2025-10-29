package com.example.demo.Controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.example.demo.model.Person;
import com.example.demo.repository.PersonRepository;

@RestController
@RequestMapping("/api")
public class PersonController {

    @Autowired
    private PersonRepository personRepository;

    @GetMapping("/personas")
    public List<Person> findAll() {
        return personRepository.findAll();
    }

    @GetMapping("/person/{name}")
    public List<Person> findByName(@PathVariable String name) {
        return personRepository.findByName(name);
    }

    @GetMapping("/person/{id}")
    public Person findById(@PathVariable long id) {
        return personRepository.findById(id).get();
    }

    @PostMapping("/person")
    public Person save(@RequestBody Person person) {
        return personRepository.save(person);
    }

    @PutMapping("/person/{id}")
    public Person update(@PathVariable long id, @RequestBody Person person) {
        return personRepository.save(person);
    }

    @DeleteMapping("/person/{id}")
    public void delete(@PathVariable long id) {
        personRepository.deleteById(id);
    }
}
