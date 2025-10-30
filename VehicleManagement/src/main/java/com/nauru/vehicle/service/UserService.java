package com.nauru.vehicle.service;

import java.util.List;

import com.nauru.vehicle.model.User;

public interface UserService {
	public User findUserByEmail(String email);
	public void saveUser(User user, String role);
	public List<User> getUsers();
	public User getUserbyId(Long id);
	public void deleteUser(Long id);
	public void updateUser(User user,String role);
	public void updatePassword(User user);
}
