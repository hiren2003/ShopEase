package com.example.ShopEase.User;

import com.example.ShopEase.User.UserModel;
import org.springframework.data.repository.CrudRepository;

public interface UserRepository extends CrudRepository<UserModel,Integer> {
public UserModel findByName(String name);
}
