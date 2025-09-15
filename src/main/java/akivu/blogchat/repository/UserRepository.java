package akivu.blogchat.repository;

import akivu.blogchat.entity.UserEntity;
import akivu.blogchat.payload.request.SingupRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends JpaRepository<UserEntity, Long> {
    UserEntity findByUsername(String username);
}
