package com.qin.pictureprojectbackend.model.dto.user;

import lombok.Data;

import java.io.Serializable;

@Data
public class UserLoginRequset implements Serializable {
    private static final long serialVersionUID = 1L;
    /**
     * 用户账号
     */
    private String userAccount;
    /**
     * 用户密码
     */
    private String userPassword;
}
