
import React from 'react';
import { Edit2, Trash2 } from 'lucide-react'; // Icons ke liye

const EmployeeList = () => {
    const dummyData = [
        { id: 1, firstName: "Prashant", lastName: "Baghel", email: "Manish@gmail.com" },
        { id: 2, firstName: "Rahul", lastName: "Baghel", email: "rahul@gmail.com" },
        {
            "id": 3,
            "firstName": "Manish",
            "lastName": "Baghel",
            "email": "Manish@gmail.com"
        },
        {
            "id": 4,
            "firstName": "Rajesh",
            "lastName": "Sharma",
            "email": "Raj@gmail.com"
        },
        {
            "id": 5,
            "firstName": "Anish",
            "lastName": "Baghel",
            "email": "anish@gmail.com"
        },
        {
            "id": 6,
            "firstName": "Nishu",
            "lastName": "Yadav",
            "email": "nish@gmail.com"
        },
        {
            "id": 7,
             "firstName": "Ankit",
            "lastName": "Sharma",
            "email": "Anishh@gmail.com"
        },
        {
            "id": 8, 
            "firstName": "Nikita",
             "lastName": "Sharma",
            "email": "niksh@gmail.com"
        }
    ]


    // ... tumhara dummyData yahan rahega ...

    return (
        <div className="p-8 max-w-6xl mx-auto">
            <div className="flex justify-between items-center mb-6">
                <h2 className="text-3xl font-bold text-gray-800">Employee Directory</h2>
                <button className="bg-indigo-600 text-white px-4 py-2 rounded-lg hover:bg-indigo-700 transition">
                    + Add Employee
                </button>
            </div>

            <div className="bg-white shadow-lg rounded-xl overflow-hidden border border-gray-100">
                <table className="min-w-full divide-y divide-gray-200">
                    <thead className="bg-gray-50">
                        <tr>
                            <th className="px-6 py-3 text-left text-xs font-semibold text-gray-500 uppercase">ID</th>
                            <th className="px-6 py-3 text-left text-xs font-semibold text-gray-500 uppercase">Name</th>
                            <th className="px-6 py-3 text-left text-xs font-semibold text-gray-500 uppercase">Email</th>
                            <th className="px-6 py-3 text-center text-xs font-semibold text-gray-500 uppercase">Actions</th>
                        </tr>
                    </thead>
                    <tbody className="divide-y divide-gray-200">
                        {dummyData.map((employee) => (
                            <tr key={employee.id} className="hover:bg-indigo-50 transition">
                                <td className="px-6 py-4 text-sm text-gray-700">{employee.id}</td>
                                <td className="px-6 py-4 text-sm font-medium text-gray-900">
                                    {employee.firstName} {employee.lastName}
                                </td>
                                <td className="px-6 py-4 text-sm text-gray-600">{employee.email}</td>
                                <td className="px-6 py-4 text-center space-x-3">
                                    <button className="text-blue-600 hover:text-blue-800"><Edit2 size={18} /></button>
                                    <button className="text-red-600 hover:text-red-800"><Trash2 size={18} /></button>
                                </td>
                            </tr>
                        ))}
                    </tbody>
                </table>
            </div>+
        </div>
    );
};
export default EmployeeList