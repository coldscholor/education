package com.education.vo;

import lombok.Data;

@Data
public class UserProfileVO {
    
    private Long id;
    
    private String username;
    
    private String nickname;
    
    private String email;
    
    private String avatar;
    
    private String role;
}
