package com.muhikira.mapstruct.hrms.controller;

import static org.hamcrest.Matchers.hasSize;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import com.muhikira.mapstruct.hrms.mapper.AddressMapperImpl;
import com.muhikira.mapstruct.hrms.mapper.DepartmentMapperImpl;
import com.muhikira.mapstruct.hrms.mapper.EmployeeCreateMapperImpl;
import com.muhikira.mapstruct.hrms.mapper.EmployeeMapperImpl;
import com.muhikira.mapstruct.hrms.mapper.GenderMapperImpl;

/**
 * Wires the controller with plain {@code new ...Impl()} mapper instances, the same
 * way the other HRMS mapper tests do, so this runs without a Spring context and is
 * unaffected by the app's (unconfigured) datasource.
 */
class UserControllerTest {

    private MockMvc mockMvc;

    @BeforeEach
    void setUp() {
        AddressMapperImpl addressMapper = new AddressMapperImpl();
        GenderMapperImpl genderMapper = new GenderMapperImpl();
        EmployeeMapperImpl employeeMapper = new EmployeeMapperImpl(addressMapper, genderMapper);
        EmployeeCreateMapperImpl employeeCreateMapper = new EmployeeCreateMapperImpl(addressMapper, genderMapper);
        DepartmentMapperImpl departmentMapper = new DepartmentMapperImpl(employeeMapper);

        UserController controller = new UserController(employeeMapper, employeeCreateMapper, departmentMapper);
        mockMvc = MockMvcBuilders.standaloneSetup(controller).build();
    }

    @Test
    void listsSeededUsers() throws Exception {
        mockMvc.perform(get("/api/users"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(1)));
    }

    @Test
    void getsUserDepartment() throws Exception {
        mockMvc.perform(get("/api/users/1/department"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Engineering"));
    }

    @Test
    void createsUserFromRequestBody() throws Exception {
        String requestBody = "{\"firstName\":\"Grace\",\"lastName\":\"Hopper\",\"email\":\"grace@hrms.io\"}";

        mockMvc.perform(post("/api/users")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(requestBody))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.firstName").value("Grace"));
    }
}
