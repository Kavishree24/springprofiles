package com.ssm.Employee.repository;

import com.ssm.Employee.entity.EmployeeEntity;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface EmployeeRepository extends MongoRepository<EmployeeEntity,String> {
}
