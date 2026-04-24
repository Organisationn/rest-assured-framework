package utils;
import pojo.User;
public class TestDataBuilder {
	//Factory methods which will create and return object of the User class
	public static User createUser() {
		return new User("Manorama","QA Engineer");
	}
	public static User updateUser() {
		return new User("Manorama","Senior QA Engineer");
	}
}
