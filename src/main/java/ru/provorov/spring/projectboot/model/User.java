package ru.provorov.spring.projectboot.model;


import jakarta.persistence.*;
import jakarta.validation.constraints.*;

@Entity
@Table(name = "users")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @Column(name = "name")
    @NotBlank(message = "Имя не может быть пустым!")
    @Size(min = 2, max = 25, message = "Имя должно быть в диапазоне от 2 до 25 букв!")
    private String name;

    @Column(name = "age")
    @NotNull(message = "Возраст обязателен!")
    @Min(value = 1, message = "Возраст должен быть больше 0!")
    private Integer age;

    @Column(name = "email")
    @NotBlank(message = "email не может быть пустым!")
    @Email(message = "email должен быть валидным!")
    private String email;

    public User() {
    }

    public User(String name, Integer age, String email) {
        this.name = name;
        this.age = age;
        this.email = email;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Integer getAge() {
        return age;
    }

    public void setAge(Integer age) {
        this.age = age;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}
