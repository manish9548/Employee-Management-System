import axios from "axios";

const REST_API_BASE_URL='http://localhost:8080/api/employees';

export const listEmployees=()=> axios.get(REST_API_BASE_URL);

// EmployeeService.js mein ye add karo
export const createEmployee = (employee) => axios.post(REST_API_BASE_URL, employee);

export const getEmployee=(employId) => axios.get(REST_API_BASE_URL +'/'+employId);

// PUT request: Employee update karne ke liye
export const updateEmployee = (employeeId, employee) => axios.put(REST_API_BASE_URL + '/' + employeeId, employee);

// DELETE request: Employee delete karne ke liye
export const deleteEmployee = (employeeId) => axios.delete(REST_API_BASE_URL + '/' + employeeId);