package com.fastcars.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.fastcars.model.SiteContent;

public interface SiteContentRepository extends JpaRepository<SiteContent, String> {
}