package com.upc.hrsystem.domain.service;

import com.upc.hrsystem.domain.entity.AppUser;
import com.upc.hrsystem.domain.enums.Role;

import java.util.List;

public interface AdminUserService {

    AppUser createUser(AppUser user);           // para ADMIN, RECRUITER, etc.
    AppUser updateUser(Long id, AppUser user);
    void changeUserRole(Long id, Role newRole);
    void activateUser(Long id);
    void deactivateUser(Long id);
    List<AppUser> findAll();
    AppUser findById(Long id);
}
