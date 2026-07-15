package co.istad.ecommerce.feature.userProfile;

import co.istad.ecommerce.feature.userProfile.dto.UpdateUserProfileRequest;
import co.istad.ecommerce.feature.userProfile.dto.UserProfileResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/user-profiles")
@RequiredArgsConstructor
public class UserProfileController {

    private final UserProfileService userProfileService;


    @PatchMapping("/me")
    public UserProfileResponse updateProfile(
            @RequestBody UpdateUserProfileRequest updateUserProfileRequest
    ) {
        return userProfileService.updateProfile(updateUserProfileRequest);
    }


    @GetMapping("/me")
    public UserProfileResponse me() {
        return userProfileService.me();
    }

}
