package com.example.boot1.service.impl;

import com.example.boot1.service.IUserInfo;

public class UserInfo implements IUserInfo {
    @Override
    public void setUserID(String userID) {

    }

    @Override
    public String getUserID() {
        return "";
    }

    @Override
    public void setPassword(String password) {

    }

    @Override
    public String getPassword() {
        return "";
    }

    @Override
    public void setUserName(String userName) {

    }

    @Override
    public String getUserName() {
        return "";
    }

    @Override
    public boolean changePassword(String oldPassword, String newPassword) {
        return false;
    }

    @Override
    public boolean deleteUser() {
        return false;
    }

    @Override
    public void mapUser() {

    }

    @Override
    public boolean addOrg(int orgID) {
        return false;
    }

    @Override
    public boolean addRole(int roleID) {
        return false;
    }
}
