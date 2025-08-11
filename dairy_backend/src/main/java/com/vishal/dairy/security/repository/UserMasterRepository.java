package com.vishal.dairy.security.repository;

import com.vishal.dairy.security.model.UserMasterModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserMasterRepository extends JpaRepository<UserMasterModel,Integer> {
    Optional<UserMasterModel> findByUsername(String username);
}
