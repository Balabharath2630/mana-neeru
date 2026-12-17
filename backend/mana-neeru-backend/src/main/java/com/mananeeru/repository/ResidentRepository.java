package com.mananeeru.repository;
import org.springframework.stereotype.Repository;
import com.mananeeru.entity.Resident;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.UUID;
import java.util.Optional;

@Repository
public interface ResidentRepository extends JpaRepository<Resident, UUID> {
    boolean existsByMobileNumber(String mobileNumber);
    Optional<Resident> findByMobileNumber(String mobileNumber);
}
