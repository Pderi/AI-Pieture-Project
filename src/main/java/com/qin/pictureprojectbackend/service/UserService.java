package com.qin.pictureprojectbackend.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.qin.pictureprojectbackend.model.dto.user.UserQueryRequest;
import com.qin.pictureprojectbackend.model.vo.LoginUserVO;
import com.qin.pictureprojectbackend.model.entity.User;
import com.baomidou.mybatisplus.extension.service.IService;
import com.qin.pictureprojectbackend.model.vo.UserVO;

import javax.servlet.http.HttpServletRequest;
import java.util.List;

/**
* @author 86191
* @description 针对表【user(用户)】的数据库操作Service
* @createDate 2025-04-02 18:36:14
*/
public interface UserService extends IService<User> {
    /**
     * 加密密码
     * @param userPassword
     * @return
     */
   String getEncryptPassword(String userPassword);
    /**
     *
     */
    LoginUserVO getSafetyUser(User originUser);
    /**
     * 用户注册
     * @param userAccount
     * @param userPassword
     * @param checkPassword
     * @return
     */
    Long userRegister(String userAccount, String userPassword, String checkPassword);
    /**
     * 用户登录
     * @param userAccount
     * @param userPassword
     * @return
     */
    LoginUserVO userLogin(String userAccount, String userPassword, HttpServletRequest request);

    /**
     *获取当前登录状态
     * @param request
     * @return
     */
    User getLoginUser(HttpServletRequest request);
    LoginUserVO getLoginSafetyUser(User originUser);

    /**
     * 用户注销
     * @param request
     * @return
     */
    Boolean userLogout(HttpServletRequest request);

 /**
  * 获取脱敏后的用户
  * @param user
  * @return
  */
 public UserVO getUserVO(User user);

 /**
  * 获取用户列表
  * @param userList
  * @return
  */
 public List<UserVO> getUserVOList(List<User> userList);

 /**
  * 获取查询条件
  * @param userQueryRequest
  * @return
  */
 public QueryWrapper<User> getQueryWrapper(UserQueryRequest userQueryRequest);

 /**
  * 是否为管理员
  *
  * @param user
  * @return
  */
 boolean isAdmin(User user);

}
