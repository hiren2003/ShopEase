package com.example.ShopEase.User;

import com.example.ShopEase.User.UserModel;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public boolean addUser(UserModel userModel){
        userRepository.save(userModel);
        return true;
    }

    public boolean updateUser(UserModel userModel){
        userRepository.deleteById(userModel.getId());
        userRepository.save(userModel);
        return true;
    }
    public boolean deleteUser(int id){
        userRepository.deleteById(id);
        return true;
    }
}
