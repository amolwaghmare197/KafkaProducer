package com.example.User_Service.Controller;

import com.example.User_Service.Entity.User_Det;
import com.example.User_Service.Model.BookModel;
import com.example.User_Service.Model.RatingModal;
import com.example.User_Service.Model.UserModal;
import com.example.User_Service.Service.UserService;
import com.example.User_Service.Service.events;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.apache.coyote.Response;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.slf4j.spi.LoggerFactoryBinder;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/user")
public class UserController{

    @Autowired
    private UserService user;

    @Autowired
    private events ev;

    private final static Logger log = LoggerFactory.getLogger(UserController.class);

    @GetMapping("getById/{id}")
    @Operation(summary = "getUser By id")
    public ResponseEntity<User_Det> getById(@PathVariable int id){
        return ResponseEntity
                .ok(user.getById(id));
    }

    @PostMapping("/save")
    @Operation(summary = "save a new user")
    public ResponseEntity<User_Det> save(@RequestBody UserModal um){
        return ResponseEntity.ok(user.save(um));
    }

    @GetMapping("/getAll")
    @Operation(summary = "get All user")
    public ResponseEntity<List<User_Det>> getAll(){

        System.out.println(user.getAll());
        log.info(user.getAll().toString());
        return ResponseEntity.ok(user.getAll());
    }

    @GetMapping("test")
    public UserModal test(){
        ev.sendEvent(new BookModel(null,"titleTest" , "AutherTest" , "genre test" , "isbn test", null,null,null,null));
        return user.test();
        //return null;
    }
}
