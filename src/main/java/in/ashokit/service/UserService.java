package in.ashokit.service;

import in.ashokit.model.User;
import in.ashokit.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    @Autowired
    UserRepository userRepository;

    public User register(User user){
        return userRepository.save(user);
    }

    public User login(String email, String password){
        User userFromDb = userRepository.findByEmail(email);
        if(userFromDb != null && userFromDb.getPassword().equals(password)){
            return userFromDb;
        }
        else {
            return null;
        }
    }
}
