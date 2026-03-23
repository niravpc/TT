<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Project List</title>

    <!-- Bootstrap CSS -->
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body>

<div class="container mt-4">

    <!-- Header -->
    <div class="d-flex justify-content-between align-items-center mb-3">
        <h3>Project List</h3>
        <a href="newProject" class="btn btn-primary">+ Add/New Project</a>
    </div>

    <!-- Table -->
    <table class="table table-bordered table-striped">
        <thead class="table-dark">
            <tr>
                <th>#</th>
                <th>Title</th>
                
                <th>Status</th>
                <th>Estimated Hours</th>
                <th>Total Utilized Hours</th>
                <th>Project Start Date</th>
                <th>Project Completion Date</th>
                <th>Action</th>
            </tr>
        </thead>
        <tbody>

            <c:if test="${empty projectList}">
                <tr>
                    <td colspan="4" class="text-center text-muted">
                        No projects found
                    </td>
                </tr>
            </c:if>

            <c:forEach var="project" items="${projectList}" varStatus="i">
                <tr>
                    <td>${i.index + 1}</td>
                    <td>${project.title}</td>
                    

						<td><c:choose>
                                <c:when test="${project.status.toString() == 'LEAD'}">
                                    <span class="badge bg-secondary">Lead</span>
                                </c:when>
                                <c:when test="${project.status.toString() == 'NOT_STARTED'}">
                                    <span class="badge bg-warning">Not Started</span>
                                </c:when>
                                <c:when test="${project.status.toString() == 'HOLD'}">
                                    <span class="badge bg-dark">On Hold</span>
                                </c:when>
                                <c:when test="${project.status.toString() == 'IN_PROGRESS'}">
                                    <span class="badge bg-primary">In Progress</span>
                                </c:when>
                                <c:when test="${project.status.toString() == 'COMPLETED'}">
                                    <span class="badge bg-success">Completed</span>
                                </c:when>
                            </c:choose></td>


					<td>${project.estimatedHours}</td>
                    <td>${project.totalUtilizedHours}</td>
                    <td>${project.projectStartDate}</td>
                    <td>${project.projectCompletionDate}</td>

                    <td>
                    	<a href="viewProject" class="btn btn-sm btn-secondary">View</a>
                        <a href="editProject?projectId=${project.projectId}" class="btn btn-sm btn-warning">Edit</a>
                        <a href="deleteProject?projectId=${project.projectId}"
                           class="btn btn-sm btn-danger"
                           onclick="return confirm('Are you sure you want to delete this project?')">
                           Delete
                        </a>
                    </td>
                </tr>
            </c:forEach>

        </tbody>
    </table>

</div>

</body>
</html>