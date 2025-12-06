package istad.resourceserver.repository;

import istad.resourceserver.domain.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, String> {
    Page<User> findAllByDeletedFalse(Pageable pageable);
    Optional<User> findByUuidAndDeletedFalse(String uuid);
    boolean existsByUuidAndDeletedFalse(String uuid);
}
