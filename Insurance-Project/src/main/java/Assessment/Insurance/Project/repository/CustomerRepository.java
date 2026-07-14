package Assessment.Insurance.Project.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import Assessment.Insurance.Project.entity.Customer;

@Repository
public interface CustomerRepository extends JpaRepository<Customer, Long> {

}