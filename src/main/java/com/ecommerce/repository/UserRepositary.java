package main.java.com.ecommerce.repository;
import java.util.Optional;
import org.springframework.data.Jpa.repository.JpaRepositary;
import com.ecommerce.entity.User;
public class UserRepositary extends JpaRepositary<User , Long>{

    public Optional<User> findByUserName(String username);
    public optional<User> findByEmail(String email);
    public boolean existsByUsername(String username);
    public boolean existsByEmail(String email);

    @Querry("SELECT * FROM User u WHERE u.username = ?1 OR u.emai? = ?2")
    Optional<User> findByUsernameOrEmail@param("username")String username,@param("email")String email);
    

}
 