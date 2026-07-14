package Assessment.Insurance.Project.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import Assessment.Insurance.Project.entity.Policy;

@Repository
public interface PolicyRepository extends JpaRepository<Policy, Long> {

    List<Policy> findByAssociatedCustomerId(Long associatedCustomerId);

}