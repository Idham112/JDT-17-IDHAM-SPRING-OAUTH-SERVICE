package com.jdt17.oauth.service.service.module;

import com.jdt17.oauth.service.components.runtime.exception.CoreThrowHandler;
import com.jdt17.oauth.service.data.module.UserDTO;
import com.jdt17.oauth.service.data.repository.UserRepository;
import com.jdt17.oauth.service.data.request.OauthRegisterRequest;
import com.jdt17.oauth.service.data.request.RequestWrapperDTO;
import com.jdt17.oauth.service.data.response.RestApiError;
import com.jdt17.oauth.service.data.response.module.OauthRegisterResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.MessageSource;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Optional;

@Slf4j
@RequiredArgsConstructor
@Service
public class RegisterImplementation implements RegisterInterface {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final MessageSource messageSource;

    @Override
    public OauthRegisterResponse register(RequestWrapperDTO<OauthRegisterRequest> requestWrapper) {
        OauthRegisterRequest request = requestWrapper.getRequest();

        String email = request.getOauthRegisterRequestEmail();
        String password = request.getOauthRegisterRequestPassword();
        String fullName = request.getOauthRegisterRequestFullName();

        // 1. Check if the email is already registered
        Optional<UserDTO> existingUser = userRepository.findByUsersEmail(email);
        if (existingUser.isPresent()) {
            log.warn("[RegisterImplementation:REGISTER] Registration failed — email already exists: {}", email);
            throw new CoreThrowHandler(RestApiError.EMAIL_ALREADY_EXISTS, null, messageSource);
        }

        // 2. Hash the password before storing
        String hashedPassword = passwordEncoder.encode(password);

        // 3. Build the new UserDTO entity
        UserDTO newUser = UserDTO.builder()
                .usersFullname(fullName)
                .usersCredentials(hashedPassword)
                .usersEmail(email)
                .usersStatus(true)
                .usersCreatedDate(LocalDateTime.now())
                .build();

        // 4. Save to database
        UserDTO savedUser = userRepository.save(newUser);

        log.info("[RegisterImplementation:REGISTER] New account created — userId: {}, email: {}",
                savedUser.getUsersId(), savedUser.getUsersEmail());

        // 5. Return success response
        String successMessage = messageSource.getMessage(
                "register.success",
                null,
                "ACCOUNT HAS BEEN SUCCESSFULLY REGISTERED",
                java.util.Locale.ENGLISH
        );

        return OauthRegisterResponse.builder()
                .userId(savedUser.getUsersId())
                .message(successMessage)
                .build();
    }
}