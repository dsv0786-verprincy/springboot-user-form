package com.csf.BOOTProject_2.repository;

import com.csf.BOOTProject_2.entity.UserData;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserDataRepository extends JpaRepository<UserData ,Long> {


}
