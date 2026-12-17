//package com.jobportal.desktop.data;
//
//
//
//import com.jobportal.desktop.common.mapper.ModelMapper;
//import com.jobportal.desktop.dto.ProfileDto;
//import com.jobportal.desktop.dto.UserDto;
//import com.jobportal.desktop.models.Profile;
//import com.jobportal.desktop.models.User;
//
//import java.time.Instant;
//
///**
// * In-memory profile state for the demo signed-in seeker (user 3, "Ahmed Ebeid").
// *
// * <p>The data sources are re-created on every call (see {@link JobPortalInMemoryData}),
// * so the profile screens cannot persist edits through them. They share this holder
// * instead, which is seeded once from the demo data and then updated by the profile
// * edit form and the profile-files dialogs.</p>
// */
//public final class ProfileSession {
//    /** Demo login (AuthResponseFactory) signs in user 3, "Ahmed Ebeid". */
//    public static final Long SIGNED_IN_USER_ID = 3L;
//
//    private static User signedInUser;
//
//    private ProfileSession() {
//    }
//
//    /** The signed-in seeker, including the attached {@link Profile}. */
//    public static synchronized User user() {
//        if (signedInUser == null) {
//            signedInUser = load();
//        }
//        return signedInUser;
//    }
//
//    /** Shorthand for {@code user().getProfile()}, creating one if needed. */
//    public static synchronized Profile profile() {
//        User user = user();
//        if (user.getProfile() == null) {
//            Profile profile = new Profile();
//            profile.setUser(user);
//            user.setProfile(profile);
//        }
//        return user.getProfile();
//    }
//
//    public static synchronized void updateDetails(String jobTitle,
//                                                  String location,
//                                                  String experienceLevel,
//                                                  String professionalBio,
//                                                  String portfolioWebsite) {
//        Profile profile = profile();
//        profile.setJobTitle(jobTitle);
//        profile.setLocation(location);
//        profile.setExperienceLevel(experienceLevel);
//        profile.setProfessionalBio(professionalBio);
//        profile.setPortfolioWebsite(portfolioWebsite);
//        profile.setUpdatedAt(Instant.now());
//    }
//
//    public static synchronized void updatePhoto(byte[] bytes, String name, String type) {
//        Profile profile = profile();
//        profile.setProfilePicture(bytes);
//        profile.setProfilePictureName(name);
//        profile.setProfilePictureType(type);
//        profile.setUpdatedAt(Instant.now());
//    }
//
//    public static synchronized void updateResume(byte[] bytes, String name, String type) {
//        Profile profile = profile();
//        profile.setResume(bytes);
//        profile.setResumeName(name);
//        profile.setResumeType(type);
//        profile.setUpdatedAt(Instant.now());
//    }
//
//    private static User load() {
//        JobPortalInMemoryData data = new JobPortalInMemoryData();
//
//        User user = null;
//        for (UserDto dto : data.users()) {
//            if (SIGNED_IN_USER_ID.equals(dto.getUserId())) {
//                user = ModelMapper.user(dto);
//                break;
//            }
//        }
//        if (user == null) {
//            user = new User();
//            user.setId(SIGNED_IN_USER_ID);
//            user.setName("Job seeker");
//        }
//
//        Profile profile = null;
//        for (ProfileDto dto : data.profiles()) {
//            if (SIGNED_IN_USER_ID.equals(dto.getUserId())) {
//                profile = ModelMapper.profile(dto);
//                break;
//            }
//        }
//        if (profile == null) {
//            profile = new Profile();
//        }
//        profile.setUser(user);
//        user.setProfile(profile);
//        return user;
//    }
//}
