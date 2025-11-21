package com.upc.hrsystem.application.AdvertisementAppUser.Command;

import com.upc.hrsystem.domain.enums.AdvertisementAppUserStatus;
import com.upc.hrsystem.domain.enums.MilitaryStatus;
import lombok.Builder;
import lombok.Value;

import java.time.LocalDateTime;

@Value
@Builder
public class CreateAdvertisementAppUserCommand {
    Long advertisementId;
    Long appUserId;
    AdvertisementAppUserStatus status;
    MilitaryStatus militaryStatus;
    LocalDateTime endDate;
    Integer workExperience;
    String cvPath;
}

