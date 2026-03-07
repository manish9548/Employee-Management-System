import React, { useEffect, useState } from 'react';
import { deleteEmployee } from '../services/EmployeeService'; // listEmployees ki zaroorat nahi agar axios direct use kar rahe ho
import { useNavigate } from 'react-router-dom';
import { toast } from 'react-toastify';
import axios from 'axios'; // 1. Axios import karo

const EmployeeList = () => {
    const [employees, setEmployees] = useState([]);
    const [searchTerm, setSearchTerm] = useState('');
    const [page, setPage] = useState(0); 
    const [totalPages, setTotalPages] = useState(0);
    const navigator = useNavigate();

    // 2. useEffect mein 'page' ko dependency banao
    useEffect(() => {
        getAllEmployees();
    }, [page]); 

    function getAllEmployees() {
        // Backend ka endpoint check kar lena (maine localhost:8080 assume kiya hai)
        axios.get(`http://localhost:8080/api/employees/pages?page=${page}&size=5`)
            .then((response) => {
                setEmployees(response.data.content);
                setTotalPages(response.data.totalPages);
            })
            .catch(error => {
                console.error("Error fetching employees:", error);
            });
    }

    function removeEmployee(id) {
        if (window.confirm("Are you sure you want to delete?")) {
            deleteEmployee(id).then(() => {
                toast.error("Employee Deleted Successfully!");
                getAllEmployees(); // Delete ke baad wahi page refresh hoga
            }).catch(error => console.error(error));
        }
    }

    // Navigation and Search functions (same as before)
    function addNewEmployee() { navigator('/add-employee'); }
    function updateEmployee(id) { navigator(`/edit-employee/${id}`); }

    const filteredEmployees = employees.filter(employee =>
        employee.firstName.toLowerCase().includes(searchTerm.toLowerCase()) ||
        employee.lastName.toLowerCase().includes(searchTerm.toLowerCase()) ||
        employee.email.toLowerCase().includes(searchTerm.toLowerCase())
    );

    return (
        <div className="container mt-5">
            <h2 className="text-center">List of Employees</h2>
            <div className='d-flex justify-content-between mb-2'>
                <button className='btn btn-primary' onClick={addNewEmployee}>Add Employee</button>
                <input type="text" className='form-control w-25' placeholder='Search...' 
                       onChange={(e) => setSearchTerm(e.target.value)} />
            </div>

            <table className="table table-bordered table-striped mt-2">
                <thead>
                    <tr>
                        <th>Employee Id</th>
                        <th>First Name</th>
                        <th>Last Name</th>
                        <th>Email Id</th>
                        <th>Actions</th>
                    </tr>
                </thead>
                <tbody>
                    {filteredEmployees.map((employee) => (
                        <tr key={employee.id}>
                            <td>{employee.id}</td>
                            <td>{employee.firstName}</td>
                            <td>{employee.lastName}</td>
                            <td>{employee.email}</td>
                            <td>
                                <button className='btn btn-info' onClick={() => updateEmployee(employee.id)}>Update</button>
                                <button className="btn btn-danger" onClick={() => removeEmployee(employee.id)} style={{ marginLeft: "10px" }}>Delete</button>
                            </td>
                        </tr>
                    ))}
                </tbody>
            </table>

            {/* Pagination Controls */}
            <div className="d-flex justify-content-center mt-3">
                <button className="btn btn-primary" disabled={page === 0} onClick={() => setPage(page - 1)}>Previous</button>
                <span className="mx-3 align-self-center">Page {page + 1} of {totalPages}</span>
                <button className="btn btn-primary" disabled={page >= totalPages - 1} onClick={() => setPage(page + 1)}>Next</button>
            </div>
        </div>
    );
};

export default EmployeeList;