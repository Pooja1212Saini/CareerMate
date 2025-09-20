package in.pooja.Account;

import java.security.SecureRandom;
import java.util.Optional;

import org.springframework.stereotype.Service;

@Service
public class UserServiceImplement implements UserService{
	
	private final UserRepository userRepository ;
	
	//=====for generateRAndomPassword purpose============
	private static final String CHARACTERS = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";
    private static final int PASSWORD_LENGTH = 8;
    private SecureRandom random = new SecureRandom();
	//===================================================
	//Constructor Injection 
	 public UserServiceImplement(UserRepository userRepository) {
        this.userRepository = userRepository;
    }
	
	@Override  //method to create new user and save user details
	public UserAccount createUser(UserAccount user) {
		return userRepository.save(user);
		
	}
	
	
	@Override //method to login user or check by email or password
	public Optional<UserAccount> loginUser(String email, String password) {
		return userRepository.findByEmailAndPassword(email, password);
		
		}
	
//=================================================================
	@Override // method find by mobile number
	public Optional<UserAccount> findByMobileNumber(String mobileNumber) {
        return userRepository.findByMobileNumber(mobileNumber);
    }

	@Override //update password by mobile number
	public void updatePasswordByMobile(String mobileNumber, String newPassword) {
	 Optional<UserAccount> optionalUser = userRepository.findByMobileNumber(mobileNumber);
	 optionalUser.ifPresent(user->{
		 user.setPassword(newPassword);
		 userRepository.save(user);
	 });
		
	}
//==================================================================

	@Override
	public String generateRandomPassword() {
		
		StringBuilder sb = new StringBuilder(PASSWORD_LENGTH);
        for (int i = 0; i < PASSWORD_LENGTH; i++) {
            int randomIndex = random.nextInt(CHARACTERS.length());
            sb.append(CHARACTERS.charAt(randomIndex));
        }
        return sb.toString();
    }
	
}