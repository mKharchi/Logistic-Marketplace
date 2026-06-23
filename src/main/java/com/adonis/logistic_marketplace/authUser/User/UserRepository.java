package com.adonis.logistic_marketplace.authUser;

import com.adonis.logistic_marketplace.authUser.User.User;
import jakarta.validation.constraints.NotBlank;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface UserRepository extends JpaRepository<User, UUID> {

    User findByPhoneNumber(@NotBlank(message = "phone number is mandatory") String phoneNumber);

}
