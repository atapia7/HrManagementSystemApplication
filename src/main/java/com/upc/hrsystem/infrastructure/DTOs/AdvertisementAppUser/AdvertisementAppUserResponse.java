package com.upc.hrsystem.infrastructure.DTOs.AdvertisementAppUser;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.upc.hrsystem.domain.entity.AdvertisementAppUser;
import com.upc.hrsystem.domain.enums.AdvertisementAppUserStatus;
import com.upc.hrsystem.domain.enums.MilitaryStatus;
import lombok.Builder;
import lombok.Value;

import java.time.LocalDateTime;

@Value
@Builder
public class AdvertisementAppUserResponse {
    Long id;
    Long advertisementId;
    String advertisementTitle;
    Long appUserId;
    String appUserName;
    AdvertisementAppUserStatus status;
    MilitaryStatus militaryStatus;

    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss")
    LocalDateTime endDate;

    Integer workExperience;
    String cvPath;

    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss")
    LocalDateTime createAt;

    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss")
    LocalDateTime updateAt;

    public static AdvertisementAppUserResponse from(AdvertisementAppUser advertisementAppUser) {
        return AdvertisementAppUserResponse.builder()
                .id(advertisementAppUser.getId())
                .advertisementId(advertisementAppUser.getAdvertisement() != null ? advertisementAppUser.getAdvertisement().getId() : null)
                .advertisementTitle(advertisementAppUser.getAdvertisement() != null ? advertisementAppUser.getAdvertisement().getTitle() : null)
                .appUserId(advertisementAppUser.getAppUser() != null ? advertisementAppUser.getAppUser().getId() : null)
                .appUserName(advertisementAppUser.getAppUser() != null ? 
                    advertisementAppUser.getAppUser().getFirstName() + " " + advertisementAppUser.getAppUser().getLastName() : null)
                .status(advertisementAppUser.getStatus())
                .militaryStatus(advertisementAppUser.getMilitaryStatus())
                .endDate(advertisementAppUser.getEndDate())
                .workExperience(advertisementAppUser.getWorkExperience())
                .cvPath(advertisementAppUser.getCvPath())
                .createAt(advertisementAppUser.getCreateAt())
                .updateAt(advertisementAppUser.getUpdateAt())
                .build();
    }
}

