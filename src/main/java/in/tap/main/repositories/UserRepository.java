package in.tap.main.repositories;


import org.springframework.data.jpa.repository.JpaRepository;

import in.tap.main.entities.User;

public interface UserRepository extends JpaRepository<User, Integer>
{
	User findByEmail(String email);
}
