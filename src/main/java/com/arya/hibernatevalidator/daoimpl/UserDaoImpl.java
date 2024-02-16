package com.arya.hibernatevalidator.daoimpl;

import com.arya.hibernatevalidator.dao.UserDao;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

@Repository
@Transactional
public class UserDaoImpl implements UserDao {

    @Override
    public boolean isEmailUnique(String email) {
        return false;
    }
}
