package com.csf.BOOTProject_2.service;

import com.csf.BOOTProject_2.entity.UserData;
import com.csf.BOOTProject_2.repository.UserDataRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserDataService {
    @Autowired
    private UserDataRepository userDataRepository;

    public UserData saveUserData(UserData userData){
        return userDataRepository.save(userData);
    }
}
