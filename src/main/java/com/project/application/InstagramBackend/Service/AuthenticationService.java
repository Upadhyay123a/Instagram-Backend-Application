package com.project.application.InstagramBackend.Service;

import com.project.application.InstagramBackend.Model.AuthenticationToken;
import com.project.application.InstagramBackend.Model.User;
import com.project.application.InstagramBackend.Repository.IAuthenticationRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AuthenticationService {

    @Autowired
    IAuthenticationRepo authenticationRepo;

    public boolean authenticate(String email, String token) {
        if(email == null || token == null) {
            return false;
        }

        AuthenticationToken authToken = findFirstByTokenValue(token);

        if(authToken == null) {
            return false;
        }

        String expectedEmail = authToken.getUser().getUserEmail();

        return expectedEmail.equals(email);
    }

    public boolean authenticateAdmin(String email, String token) {
        if(!authenticate(email, token)) {
            return false;
        }

        AuthenticationToken authToken = findFirstByTokenValue(token);
        return authToken.getUser().getRole() == User.Role.ADMIN;
    }

    public void saveAuthToken(AuthenticationToken authToken)
    {
        authenticationRepo.save(authToken);
    }

    public AuthenticationToken findFirstByUser(User user) {
        return authenticationRepo.findFirstByUser(user);
    }

    public AuthenticationToken findFirstByTokenValue(String token) {
        return authenticationRepo.findFirstByTokenValue(token);
    }

    public void removeToken(AuthenticationToken token) {
        authenticationRepo.delete(token);
    }
}