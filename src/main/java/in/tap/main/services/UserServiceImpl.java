package in.tap.main.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import in.tap.main.entities.User;
import in.tap.main.repositories.UserRepository;

@Service
public class UserServiceImpl implements UserService
{
	@Autowired
	private UserRepository userRepository;

	@Override
	public boolean registerUser(User user)
	{
		boolean status = false;

		try
		{
			userRepository.save(user);
			status = true;
		}
		catch (Exception e)
		{
			status = false;
		}

		return status;
	}
	@Override
	public User loginUser(String email, String password)
	{
		User validUser = userRepository.findByEmail(email);

		if(validUser != null && validUser.getPassword().equals(password))
		{
			return validUser;
		}
		else
		{
			return null;
		}
	}
}
