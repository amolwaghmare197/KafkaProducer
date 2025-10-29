package com.example.User_Service.Service;

import com.example.User_Service.Entity.User_Det;
import com.example.User_Service.Model.BookModel;
import com.example.User_Service.Model.RatingModal;
import com.example.User_Service.Model.UserModal;
import com.example.User_Service.Repository.UserRepo;
import com.netflix.discovery.converters.Auto;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;


@Service
public class UserService {

    @Autowired
    private UserRepo urepo;

    @Autowired
    private RestTemplate rt;

    private static final Logger log = LoggerFactory.getLogger(UserService.class);


    public User_Det save(UserModal um){

        User_Det ur = new User_Det();
        ur.setId(null);
        ur.setEmail(um.getEmail());
        ur.setEnabled(um.isEnabled());
        ur.setPassword(um.getPassword());
        ur.setEmail(um.getEmail());
        return urepo.save(ur);


//        List<User_Det> users = Arrays.asList(
//                new User_Det(null,"user01", "pass01", "user01@example.com", true),
//                new User_Det(null,"user02", "pass02", "user02@example.com", true),
//                new User_Det(null, "user03", "pass03", "user03@example.com", true),
//                new User_Det(null, "user04", "pass04", "user04@example.com", true),
//                new User_Det(null, "user05", "pass05", "user05@example.com", true),
//                new User_Det(null, "user06", "pass06", "user06@example.com", true),
//                new User_Det(null, "user07", "pass07", "user07@example.com", true),
//                new User_Det(null, "user08", "pass08", "user08@example.com", true),
//                new User_Det(null, "user09", "pass09", "user09@example.com", true),
//                new User_Det(null, "user10", "pass10", "user10@example.com", true),
//                new User_Det(null, "user11", "pass11", "user11@example.com", true),
//                new User_Det(null, "user12", "pass12", "user12@example.com", true),
//                new User_Det(null, "user13", "pass13", "user13@example.com", true),
//                new User_Det(null, "user14", "pass14", "user14@example.com", true),
//                new User_Det(null, "user15", "pass15", "user15@example.com", true),
//                new User_Det(null, "user16", "pass16", "user16@example.com", true),
//                new User_Det(null, "user17", "pass17", "user17@example.com", true),
//                new User_Det(null, "user18", "pass18", "user18@example.com", true),
//                new User_Det(null, "user19", "pass19", "user19@example.com", true),
//                new User_Det(null, "user20", "pass20", "user20@example.com", true),
//                new User_Det(null, "user21", "pass21", "user21@example.com", true),
//                new User_Det(null, "user22", "pass22", "user22@example.com", true),
//                new User_Det(null, "user23", "pass23", "user23@example.com", true),
//                new User_Det(null, "user24", "pass24", "user24@example.com", true),
//                new User_Det(null, "user25", "pass25", "user25@example.com", true),
//                new User_Det(null, "user26", "pass26", "user26@example.com", true),
//                new User_Det(null, "user27", "pass27", "user27@example.com", true),
//                new User_Det(null, "user28", "pass28", "user28@example.com", true),
//                new User_Det(null, "user29", "pass29", "user29@example.com", true),
//                new User_Det(null, "user30", "pass30", "user30@example.com", true)
//        );
//
//        for(User_Det u1:users){
//            urepo.save(u1);
//        }
//        return null;
//        urepo.save(u1);
    }

    public User_Det getById(int id){
        return urepo.findById((long) id).orElse(new User_Det());
    }

    public void delete(int id){
        urepo.deleteById((long) id);
    }

    public List<User_Det> getAll(){
        return urepo.findAll();
    }

    public UserModal test(){

        User_Det u1 = urepo.findById((long) 1).orElse(new User_Det());

        ArrayList<BookModel> bms= rt.getForObject("http://localhost:8083/book-rating/getByUserId/1", ArrayList.class);

        List<RatingModal> rms= rt.getForObject("http://localhost:8082/book/getByUserId/1", ArrayList.class);
        log.info(String.valueOf(bms));

        UserModal um1= new UserModal(u1.getId(), u1.getUsername(),u1.getPassword(),u1.getEmail(),u1.isEnabled(),bms,rms);
        return um1;
    }
}
