import React, { useEffect, useState } from 'react';
import { createEmployee, getEmployee, updateEmployee } from '../services/EmployeeService';
import { useNavigate, useParams } from 'react-router-dom';
import { toast } from 'react-toastify'; // Toast import kiya

const EmployeeComponent = () => {
    const [firstName, setFirstName] = useState('');
    const [lastName, setLastName] = useState('');
    const [email, setEmail] = useState('');
    
    const { id } = useParams();
    const navigator = useNavigate();

    const [errors, setErrors] = useState({
        firstName: '',
        lastName: '',
        email: ''
    });

    useEffect(() => {
        if (id) {
            getEmployee(id).then((response) => {
                setFirstName(response.data.firstName);
                setLastName(response.data.lastName);
                setEmail(response.data.email);
            }).catch(error => {
                console.error("Error fetching employee:", error);
                toast.error("Could not fetch employee data");
            });
        }
    }, [id]);

    function saveOrUpdateEmployee(e) {
        e.preventDefault();

        if (validateForm()) {
            const employee = { firstName, lastName, email };

            if (id) {
                // Update Logic
                updateEmployee(id, employee).then((response) => {
                    toast.success("Employee Updated Successfully!");
                    navigator('/employees');
                }).catch(error => {
                    handleBackendErrors(error);
                });
            } else {
                // Create Logic
                createEmployee(employee).then((response) => {
                    toast.success("Employee Added Successfully!");
                    navigator('/employees');
                }).catch(error => {
                    handleBackendErrors(error);
                });
            }
        }
    }

    // Backend validation errors ko handle karne ke liye function
    function handleBackendErrors(error) {
        if (error.response && error.response.status === 400) {
            const backendErrors = error.response.data;
            console.log("Validation Errors:", backendErrors);
            setErrors(backendErrors); // State mein errors set karo
            toast.warning("Please fix the validation errors");
        } else {
            console.error(error);
            toast.error("Something went wrong on the server");
        }
    }

    function validateForm() {
        let valid = true;
        const errorsCopy = { ...errors };
        
        if (firstName.trim()) { errorsCopy.firstName = ''; } 
        else { errorsCopy.firstName = 'First name is required'; valid = false; }
        
        if (lastName.trim()) { errorsCopy.lastName = ''; } 
        else { errorsCopy.lastName = 'Last name is required'; valid = false; }
        
        if (email.trim()) { errorsCopy.email = ''; } 
        else { errorsCopy.email = 'Email is required'; valid = false; }
        
        setErrors(errorsCopy);
        return valid;
    }

    return (
        <div className="container mt-5">
            <div className="row">
                <div className="card col-md-6 offset-md-3">
                    <h2 className='text-center mt-3'>{id ? 'Update Employee' : 'Add Employee'}</h2>
                    <div className="card-body">
                        <form>
                            <div className="form-group mb-2">
                                <label className="form-label">First Name:</label>
                                <input type="text" placeholder="Enter First Name" value={firstName} 
                                       className={`form-control ${errors.firstName ? 'is-invalid' : ''}`}
                                       onChange={(e) => setFirstName(e.target.value)} />
                                {errors.firstName && <div className='invalid-feedback'>{errors.firstName}</div>}
                            </div>
                            
                            <div className="form-group mb-2">
                                <label className="form-label">Last Name:</label>
                                <input type="text" placeholder="Enter Last Name" value={lastName} 
                                       className={`form-control ${errors.lastName ? 'is-invalid' : ''}`}
                                       onChange={(e) => setLastName(e.target.value)} />
                                {errors.lastName && <div className='invalid-feedback'>{errors.lastName}</div>}
                            </div>
                            
                            <div className="form-group mb-2">
                                <label className="form-label">Email:</label>
                                <input type="email" placeholder="Enter Email" value={email} 
                                       className={`form-control ${errors.email ? 'is-invalid' : ''}`}
                                       onChange={(e) => setEmail(e.target.value)} />
                                {errors.email && <div className='invalid-feedback'>{errors.email}</div>}
                            </div>

                            <button className="btn btn-success mt-3" type="button" onClick={saveOrUpdateEmployee}>
                                {id ? 'Update' : 'Submit'}
                            </button>
                            
                            <button className="btn btn-secondary mt-3 ms-2" type="button" onClick={() => navigator('/employees')}>
                                Cancel
                            </button>
                        </form>
                    </div>
                </div>
            </div>
        </div>
    );
};

export default EmployeeComponent;