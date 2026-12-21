package com.project.page.flow.controller;


import com.project.page.flow.dto.user.UserFetchResponseDTO;
import com.project.page.flow.dto.user.UserOperationResponseDTO;
import com.project.page.flow.dto.user.UserSaveRequestDTO;
import com.project.page.flow.dto.user.UserUpdateRequestDTO;
import com.project.page.flow.service.UserService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping( path = "/api/user")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService){
        this.userService = userService;
    }

    @PostMapping
    public ResponseEntity<UserOperationResponseDTO> saveUser(
            @Valid @RequestBody UserSaveRequestDTO dto){
        userService.saveUser(dto);

        UserOperationResponseDTO response = new UserOperationResponseDTO();
        response.setMessage("User saved successfully");

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PutMapping( value = "/{id}")
    public ResponseEntity<UserOperationResponseDTO> updateUser(
            @PathVariable Long id,
            @Valid @RequestBody UserUpdateRequestDTO dto){

        userService.updateUser(id, dto);

        UserOperationResponseDTO response = new UserOperationResponseDTO();
        response.setId(id);
        response.setMessage("User updated successfully");

        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @GetMapping( value = "/{id}")
    public ResponseEntity<UserFetchResponseDTO> findUser(
            @PathVariable Long id){
        UserFetchResponseDTO response = userService.findUser(id);

        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

}
