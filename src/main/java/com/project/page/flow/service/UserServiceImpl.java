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

import java.util.Optional;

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

        if(userRepository
                .findIdByEmail(userDTO.getEmail())
                .isPresent()
        ) {
            throw new EmailAlreadyExistsException("User with this email already exists");
        }

        User user = userMapper.toSaveEntity(userDTO);

        userRepository.save(user);
    }

    @Override
    @Transactional
    public void updateUser(Long id, UserUpdateRequestDTO userDTO) {

        User fetchedUser = userRepository
                .findById(id)
                .orElseThrow(() -> new UserNotFoundException
                        ("User with id: " + id + " not found"));

        Optional<Long> fetchedUserId = userRepository
                .findIdByEmail(userDTO.getEmail());

        if(fetchedUserId.isPresent() && !fetchedUserId.get().equals(id)){
            throw new EmailAlreadyExistsException("User with this email already exists");
        }

        fetchedUser.setName(userDTO.getName());
        fetchedUser.setEmail(userDTO.getEmail());

        //userRepository.save(fetchedUser);
    }

    @Override
    @Transactional(readOnly = true)
    public UserFetchResponseDTO findUser(Long id) {

        User fetchedUser = userRepository
                .findById(id)
                .orElseThrow(() -> new UserNotFoundException
                        ("User with id: " + id + " not found"));

        return userMapper.toResponseDTO(fetchedUser);
    }
}
