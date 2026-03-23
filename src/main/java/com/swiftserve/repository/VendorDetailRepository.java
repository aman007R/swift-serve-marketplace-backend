package com.swiftserve.repository;

import com.swiftserve.entity.VendorDetails;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface VendorDetailRepository extends JpaRepository<VendorDetails, Long> {
}
