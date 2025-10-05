package com.csf.BOOTProject_2.controller;

import com.csf.BOOTProject_2.entity.UserData;
import com.csf.BOOTProject_2.repository.UserDataRepository;
import com.csf.BOOTProject_2.service.UserDataService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("api")
@CrossOrigin(origins= "http://127.0.0.1:5500/")
public class UserDataController {
    @Autowired
    private UserDataService userDataService;

    @PostMapping("/saveData")

    public UserData saveData(@RequestBody UserData userData)
    {
        return userDataService.saveUserData(userData);
    }
}
