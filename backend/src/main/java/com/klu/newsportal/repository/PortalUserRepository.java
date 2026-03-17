package com.klu.newsportal.repository;

import com.klu.newsportal.entity.PortalUser;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PortalUserRepository extends JpaRepository<PortalUser, Long> {
}
