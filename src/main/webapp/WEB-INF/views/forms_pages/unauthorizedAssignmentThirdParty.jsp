<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <title>Unauthorized Transfer Assignment </title>
    <link href="" 
          rel="stylesheet" >
          
<link rel="stylesheet"
       type="text/css"
        href="${pageContext.request.contextPath}/CSS/Style.css">
</head>
<body>

<h3>Unauthorized Transfer/Assignment/Parting possession to third party</h3>

    <form action="RegisterServlet" method="post" onsubmit="return validateForm()">
    
          <div >
             <label >Is Vacant Plot : </label><br>  
		     <input type="radio" id="yes" name="yes" value="yes">
			  <label for="html">Yes</label>
			  <input type="radio" id="no" name="no" value="no">
			  <label for="css">No</label>
			  
		  </div>
		  
		  
		  <div class="dropdown">
		   <label >Unit</label>
			  <select name="cars" id="cars">
			  <option value="volvo">Volvo</option>
			  <option value="saab">Saab</option>
			  <option value="mercedes">Mercedes</option>
			  <option value="audi">Audi</option>
			</select>
		 </div>
			
		<div class="dropdown">
		 <label>Plot</label>
			  <select name="cars" id="cars">
			  <option value="volvo">Volvo</option>
			  <option value="saab">Saab</option>
			  <option value="mercedes">Mercedes</option>
			  <option value="audi">Audi</option>
			</select>
		</div>
		
		<div class="dropdown">
		 <label >Inspection Type</label>
		  <select name="cars" id="cars">
		  <option value="volvo">Volvo</option>
		  <option value="saab">Saab</option>
		  <option value="mercedes">Mercedes</option>
		  <option value="audi">Audi</option>
		</select>
		</div>
		
		<label >Observation Date:</label>
       <input type="date" id="date" name="date">
		
		<div class="dropdown">
		<label >Division </label>
		  <select name="cars" id="cars">
		  <option value="volvo">Volvo</option>
		  <option value="saab">Saab</option>
		  <option value="mercedes">Mercedes</option>
		  <option value="audi">Audi</option>
		</select>
		</div>
		
		<div class="dropdown">
		<label >Estate</label>
		  <select name="cars" id="cars">
		  <option value="volvo">Volvo</option>
		  <option value="saab">Saab</option>
		  <option value="mercedes">Mercedes</option>
		  <option value="audi">Audi</option>
		</select>
		</div>  
		
		<div class="dropdown">
		<label >Let Out Component</label>
		  <select name="cars" id="cars">
		  <option value="volvo">Volvo</option>
		  <option value="saab">Saab</option>
		  <option value="mercedes">Mercedes</option>
		  <option value="audi">Audi</option>
		</select>
		</div>  
		
       
       <label >Inspection Date:</label>
       <input type="date" id="date" name="date">
       
       <div >
            <label >Fresh Survey : </label>  
		    <input type="radio" id="yes" name="yes" value="yes">
		    <label for="html">Yes</label>
		    <input type="radio" id="no" name="no" value="no">
		    <label for="css">No</label>
			  
		 </div>

        <label>Name</label>
        <input type="text" id="name" name="name">

        <label>Email</label>
        <input type="email" id="email" name="email">
        <br>

        <label>Password</label>
        <input type="password" id="password" name="password">

        <button type="submit">Register</button>

    </form>

 <!-- Bootstrap JS -->
    <script
        src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js">
    </script>
</body>

</html>