package in.pooja.Account;

import java.security.SecureRandom;
import java.util.Optional;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import lombok.RequiredArgsConstructor;

@Controller
@RequiredArgsConstructor
public class UserController {
	
	private final UserService userService;
	
	
	
	//Show Login Page
	@GetMapping("/login-user")
	public String showLoginPage() {
		return "login"; // renders login.html
	}
	
	//Login Post Request
	@PostMapping("/login-user")
	public String loginUser(@RequestParam String email,
			                @RequestParam String password,
			                Model model) {
		 
		Optional<UserAccount> user = userService.loginUser(email, password);
		
		if(user.isPresent()) {
			return "redirect:/home"; // login success
		}
		else {
			model.addAttribute("error","Invalid email or password");
		    return "login";
	         }
		}

//========================================================================	
    //show Account Creation Page
    @GetMapping("/create")
    public String showCreatePage(Model model) {
    	model.addAttribute("user", new UserAccount()); 
    	return "create"; //render create.html
    }


     
   //Create Post Request
    @PostMapping("/create")
    public String createUser(@ModelAttribute("user") UserAccount user, RedirectAttributes redirectAttributes) {
        userService.createUser(user);
        redirectAttributes.addFlashAttribute("message", "Account Created. Please login");
        return "redirect:/login-user";
    }

//==========================================================   
   //Forgot Password page
   @GetMapping("/forgot-password")
   public String showForgotPasswordPage() {
	   return "forgot-password";  //page to enter mobile number
   }
   
   
   
   //Handle Forgot Password by mobile number
   @PostMapping("/forgot-password")
   public String processForgotPadssword(@RequestParam String mobileNumber, Model model) {
	   Optional<UserAccount> userOpt = userService.findByMobileNumber(mobileNumber);
	   
	   if(userOpt.isPresent()) {
		   
		   //Generate a new temporary password
		   String newPassword = generateRandomPassword();
		   
		   //update your password
		   userService.updatePasswordByMobile(userOpt.get().getEmail(), newPassword);
		   
		   //show the new password on screen temporarily
		   model.addAttribute("message", "Your new password is" + newPassword);
	   }
	   else {
		   model.addAttribute("error", "Mobile number is incorrect.");
	   }
	   return "forgot-password";
   }


   
//===========================================================
   // Utility method to generate a random password
   private String generateRandomPassword() {
       int length = 8;
       String chars = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";
       SecureRandom random = new SecureRandom();
       StringBuilder sb = new StringBuilder();

       for (int i = 0; i < length; i++) {
           sb.append(chars.charAt(random.nextInt(chars.length())));
       }

       return sb.toString();
   }
 //============================================================
   
   //Show Reset Password Page
   @GetMapping("/reset-password")
   public String showResetPasswordPage(@RequestParam String email, Model model) {
	   model.addAttribute(email,"email");
	   return "reset-password";
   }
   

   
 
   //==================================================================  
   // this page is about after login when user will enter to the home page of CareerMateApp
   //Home Page (after Login) 
   @GetMapping("/home")
   public String homePage() {
	   return "home";
   }
   
}   




