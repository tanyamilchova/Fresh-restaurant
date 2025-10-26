package com.example.restaurant.model;


import com.example.restaurant.enums.UserRole;
import lombok.Getter;
import lombok.Setter;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.Objects;

@Getter
@Setter
@Document(collection = "users")
public class UserMongo {
    @Id
    private String id;
    private String firstName;
    private String lastName;
    private String email;
    private UserRole role;
    private String password;

    @Override
    public String toString() {
        return "UserMongo{" +
                "id='" + id + '\'' +
                ", firstName='" + firstName + '\'' +
                ", lastName='" + lastName + '\'' +
                ", email='" + email + '\'' +
                ", role=" + role +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof UserMongo userMongo)) return false;
        return Objects.equals(id, userMongo.id) && Objects.equals(firstName, userMongo.firstName) && Objects.equals(lastName, userMongo.lastName) && Objects.equals(email, userMongo.email) && role == userMongo.role;
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, firstName, lastName, email, role);
    }
}
