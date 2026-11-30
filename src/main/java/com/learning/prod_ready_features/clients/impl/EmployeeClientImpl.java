package com.learning.prod_ready_features.clients.impl;

import com.learning.prod_ready_features.advice.ApiResponse;
import com.learning.prod_ready_features.clients.EmployeeClient;
import com.learning.prod_ready_features.dto.EmployeeDTO;
import com.learning.prod_ready_features.exception.ResourceNotFoundException;
import lombok.RequiredArgsConstructor;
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

    @Override
    public List<EmployeeDTO> getAllEmployees() {

        try {
            ApiResponse<List<EmployeeDTO>>employeeDTOList = restClient.get()
                    .uri("employees")
                    .retrieve()
                    .body(new ParameterizedTypeReference<>(){

                    });
            return employeeDTOList.getData();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

    }

    @Override
    public EmployeeDTO getEmployeeById(Long id) {
        try {
            ApiResponse<EmployeeDTO> employeeDTO = restClient.get()
                    //{employeeId} : path variable replaced dynamically
                    .uri("employees/{employeeId}", id)
                    .retrieve()
                    .body(new ParameterizedTypeReference<>(){

                    });
            return employeeDTO.getData();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public EmployeeDTO createNewEmployee(EmployeeDTO employeeDTO) {
        try{
            //ApiResponse<EmployeeDTO>employeeDTOApiResponse =restClient.post()
            ResponseEntity<ApiResponse<EmployeeDTO>>employeeDTOApiResponse =restClient.post()
                    .uri("employees")
                    .body(employeeDTO)  //request body -input employeeDto
                    .retrieve()
                    //onStatus is used to throw specific exceptions
                    .onStatus(HttpStatusCode::is4xxClientError,(request, response) ->{
                        System.out.println(new String(response.getBody().readAllBytes()));
                        throw new ResourceNotFoundException("could not create the employee");

                     })
//                    .body(new ParameterizedTypeReference<>(){
//                    });
                    .toEntity(new ParameterizedTypeReference<>(){
                    });
           // return employeeDTOApiResponse.getData();
            //this we can use to get http status.
            //employeeDTOApiResponse.getStatusCode()
            return employeeDTOApiResponse.getBody().getData();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

    }
}
