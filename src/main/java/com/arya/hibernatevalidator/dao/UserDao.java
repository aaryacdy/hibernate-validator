package com.arya.hibernatevalidator.dao;

public interface UserDao {

    boolean isEmailUnique(String email);
}
