package com.project.page.flow.service;

import com.project.page.flow.exception.custom.EmailAlreadyExistsException;
import com.project.page.flow.exception.custom.UserNotFoundException;
import com.project.page.flow.dto.user.UserFetchResponseDTO;
import com.project.page.flow.dto.user.UserSaveRequestDTO;
import com.project.page.flow.dto.user.UserUpdateRequestDTO;
import com.project.page.flow.entity.User;
import com.project.page.flow.mapper.UserMapper;
import com.project.page.flow.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class UserServiceImpl implements UserService{

    private final UserRepository userRepository;
    private final UserMapper userMapper;

    public UserServiceImpl(UserRepository userRepository,
                           UserMapper userMapper){
        this.userRepository = userRepository;
        this.userMapper = userMapper;
    }


    @Override
    @Transactional
    public void saveUser(UserSaveRequestDTO userDTO) {

        boolean emailExists = userRepository.emailExists(userDTO.getEmail());

        if(emailExists)
            throw new EmailAlreadyExistsException("Email already exists");

        User user = userMapper.toSaveEntity(userDTO);
        userRepository.saveUser(user);
    }

    @Override
    @Transactional
    public void updateUser(Long id, UserUpdateRequestDTO userDTO) {
        User fetchedUser = userRepository.findUser(id);

        if(fetchedUser == null)
            throw new UserNotFoundException("User with id: " + id + " not found");

        fetchedUser.setName(userDTO.getName());
        fetchedUser.setEmail(userDTO.getEmail());
    }

    @Override
    @Transactional(readOnly = true)
    public UserFetchResponseDTO findUser(Long id) {
        User fetchedUser = userRepository.findUser(id);
        if(fetchedUser == null)
            throw new UserNotFoundException("User with id: " + id + " not found");
        return userMapper.toResponseDTO(fetchedUser);
    }
}
