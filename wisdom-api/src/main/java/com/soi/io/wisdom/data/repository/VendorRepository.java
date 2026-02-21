package com.soi.io.wisdom.data.repository;

import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.soi.io.wisdom.data.entity.Vendor;

public interface VendorRepository extends JpaRepository<Vendor, UUID> {
  Optional<Vendor> findByEmail(String email);
}