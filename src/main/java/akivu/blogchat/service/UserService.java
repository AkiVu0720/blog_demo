package akivu.blogchat.service;

import akivu.blogchat.entity.UserEntity;
import akivu.blogchat.payload.request.SingupRequest;
import org.springframework.stereotype.Service;

public interface UserService {
UserEntity findByUsername(String username);
boolean addUser(SingupRequest user);
}
