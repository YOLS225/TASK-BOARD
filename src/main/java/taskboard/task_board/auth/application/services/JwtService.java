package taskboard.task_board.auth.application.services;



import taskboard.task_board.auth.domain.User;
import java.util.Map;

public interface JwtService {

    public String generateToken(String username);
    public User extractUserFromToken(String token);
    public String generateTokenWithClaims(String username, Map<String, Object> extraClaims);
    public boolean validateToken(String token, String username) ;
    public String extractUsername(String token) ;

}
