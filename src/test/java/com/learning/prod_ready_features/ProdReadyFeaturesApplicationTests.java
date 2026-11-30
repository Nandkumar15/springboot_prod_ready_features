package com.learning.prod_ready_features;

import com.learning.prod_ready_features.clients.EmployeeClient;
import com.learning.prod_ready_features.dto.EmployeeDTO;
import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.time.LocalDate;
import java.util.List;

@SpringBootTest
@TestMethodOrder( MethodOrderer.OrderAnnotation.class)
class ProdReadyFeaturesApplicationTests {

    @Autowired
    private EmployeeClient employeeClient;

	@Test
    @Order(3)  //to run the test cases in order we added the @Order(int number) and to use this we need to @TestMethodOrder
	void getAllEmployees(){
        List<EmployeeDTO>employeeDTOList=employeeClient.getAllEmployees();
        System.out.println(employeeDTOList);
    }

    @Test
    @Order(2)
    void getEmployeeById(){
        EmployeeDTO employeeDTO=employeeClient.getEmployeeById(7L);
        System.out.println(employeeDTO);
    }

    @Test
    @Order(1)
    void createNewEmployee(){
        EmployeeDTO employeeDTO=EmployeeDTO.builder()
                .firstName("Sneha")
                .lastName("Gupta")
                .email("sneha.gupta@example.com")
                .phoneNumber("9876543213")
                .age(20)
                .role("USER")
                .designation("DEVELOPER")
                .salary(55000.0)
                .dateOfJoining(LocalDate.of(2025,01,05))
                .isActive(true)
                .build();
                EmployeeDTO savedEmployeeDTO=employeeClient.createNewEmployee(employeeDTO);
        System.out.println(savedEmployeeDTO);
    }

}
