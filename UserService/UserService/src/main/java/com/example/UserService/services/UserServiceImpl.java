package com.example.UserService.services;

import com.example.UserService.models.Token;
import com.example.UserService.models.User;
import com.example.UserService.repositories.TokenRepository;
import com.example.UserService.repositories.UserRepository;
import org.apache.commons.lang3.RandomStringUtils;
import org.springframework.security.crypto.bcrypt.BCrypt;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;


import java.util.Calendar;
import java.util.Date;
import java.util.Optional;
import java.util.Random;

@Service
public class UserServiceImpl implements UserService{

    private UserRepository userRepository;
    private BCryptPasswordEncoder bCryptPasswordEncoder;
    private TokenRepository tokenRepository;

    UserServiceImpl(
            UserRepository userRepository ,
            BCryptPasswordEncoder bCryptPasswordEncoder,
            TokenRepository tokenRepository
                    ){
        this.userRepository = userRepository;
        this.bCryptPasswordEncoder = bCryptPasswordEncoder;
        this.tokenRepository = tokenRepository;

    }

    @Override
    public User signup(String name, String email, String password) {
        Optional<User> userOptional = userRepository.findByEmail(email);
        if(userOptional.isPresent()){
            //TODO:throw an exception from here like UserAlreadyExists
            return null;
        }
        User user = new User();
        user.setName(name);
        user.setEmail(email);
        user.setHashedPassword(bCryptPasswordEncoder.encode(password));

        return userRepository.save(user);
    }

    @Override
    public Token login(String email, String password) {
        Optional<User> userOptional = userRepository.findByEmail(email);
        if(userOptional.isEmpty()){
            //TODO:Throw an exception user does not exist
            return null;
        }
        User user = userOptional.get();
        if(!bCryptPasswordEncoder
                .matches(password , user.getHashedPassword())){
            //  TODO:throw an exception that password is wrong
             return null;
        }
        Token token = createToken(user);

        return tokenRepository.save(token);
    }

    @Override
    public User validate(String tokenValue) {
        Optional<Token> tokenOptional = tokenRepository
                .findByValueAndDeletedAndExpiryAtGreaterThan(tokenValue,
                        false,
                        new Date());
        if(tokenOptional.isEmpty()){
            //TODO:throw an exception TokenInvalidException
            return null;
        }

        Token token = tokenOptional.get();

        return token.getUser();
    }

    @Override
    public void logout(String tokenValue) {
        Optional<Token> optionalToken = tokenRepository
                .findByValueAndDeleted(tokenValue, false);

        if (optionalToken.isEmpty()) {
            //Throw some exception
            return;
        }

        Token token = optionalToken.get();

        token.setDeleted(true);
        tokenRepository.save(token);

    }

    private Token createToken(User user){
        Token token = new Token();
        token.setUser(user);
       token.setValue(RandomStringUtils.randomAlphanumeric(128));


       Date today = new Date();
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(today);
        calendar.add(Calendar.DAY_OF_MONTH, 30);
        Date dateAfter30Days = calendar.getTime();

        token.setExpiryAt(dateAfter30Days);
        token.setDeleted(false);
        return token;
    }

}
