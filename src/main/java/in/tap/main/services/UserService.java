package in.tap.main.services;



import in.tap.main.entities.User;

public interface UserService
{
	public boolean registerUser(User user);
	public User loginUser(String email , String password);
}
