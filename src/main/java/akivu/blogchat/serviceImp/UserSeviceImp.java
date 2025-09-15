package akivu.blogchat.serviceImp;

import akivu.blogchat.entity.ERole;
import akivu.blogchat.entity.UserEntity;
import akivu.blogchat.payload.request.SingupRequest;
import akivu.blogchat.repository.UserRepository;
import akivu.blogchat.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserSeviceImp implements UserService {
    @Autowired
    private UserRepository userRepository;
    @Autowired
    private PasswordEncoder passwordEncoder;
    @Override
    public UserEntity findByUsername(String username) {
        return userRepository.findByUsername(username);
    }

    @Override
    public boolean addUser(SingupRequest user) {
        boolean result = false;
        try {
            UserEntity userEntity = new UserEntity();
            userEntity.setUsername(user.getUsername());
            userEntity.setPassword(passwordEncoder.encode(user.getPassword()));
            userEntity.setEmail(user.getEmail());
            userRepository.save(userEntity);
            result = true;
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        return result;
    }
}
