<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Create Project</title>

<jsp:include page="AdminCSS.jsp"></jsp:include>

<style>
    body {
        background-color: #f8f9fa;
    }
    .card {
        margin-top: 80px;
        border-radius: 12px;
    }
</style>
</head>

<body>

	<!-- Header -->
	<jsp:include page="AdminHeader.jsp"></jsp:include>
	
	<!-- Sidebar -->
	<jsp:include page="AdminSidebar.jsp"></jsp:include>

<div class="content">
    <div class="row justify-content-center">
        <div class="col-md-6 col-lg-6">
            <div class="card shadow">
                <div class="card-body p-4">
                    <h4 class="text-center mb-4">Create Project</h4>

                    <form action="createProject" method="post">
                        
                        <!-- Project Title -->
                        <div class="mb-3">
                            <label class="form-label">Title</label>
                            <input type="text" name="title" class="form-control" placeholder="Project Title" required>
                        </div>

                        <!-- Description -->
                        <div class="mb-3">
                            <label class="form-label">Description</label>
                            <textarea name="description" class="form-control" placeholder="" required rows="3"></textarea>
                        </div>

                        <!-- Status -->
                        <div class="mb-3 form-group">
                            <label class="form-label">Status</label> 
                            <select name="status" class="form-control" required>
                                <option value="">-- Select Status --</option>
                                <option value="LEAD">Lead</option>
                                <option value="NOT_STARTED">Not Started</option>
                                <option value="HOLD">Hold</option>
                                <option value="IN_PROGRESS">In Progress</option>
                                <option value="COMPLETED">Completed</option>
                            </select>
                        </div>

                        <!-- Document URL -->
                        <div class="mb-3">
                            <label class="form-label">Document URL</label>
                            <input type="text" name="docURL" class="form-control">
                        </div>

                        <!-- Estimated Hours -->
                        <div class="mb-3">
                            <label class="form-label">Estimated Hours</label>
                            <input type="number" min="0" name="estimatedHours" class="form-control" placeholder="Planned Hours">
                        </div>
                        
    					<!-- Total Utilized Hours -->
                        <div class="mb-3">
                            <label class="form-label">Utilized Hours</label>
                            <input type="number" min="0" name="totalUtilizedHours" class="form-control" placeholder="Total Utilized Hours">
                        </div>                    
	
                        <!-- Project Start Date -->
                        <div class="mb-3">
                            <label class="form-label">Project Start Date</label>
                            <input type="date" name="projectStartDate" class="form-control" required>
                        </div>

                        <!-- Project Completion Date -->
                        <div class="mb-3">
                            <label class="form-label">Project Completion Date</label>
                            <input type="date" name="projectCompletionDate" class="form-control" required>
                        </div>

                        <!-- Buttons -->
                        <div class="d-grid gap-2">
                            <button type="submit" class="btn btn-primary">
                                Save Project
                            </button>
                            <a href="admin-dashboard" class="btn btn-secondary">
                                Cancel
                            </a>
                        </div>

                    </form>

                </div>
            </div>
        </div>
    </div>
</div>

    <!-- Footer -->
    <jsp:include page="AdminFooter.jsp"></jsp:include>

<!-- Bootstrap JS -->
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/js/bootstrap.bundle.min.js"></script>

</body>
</html>
