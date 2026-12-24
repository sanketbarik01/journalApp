package com.journal.journalApp.controller;

import com.journal.journalApp.api_response.WeatherResponse;
import com.journal.journalApp.entity.JournalEntry;
import com.journal.journalApp.entity.User;
import com.journal.journalApp.repository.UserRepository;
import com.journal.journalApp.service.JournalEntryService;
import com.journal.journalApp.service.UserService;
import com.journal.journalApp.service.WeatherService;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.tags.Tags;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/user")
@Tag(name = "User APIs",description = "Read update & delete user")
public class UserController {
    @Autowired
    private UserService userService;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private WeatherService weatherService;

    @PutMapping
    public ResponseEntity<?> updateUser(@RequestBody User user){

        Authentication authentication =  SecurityContextHolder.getContext().getAuthentication();
        String userName = authentication.getName();
        User userinDb = userService.findByUserName(userName);
        if(userinDb != null){
             userinDb.setUserName((user.getUserName()));
             userinDb.setPassword(user.getPassword());
             userService.saveNewUser(userinDb);
        }
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    @DeleteMapping
    public ResponseEntity<?> deleteUserById(){

        Authentication authentication =  SecurityContextHolder.getContext().getAuthentication();
        userRepository.deleteByUserName(authentication.getName());
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    @GetMapping
    public ResponseEntity<?> greeting(){

        Authentication authentication =  SecurityContextHolder.getContext().getAuthentication();
        WeatherResponse weatherResponse = weatherService.getWeather("Rourkela");
        String greeting = "";
        if(weatherResponse != null){
            greeting = " , Weather feels like " +weatherResponse.getCurrent().getFeelslike();
        }
        return new ResponseEntity<>( "Hi " + authentication.getName() + greeting ,HttpStatus.OK);

    }



}

