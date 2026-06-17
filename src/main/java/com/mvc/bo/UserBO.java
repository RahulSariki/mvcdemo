package com.mvc.bo;

import com.mvc.dao.UserDAO;
import com.mvc.exceptions.EmailIdAlreadyExistException;
import com.mvc.exceptions.RegistrationException;
import com.mvc.model.User;

public class UserBO {
	private UserDAO userDao;
	public UserBO() {
		userDao=new UserDAO();
	}
	public boolean registerUser(User user) throws EmailIdAlreadyExistException,RegistrationException {
		boolean success=false;
		if(userDao.isEmailExist(user)) {
			throw new EmailIdAlreadyExistException("Email is already Exist");
		}
		return userDao.registerUser(user);
		
	}
}
