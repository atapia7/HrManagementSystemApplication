package com.upc.hrsystem.infrastructure.DTOs.AppUser;

import com.upc.hrsystem.domain.entity.AppUser;
import com.upc.hrsystem.domain.enums.Gender;
import lombok.Builder;
import lombok.Value;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Value
@Builder
public class AppUserResponse {
    Long id;
    String fullName;
    String firstName;
    String lastName;
    String email;
    String username;
    String phoneNumber;
    Gender gender;
    LocalDate birthDate;
    String address;
    String identificationNumber;
    String bio;
    String profilePicturePath;
    boolean status;
    LocalDateTime createAt;
    LocalDateTime updateAt;
    boolean profileComplete;
    int age;

    public static AppUserResponse from(AppUser user) {
        return AppUserResponse.builder()
                .id(user.getId())
                .fullName(user.getFullName())
                .firstName(user.getFirstName())
                .lastName(user.getLastName())
                .email(user.getEmail())
                .username(user.getUsername())
                .phoneNumber(user.getPhoneNumber())
                .gender(user.getGender())
                .birthDate(user.getBirthDate())
                .address(user.getAddress())
                .identificationNumber(user.getIdentificationNumber())
                .bio(user.getBio())
                .profilePicturePath(user.getProfilePicturePath())
                .status(user.getstatus())
                .createAt(user.getCreateAt())
                .updateAt(user.getUpdateAt())
                .profileComplete(user.isProfileComplete())
                .age(user.getAge())
                .build();
    }
}