package com.jdt17.oauth.service.controller.module;

import com.jdt17.oauth.service.components.runtime.exception.CoreThrowHandler;
import com.jdt17.oauth.service.data.request.OauthRegisterRequest;
import com.jdt17.oauth.service.data.request.RequestWrapperDTO;
import com.jdt17.oauth.service.data.response.RestApiPath;
import com.jdt17.oauth.service.data.response.RestApiResponse;
import com.jdt17.oauth.service.data.response.module.OauthRegisterResponse;
import com.jdt17.oauth.service.service.module.RegisterInterface;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import static com.jdt17.oauth.service.data.utility.OauthVariable.*;

@RestController
@RequiredArgsConstructor
@RequestMapping(RestApiPath.BASE_PATH + RestApiPath.OAUTH_BASE_PATH)
@Slf4j
public class RegisterController {

    private final RegisterInterface registerInterface;

    /**
     * Handles new user registration.
     * <p>
     * Creates a new account with the provided email, password, and full name.
     * Accepts optional headers for device fingerprinting and tracking (same pattern as login).
     * Returns the new user's UUID on success.
     * Returns 409 CONFLICT if the email is already registered.
     * </p>
     *
     * @param oauthRegisterRequest The registration request containing email, password, and full name.
     * @param remoteIP             The IP address of the client.
     * @param remoteTimeZone       The timezone of the client.
     * @param userAgent            The user agent of the client.
     * @param deviceFingerprint    The fingerprint of the client's device.
     * @return The registration result wrapped in a RestApiResponse.
     * @throws CoreThrowHandler If the email is already registered.
     */
    @PostMapping("/register")
    public RestApiResponse<OauthRegisterResponse> register(
            @Valid @RequestBody OauthRegisterRequest oauthRegisterRequest,
            @RequestHeader(value = HEADER_NAME_USER_IP, required = false) String remoteIP,
            @RequestHeader(value = HEADER_NAME_USER_TIMEZONE, required = false) String remoteTimeZone,
            @RequestHeader(value = HEADER_NAME_USER_ID, required = false) String usersId,
            @RequestHeader(value = HEADER_NAME_FCM_TOKEN, required = false) String fcmToken,
            @RequestHeader(value = HEADER_NAME_DEVICE_ID, required = false) String deviceId,
            @RequestHeader(value = HEADER_NAME_DEVICE_REAL, required = false) String deviceReal,
            @RequestHeader(value = HEADER_NAME_DEVICE_PLATFORM, required = false) String devicePlatform,
            @RequestHeader(value = HEADER_NAME_USER_AGENT, required = false) String userAgent,
            @RequestHeader(value = HEADER_NAME_USER_FINGERPRINT, required = false) String deviceFingerprint
    ) throws CoreThrowHandler {
        RequestWrapperDTO<OauthRegisterRequest> requestWrapperDTO = new RequestWrapperDTO<>(
                oauthRegisterRequest,
                usersId,
                remoteIP,
                remoteTimeZone,
                deviceFingerprint,
                userAgent,
                fcmToken,
                deviceId,
                deviceReal,
                devicePlatform
        );

        OauthRegisterResponse response = registerInterface.register(requestWrapperDTO);

        return RestApiResponse.<OauthRegisterResponse>builder()
                .restApiResponseHttpCode(HttpStatus.OK.value())
                .restApiResponseResult(response)
                .build();
    }
}