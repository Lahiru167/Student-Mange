package org.lahiru.studentmanagement.repo;

import org.lahiru.studentmanagement.Entities.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepo extends JpaRepository<User,Long> {
}
