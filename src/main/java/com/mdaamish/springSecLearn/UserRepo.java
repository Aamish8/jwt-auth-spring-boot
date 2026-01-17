package com.mdaamish.springSecLearn;
import org.springframework.data.jpa.repository.JpaRepository;
public interface UserRepo extends JpaRepository<Users,Integer> {
       Users findByUsername(String username);

}
