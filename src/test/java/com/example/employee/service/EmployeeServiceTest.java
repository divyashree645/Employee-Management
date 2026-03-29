package com.example.employee.service;

import com.example.employee.entity.Employee;
import com.example.employee.repository.EmployeeRepository;
import com.example.employee.exception.ResourceNotFoundException;

import org.junit.jupiter.api.*;
import org.mockito.*;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class EmployeeServiceTest {

    @Mock
    private EmployeeRepository repository;

    @InjectMocks
    private EmployeeService service;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testSaveEmployee() {
        Employee emp = new Employee(1L, "John", "NY");

        when(repository.save(emp)).thenReturn(emp);

        Employee saved = service.saveEmployee(emp);

        assertEquals("John", saved.getName());
        verify(repository, times(1)).save(emp);
    }

    @Test
    void testGetEmployeeById_Success() {
        Employee emp = new Employee(1L, "John", "NY");

        when(repository.findById(1L)).thenReturn(Optional.of(emp));

        Employee result = service.getEmployeeById(1L);

        assertEquals("John", result.getName());
    }

    @Test
    void testGetEmployeeById_NotFound() {

        when(repository.findById(1L)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> {
            service.getEmployeeById(1L);
        });
    }
}