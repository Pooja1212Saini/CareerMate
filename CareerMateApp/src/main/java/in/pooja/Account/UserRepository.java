package in.pooja.Account;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<UserAccount, Long>{
	
	
	// method to find user by email
	Optional<UserAccount> findByEmail(String mail);
	
	
	//method to find by mobile number
	Optional<UserAccount> findByMobileNumber(String mobileNumber);


	//method to find user by email and password for login
	Optional<UserAccount> findByEmailAndPassword(String email, String password);
}
