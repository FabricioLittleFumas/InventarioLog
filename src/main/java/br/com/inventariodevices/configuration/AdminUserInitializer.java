package br.com.inventariodevices.configuration;

import java.util.ArrayList;
import java.util.List;

import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import br.com.inventariodevices.model.User;
import br.com.inventariodevices.repository.UserRepository;

@Component
public class AdminUserInitializer implements ApplicationRunner {
	private static final String ADMIN_EMAIL = "admin@gmail.com";

	private final UserRepository userRepository;
	private final BCryptPasswordEncoder passwordEncoder;

	public AdminUserInitializer(UserRepository userRepository, BCryptPasswordEncoder passwordEncoder) {
		this.userRepository = userRepository;
		this.passwordEncoder = passwordEncoder;
	}

	@Override
	@Transactional
	public void run(ApplicationArguments args) {
		User admin = userRepository.findUserByEmail(ADMIN_EMAIL).orElseGet(User::new);
		admin.setName("admin");
		admin.setEmail(ADMIN_EMAIL);
		admin.setPassword(passwordEncoder.encode("admin"));
		admin.setRoles(new ArrayList<>(List.of("ADMIN", "USER")));
		admin.setApproved(true);
		userRepository.save(admin);
	}
}
