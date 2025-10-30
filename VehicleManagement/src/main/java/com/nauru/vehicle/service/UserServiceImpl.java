package com.nauru.vehicle.service;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.nauru.vehicle.model.Role;
import com.nauru.vehicle.model.User;
import com.nauru.vehicle.repository.RoleRepository;
import com.nauru.vehicle.repository.UserRepository;

@Service("userService")
public class UserServiceImpl implements UserService{

	@Autowired
	private UserRepository userRepository;
	@Autowired
    private RoleRepository roleRepository;
    @Autowired
    private BCryptPasswordEncoder bCryptPasswordEncoder;
	
	@Override
	public User findUserByEmail(String email) {
		return userRepository.findByEmail(email);
	}

	@Override
	public void saveUser(User user, String role) {
		user.setPassword(bCryptPasswordEncoder.encode(user.getPassword()));
        //user.setActive(1);
        Role userRole = roleRepository.findByRole(role);
        user.setRoles(new HashSet<Role>(Arrays.asList(userRole)));System.out.println("USER role in dao Impl::"+userRole.getId());
		
//        user.setStatus("active");
        userRepository.save(user);
	}

	@Override
	public List<User> getUsers() {
		// TODO Auto-generated method stub
		return userRepository.findAll();
	}

	@Override
	public User getUserbyId(Long id) {
		// TODO Auto-generated method stub
		return userRepository.findOne(id);
	}

	@Override
	public void deleteUser(Long id) {
		// TODO Auto-generated method stub
		userRepository.delete(id);
	}

	@Override
	public void updateUser(User user,String role) {
		// TODO Auto-generated method stub
		Role userRole = roleRepository.findByRole(role);
		User userOld = userRepository.findById(user.getId());
		if(!user.getPassword().equals("")) {
			user.setPassword(bCryptPasswordEncoder.encode(user.getPassword()));	
			}
		else {
			user.setPassword(userOld.getPassword());
		}
		user.setRoles(new HashSet<Role>(Arrays.asList(userRole)));
		userRepository.saveAndFlush(user);
	}

	@Override
	public void updatePassword(User user) {
		
		userRepository.saveAndFlush(user);
	}
	

}
