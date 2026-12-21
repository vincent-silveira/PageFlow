package com.project.page.flow.mapper;

import com.project.page.flow.dto.user.UserFetchResponseDTO;
import com.project.page.flow.dto.user.UserSaveRequestDTO;
import com.project.page.flow.entity.User;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface UserMapper {

    User toSaveEntity(UserSaveRequestDTO dto);

    UserFetchResponseDTO toResponseDTO(User user);
}
