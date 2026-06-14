package ua.opnu.labwork2.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import ua.opnu.labwork2.entity.Procedure;

@Repository
public interface ProcedureRepository extends JpaRepository<Procedure, Long> {
}
