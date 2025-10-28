function showCourses() {
    fetch("http://localhost:8080/courses")//api endpoint
    .then((response) => response.json())   // convert into json
    .then((courses) => {
         const dataTable =document.getElementById("courseTable")
         courses.forEach(course => {
            var row =`<tr>
            <td>${course.courseId}</td>
            <td>${course.courseName}</td>
            <td>${course.trainer}</td>
            <td>${course.duration}</td>
            <tr>`
            dataTable.innerHTML+=row;
         
         });
    });   
}
function showEnrolledStudents(){
    fetch("http://localhost:8080/courses/enrolled")//api endpoint
    .then((response) => response.json())   // convert into json
    .then((courses) => {
         const dataTable =document.getElementById("enrollTable")
         courses.forEach(course => {
            var row =`<tr>
            <td>${course.name}</td>
            <td>${course.emailId}</td>
            <td>${course.courseName}</td>
            <tr>`
            dataTable.innerHTML+=row;
         
         });
    });   
}
