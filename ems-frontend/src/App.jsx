import React from 'react';
import './App.css'
import { BrowserRouter, Route, Routes } from 'react-router-dom'
import EmployeeList from './components/EmployList';
import { HeaderComponent } from './components/HeaderComponent';
import { FooterComponent } from './components/FooterComponent';
// Aise likho:
import EmployeeComponenet from './components/EmployeeComponenet';
import {ToastContainer} from 'react-toastify';
import 'react-toastify/dist/ReactToastify.css';

function App() {
  return (
    <>
      <BrowserRouter>
        <HeaderComponent />
        <ToastContainer position="top-right" autoClose={3000} />
        <Routes>
         {/* //http://localhost:3000 */}
          <Route path='/' element={<EmployeeList />}></Route>
         {/* //http://localhost:3000/employess */}
         <Route path='/employees' element={<EmployeeList/>}></Route>
         {/* //http://localhost:3000/add-employee */}
          <Route path='/add-employee'element ={<EmployeeComponenet/>}></Route>
          {/* //http://localhost:3000/edit-employee/1 */}
          <Route path='/edit-employee/:id' element={<EmployeeComponenet/>}></Route>

        </Routes>

        <FooterComponent />
      </BrowserRouter>
    </>
  );
}

export default App;