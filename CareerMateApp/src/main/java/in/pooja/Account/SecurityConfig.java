package in.pooja.Account;

import org.springframework.context.annotation.Bean;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.web.SecurityFilterChain;

@EnableWebSecurity
public class SecurityConfig {
	
	@Bean 
	public SecurityFilterChain filterChain(HttpSecurity http) throws Exception{
		http
		    .authorizeHttpRequests(auth -> auth
		    		.requestMatchers("/register", "/css/**", "/js/**").permitAll()
	                .anyRequest().authenticated()
		    	)
		    .formLogin(form ->form
		        .loginPage("/login-user") // my custom user-login page
		        .defaultSuccessUrl("/home", true) // Redirects to /home after successful login
                .permitAll()
		        );
		
		
		    // for future use logout
		    /*.logout(logout -> logout
	                .logoutUrl("/logout")
	                .logoutSuccessUrl("/login?logout")
	                .permitAll()
	            );
	            */
		return http.build();		
	}

}
