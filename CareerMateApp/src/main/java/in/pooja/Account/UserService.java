package in.pooja.Account;

import java.util.Optional;

public interface UserService {
	
	UserAccount createUser(UserAccount user);
	Optional<UserAccount> loginUser (String email, String password);
	Optional<UserAccount> findByMobileNumber(String mobileNumber);
	//void updatePassword(String email, String password);

	// New method for mobile-based reset
	void updatePasswordByMobile(String mobileNumber, String newPassword);
    String generateRandomPassword(); // <- Added for OTP or password generation


}
