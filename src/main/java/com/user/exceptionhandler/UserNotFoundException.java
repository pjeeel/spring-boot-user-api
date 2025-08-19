package com.user.exceptionhandler;


public class UserNotFoundException extends RuntimeException {
public UserNotFoundException (Long id) {
	super("User not found with Id" + id);
}
}
