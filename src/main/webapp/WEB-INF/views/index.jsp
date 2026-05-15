<%@ page language="java"
contentType="text/html; charset=UTF-8"
pageEncoding="UTF-8"%>

<!DOCTYPE html>

<html>

<head>

<meta charset="UTF-8">

<title> Main File</title>

<!-- Bootstrap CSS -->

<link
href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css"
rel="stylesheet">

<!-- Custom CSS -->

<link rel="stylesheet"
       type="text/css"
        href="${pageContext.request.contextPath}/CSS/Style.css">

</head>

<body>

<div class="container mt-5">

<h2 class="page-title">Inspection Report</h2>
<jsp:include page="forms_pages/inspectionNav.jsp"/>

</div>

<!-- Bootstrap JS -->

<script
src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js">
</script>



</body>

</html>