<%@ page language="java"
contentType="text/html; charset=UTF-8"
pageEncoding="UTF-8"%>

<!DOCTYPE html>

<html>

<head>

<meta charset="UTF-8">

<title>Inspection Report</title>

<!-- Bootstrap CSS -->

<link
href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css"
rel="stylesheet">

<!-- Custom CSS -->

<link rel="stylesheet"
href="${pageContext.request.contextPath}/CSS/Style.css?v=1">
</head>

<body>

<div class="container mt-5">

 <!-- Main Box -->
 <div class="p">
   <div class="main-box">

        <!-- Tabs/Navbar -->        
        
        <div class="tab-scroll">
        <ul class="nav nav-pills flex-nowrap overflow-auto mb-3" id="pills-tab" role="tablist">
		  <li class="nav-item" role="presentation">
		    <button class="nav-link active" id="pills-home-tab" data-bs-toggle="pill" data-bs-target="#basic" type="button" role="tab" aria-controls="pills-basic" aria-selected="true">Basic Information</button>
		  </li>
		  <li class="nav-item" role="presentation">
		    <button class="nav-link" id="pills-profile-tab" data-bs-toggle="pill" data-bs-target="#inspection" type="button" role="tab" aria-controls="pills-inspection" aria-selected="false">Inspection Details</button>
		  </li>
		  <li class="nav-item" role="presentation">
		    <button class="nav-link" id="pills-contact-tab" data-bs-toggle="pill" data-bs-target="#person" type="button" role="tab" aria-controls="pills-person" aria-selected="false">Person Found At Site</button>
		  </li>
		  <li class="nav-item" role="presentation">
		    <button class="nav-link" id="pills-disabled-tab" data-bs-toggle="pill" data-bs-target="#document" type="button" role="tab" aria-controls="pills-document" aria-selected="false">Documents</button>
		  </li>
		   <li class="nav-item" role="presentation">
		    <button class="nav-link" id="pills-contact-tab" data-bs-toggle="pill" data-bs-target="#encroachment" type="button" role="tab" aria-controls="pills-encroachment" aria-selected="false">Encroachment</button>
		  </li>
		  <li class="nav-item" role="presentation">
		    <button class="nav-link" id="pills-disabled-tab" data-bs-toggle="pill" data-bs-target="#mortage" type="button" role="tab" aria-controls="pills-mortage" aria-selected="false" >Mortgage Without Permission</button>
		  </li>
		   <li class="nav-item" role="presentation">
		    <button class="nav-link" id="pills-contact-tab" data-bs-toggle="pill" data-bs-target="#unauthorizedTransfer" type="button" role="tab" aria-controls="pills-unauthorizedTransfer" aria-selected="false">Unauthorized Transfer</button>
		  </li>
		  <li class="nav-item" role="presentation">
		    <button class="nav-link" id="pills-disabled-tab" data-bs-toggle="pill" data-bs-target="#changeOfUse" type="button" role="tab" aria-controls="pills-changeofUse" aria-selected="false" >Change Of Use</button>
		  </li>
		   <li class="nav-item" role="presentation">
		    <button class="nav-link" id="pills-contact-tab" data-bs-toggle="pill" data-bs-target="#projection" type="button" role="tab" aria-controls="pills-projection" aria-selected="false">Projection Of AC Units</button>
		  </li>
		  <li class="nav-item" role="presentation">
		    <button class="nav-link" id="pills-disabled-tab" data-bs-toggle="pill" data-bs-target="#installationOfMT" type="button" role="tab" aria-controls="pills-InstallationOfMT" aria-selected="false">Installation Of Mobile Tower</button>
		  </li>
		   <li class="nav-item" role="presentation">
		    <button class="nav-link" id="pills-contact-tab" data-bs-toggle="pill" data-bs-target="#unauthorizedConstruction" type="button" role="tab" aria-controls="pills-unauthorizedConstruction" aria-selected="false">Unauthorized Construction</button>
		  </li>
		  <li class="nav-item" role="presentation">
		    <button class="nav-link" id="pills-disabled-tab" data-bs-toggle="pill" data-bs-target="#unathorizedRepair" type="button" role="tab" aria-controls="pills-unathorizedRepair" aria-selected="false" >Unauthorized Repairs</button>
		  </li>
		   <li class="nav-item" role="presentation">
		    <button class="nav-link" id="pills-contact-tab" data-bs-toggle="pill" data-bs-target="#sublet" type="button" role="tab" aria-controls="pill-sublet" aria-selected="false"> Sublet</button>
		  </li>
		  <li class="nav-item" role="presentation">
		    <button class="nav-link" id="pills-disabled-tab" data-bs-toggle="pill" data-bs-target="#submit" type="button" role="tab" aria-controls="pills-submit" aria-selected="false" >Submit</button>
		  </li>
		</ul>

    </div>
    </div>
    
    <div class="tab-content mt-3l" id="pills-tabContent">

    <!-- Basic Information -->
    <div class="tab-pane fade show active"
         id="basic"
         role="tabpanel">

        <jsp:include page="basicInfo.jsp"/>

    </div>

    <!-- Inspection Details -->
    <div class="tab-pane fade"
         id="inspection"
         role="tabpanel">

        <jsp:include page="inspection_details.jsp"/>

    </div>
</div>
    <!-- Person Found At Site -->
    <div class="tab-pane fade"
         id="person"
         role="tabpanel">
         
        <jsp:include page="person.jsp"/>

    </div>

    <!-- Documents -->
    <div class="tab-pane fade"
         id="document"
         role="tabpanel">

        <jsp:include page="documents_required.jsp"/>

    </div>
    
    <div class="tab-pane fade"
     id="encroachment"
     role="tabpanel">

    <jsp:include page="encroachment.jsp"/>

    </div>
    
     <div class="tab-pane fade"
         id="mortage"
         role="tabpanel">

        <jsp:include page="MortgageWithoutPermission.jsp"/>

    </div>
     <div class="tab-pane fade"
         id="unauthorizedTransfer"
         role="tabpanel">

        <jsp:include page="unauthorizedAssignmentThirdParty.jsp"/>

    </div>
     <div class="tab-pane fade"
         id="changeOfUse"
         role="tabpanel">

        <jsp:include page="changeOfUse.jsp"/>

    </div>
     <div class="tab-pane fade"
         id="projection"
         role="tabpanel">

        <jsp:include page="projectionOfACUnits.jsp"/>

    </div>
     <div class="tab-pane fade"
         id="installationOfMT"
         role="tabpanel">

        <jsp:include page="installationOfMt.jsp"/>

    </div>
     <div class="tab-pane fade"
         id="unauthorizedConstruction"
         role="tabpanel">

        <jsp:include page="unauthorizedConstruction.jsp"/>

    </div>
     <div class="tab-pane fade"
         id="unathorizedRepair"
         role="tabpanel">

        <jsp:include page="unauthorizedRepairs.jsp"/>

    </div>
     <div class="tab-pane fade"
         id="sublet"
         role="tabpanel">

        <jsp:include page="sublet.jsp"/>

    </div>
    <div class="tab-pane fade"
         id="submit"
         role="tabpanel">

        <jsp:include page="submit.jsp"/>

    </div>

</div>
    
</div>

<!-- Bootstrap JS -->

<script
src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js">
</script>

<!-- Custom JS -->

<script src="js/script.js"></script>

</body>

</html>