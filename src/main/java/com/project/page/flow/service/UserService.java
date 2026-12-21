package com.project.page.flow.service;

import com.project.page.flow.dto.user.UserFetchResponseDTO;
import com.project.page.flow.dto.user.UserSaveRequestDTO;
import com.project.page.flow.dto.user.UserUpdateRequestDTO;

public interface UserService {

    void saveUser(UserSaveRequestDTO userDTO);

    void updateUser(Long id, UserUpdateRequestDTO userDTO);

    UserFetchResponseDTO findUser(Long id);
}
