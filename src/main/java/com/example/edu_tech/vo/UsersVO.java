package com.example.edu_tech.vo;
import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.*;
import java.time.LocalDateTime;
import java.util.Set;

@Builder
@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
//@JsonInclude(JsonInclude.Include.NON_NULL)

@JsonInclude(JsonInclude.Include.NON_NULL)
public class UsersVO {

    private Long userId;
    private String userName;
    private String password;
    private String email;
    private String gender;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private Set<UserRolesVO>userRolesVOS;

}
