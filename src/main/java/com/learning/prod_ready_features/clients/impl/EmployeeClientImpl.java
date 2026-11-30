package com.learning.prod_ready_features.clients.impl;

import com.learning.prod_ready_features.advice.ApiResponse;
import com.learning.prod_ready_features.clients.EmployeeClient;
import com.learning.prod_ready_features.dto.EmployeeDTO;
import com.learning.prod_ready_features.exception.ResourceNotFoundException;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import java.lang.reflect.Type;
import java.util.List;

@RequiredArgsConstructor
@Service
public class EmployeeClientImpl implements EmployeeClient {

    //@Qualifier is added to get the unique Restclient details
    @Qualifier("employeeServiceRestClient")
    private final RestClient restClient;

    //for getting the logger class object
    Logger log = LoggerFactory.getLogger(EmployeeClientImpl.class);


    @Override
    public List<EmployeeDTO> getAllEmployees() {
//        log.error("error log");
//        log.warn("warn log");
//        log.info("info log");
//        log.debug("debug log");
//        log.trace("trace log");
        //by default the log level is set till Info. however we can change the settings in application.properties
        log.trace("Trying to retrieve all employees in getAllEmployees");
        try {
            ApiResponse<List<EmployeeDTO>>employeeDTOList = restClient.get()
                    .uri("employees")
                    .retrieve()
                    .onStatus(HttpStatusCode::is4xxClientError,(req,res)->{
                        log.error(new String(res.getBody().readAllBytes()));
                    })
                    .body(new ParameterizedTypeReference<>(){

                    });
            log.debug("successfully retrieve the employees in getAllEmployees");
            log.trace("Retrieved employees List in getAllEmployees :{}",employeeDTOList.getData());

            return employeeDTOList.getData();

        } catch (Exception e) {
            log.error("Exception occurred in getAllEmployees",e );
            throw new RuntimeException(e);
        }

    }

    @Override
    public EmployeeDTO getEmployeeById(Long id) {
        log.trace("Trying to get employee by id in getEmployeeById with id {}",id);

        try {
            ApiResponse<EmployeeDTO> employeeDTO = restClient.get()
                    //{employeeId} : path variable replaced dynamically
                    .uri("employees/{employeeId}", id)
                    .retrieve()
                    .onStatus(HttpStatusCode::is4xxClientError,(req,res)->{
                        log.error(new String(res.getBody().readAllBytes()));
                        throw new RuntimeException("could not find the employee");
                    })
                    .body(new ParameterizedTypeReference<>(){

                    });
            log.debug("successfully retrieve the employees in getEmployeeById");
            log.trace("Retrieved employees List in getEmployeeById :{}",employeeDTO.getData());

            return employeeDTO.getData();
        } catch (Exception e) {
            log.error("Exception occurred in getAllEmployees",e );
            throw new RuntimeException(e);
        }
    }

    @Override
    public EmployeeDTO createNewEmployee(EmployeeDTO employeeDTO) {
        log.trace("Trying to create employee in createNewEmployee");
        try{
            //ApiResponse<EmployeeDTO>employeeDTOApiResponse =restClient.post()
            ResponseEntity<ApiResponse<EmployeeDTO>>employeeDTOApiResponse =restClient.post()
                    .uri("employees")
                    .body(employeeDTO)  //request body -input employeeDto
                    .retrieve()
                    //onStatus is used to throw specific exceptions
                    .onStatus(HttpStatusCode::is4xxClientError,(request, response) ->{
                        log.error(new String(response.getBody().readAllBytes()));
                        throw new ResourceNotFoundException("could not create the employee");

                     })
//                    .body(new ParameterizedTypeReference<>(){
//                    });
                    .toEntity(new ParameterizedTypeReference<>(){
                    });
           // return employeeDTOApiResponse.getData();
            //this we can use to get http status.
            //employeeDTOApiResponse.getStatusCode()
            log.debug("successfully created the employee in createNewEmployee");
            log.trace("created employees List in createNewEmployee :{}",employeeDTOApiResponse.getBody().getData());

            return employeeDTOApiResponse.getBody().getData();
        } catch (Exception e) {
            log.error("Exception occurred in createNewEmployee",e );
            throw new RuntimeException(e);
        }

    }
}
