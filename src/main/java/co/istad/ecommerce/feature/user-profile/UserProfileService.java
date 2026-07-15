package co.istad.ecommerce.feature.userProfile;

import co.istad.ecommerce.feature.userProfile.dto.UpdateUserProfileRequest;
import co.istad.ecommerce.feature.userProfile.dto.UserProfileResponse;

public interface UserProfileService {
    UserProfileResponse me();
    UserProfileResponse updateProfile(UpdateUserProfileRequest updateUserProfileRequest);

}
