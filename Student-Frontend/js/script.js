// ================================
// Spring Boot API URL
// ================================

//Passing the API
const API_URL = "http://localhost:8080/api/students";


// ================================
// Update Student
// ================================

async function updateStudent() {

    const student = {

        StdID: Number(document.getElementById("editID").value),

        StudentName: document.getElementById("editName").value,

        age: Number(document.getElementById("editAge").value),

        studentLevel: document.getElementById("editLevel").value

    };

    try {

        const response = await fetch(API_URL + "/UpdateStudentInfo", {

            method: "PUT",

            headers: {
                "Content-Type": "application/json"
            },

            body: JSON.stringify(student)

        });

        if (response.ok) {

            bootstrap.Modal
                .getInstance(document.getElementById("editModal"))
                .hide();

            loadStudents();

        } else {

            alert("Update failed!");

        }

    }

    catch (error) {

        console.error(error);

    }

}

// ================================
// Delete Student
// ================================

async function deleteStudent() {

    const id = document.getElementById("deleteID").value;

    try {

        const response = await fetch(
            API_URL + "/DeleteStudent/" + id,
            {
                method: "DELETE"
            }
        );

        if (response.ok) {

            bootstrap.Modal
                .getInstance(document.getElementById("deleteModal"))
                .hide();

            await loadStudents();

            alert("Student deleted successfully.");

        } else {

            const error = await response.text();

            alert("Delete failed.\n" + error);

        }

    }
    catch (error) {

        console.error(error);

        alert("Cannot connect to Spring Boot.");

    }

}

// ================================
// openEditModal
// ================================


function openEditModal(id, name, age, level) {

    document.getElementById("editID").value = id;

    document.getElementById("editName").value = name;

    document.getElementById("editAge").value = age;

    document.getElementById("editLevel").value = level;

    let modal =
        new bootstrap.Modal(document.getElementById("editModal"));

    modal.show();

}
// ================================
// Load Students
// ================================

async function loadStudents() {

    try {

        const response = await fetch(API_URL);

        const students = await response.json();

        const table = document.getElementById("studentsTable");

        table.innerHTML = "";

        students.forEach(student => {

            table.innerHTML += `

                <tr>

                    <td>${student.StdID}</td>

                    <td>${student.StudentName}</td>

                    <td>${student.age}</td>

                    <td>${student.studentLevel}</td>

                    <td>${formatDate(student.Created_At)}</td>

                    <td>

                        <button
                            class="btn btn-warning btn-sm action-btn"
                            onclick="openEditModal(
                                ${student.StdID},
                                '${student.StudentName}',
                                ${student.age},
                                '${student.studentLevel}'
                            )">
                    
                            <i class="bi bi-pencil-square"></i>
                    
                        </button>
                    
                        <button
                            class="btn btn-danger btn-sm action-btn"
                            onclick="openDeleteModal(${student.StdID})">
                    
                            <i class="bi bi-trash-fill"></i>
                    
                        </button>
                    
                    </td>

                </tr>

            `;

        });

        updateStatistics(students);

    }

    catch(error){

        console.error(error);

    }

}


// ================================
// Add Student
// ================================

async function addStudent(){

    const student = {

        studentName:
        document.getElementById("studentName").value,

        age:
            Number(document.getElementById("age").value),

        studentLevel:
        document.getElementById("studentLevel").value

    };

    try{

        await fetch(API_URL + "/Add-New-Student",{

            method:"POST",

            headers:{
                "Content-Type":"application/json"
            },

            body:JSON.stringify(student)

        });

        clearForm();

        loadStudents();

    }

    catch(error){

        console.error(error);

    }

}


// ================================
// Update Statistics
// ================================

function updateStatistics(students){

    document.getElementById("studentsCount").innerText =
        students.length;

}

//Delete model
function openDeleteModal(id) {

    document.getElementById("deleteID").value = id;

    const modal = new bootstrap.Modal(
        document.getElementById("deleteModal")
    );

    modal.show();
}


// ================================
// Clear Form
// ================================

function clearForm(){

    document.getElementById("studentName").value = "";

    document.getElementById("age").value = "";

    document.getElementById("studentLevel").selectedIndex = 0;

}


// ================================
// Search Students
// ================================

document
    .getElementById("searchStudent")
    .addEventListener("keyup",function(){

        let keyword = this.value.toLowerCase();

        let rows =
            document.querySelectorAll("#studentsTable tr");

        rows.forEach(row=>{

            row.style.display =
                row.innerText.toLowerCase().includes(keyword)
                    ? ""
                    : "none";

        });

    });


// ================================
// Format Date
// ================================

function formatDate(date){

    if(date==null)
        return "";

    return new Date(date).toLocaleDateString();

}


// ================================
// Save Button
// ================================

document
    .getElementById("btnSave")
    .addEventListener("click",addStudent);

document
    .getElementById("btnUpdate")
    .addEventListener("click", updateStudent);

document
    .getElementById("btnDelete")
    .addEventListener("click", deleteStudent);


// ================================
// Initial Load
// ================================

loadStudents();