<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>

<%@ taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
<title>Contact Info</title>
</head>
<body style="background-color:#FFFFE0">


	 <!-- Error message placeholder -->
    <c:if test="${not empty error}">
        <h2 style="color:red; font-size: 18px; font-weight: bold;">${error}</h2>
    </c:if>
	<nav>
		<div
			class="container-fluid d-flex align-items-center justify-content-between mt-5">

			<div class="d-flex align-items-center">
				<h2 class="h4 mb-2 mt-2 fw-bold text-white ms-2">Contact
					Information</h2>
			</div>

		</div>
	</nav>

	<br />
	<br />


	<form:form action="cInfo" method="post" modelAttribute="allInfo">
		<div class="row">
			

				<div class="mb-3">
					<form:label path="address" cssClass="form-label">Address:</form:label>
					<form:input path="address" id="address" cssClass="form-control"
						autocomplete="off" />
				</div><br><br>

				<div class="mb-3">
					<form:label path="city" cssClass="form-label">City:</form:label>
					<form:input path="city" id="city" cssClass="form-control"
						autocomplete="off" />
				</div><br><br>
			

		

				<div class="mb-3">
					<form:label path="state" cssClass="form-label">State:</form:label>
					<form:input path="state" id="state" cssClass="form-control"
						autocomplete="off" />
				</div><br><br>

			
					<form:label path="country" cssClass="form-label">Country:</form:label>
					<form:input path="country" id="country" cssClass="form-control"
						autocomplete="off" />
				</div><br><br>
		
	

				<div class="mb-3">
					<form:label path="phone" cssClass="form-label">Phone No.:</form:label>
					<form:input path="phone" id="phone" cssClass="form-control"
						autocomplete="off" />
				</div><br><br>
			
			<div class="d-flex justify-content-center">
				<button type="submit" class="btn"
					>
					Submit</button>
			</div>

		
	</form:form>

</body>

</html>