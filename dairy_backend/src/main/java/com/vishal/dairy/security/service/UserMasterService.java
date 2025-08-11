package com.vishal.dairy.security.service;

import com.vishal.dairy.security.model.UserMasterModel;
import com.vishal.dairy.security.repository.UserMasterRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class UserMasterService implements UserDetailsService {

    @Autowired
    UserMasterRepository userRepo;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        UserMasterModel user=userRepo.findByUsername(username).orElseThrow(()->new UsernameNotFoundException("User not found"));
        return new User(user.getUsername(),user.getPassword(), List.of(new SimpleGrantedAuthority(user.getRoleId().toString())));
    }
}
