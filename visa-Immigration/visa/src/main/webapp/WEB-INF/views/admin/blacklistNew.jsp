<%@ taglib uri="http://tiles.apache.org/tags-tiles" prefix="tiles" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://www.springframework.org/tags/form" prefix="form" %>
<%@ taglib uri="http://www.springframework.org/tags" prefix="spring" %> 
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>

<tiles:insertDefinition name="innerTemplate">
    <tiles:putAttribute name="body">
    	 <!--main body part starts-->
    	<div class="container">  	 
        	<div class="maindiv">
        		<div class="panel panel-default panel-style">  
		      		<div class="panel-body">
		      			<div class="tbll">
		      				<h1> ADD BLACKLISTED VISITOR</h1>  
							<br/><br/>
								<form:form action="${pageContext.request.contextPath}/admin/blacklisted" method="post" commandName="blacklistInfo" enctype="multipart/form-data">
									<div class="form-class-nw" >
									
										<!-- Field Passport Number -->
                         				<div class="form-group"> 
                         					<div id="passport_num_error" class="error_cus" style="color: red;" align="center">Invalid Passport Number.</div> 
						    				 <label class="col-sm-4 col-xs-12" for="passport_num"> Passport Number<span class="required"> *</span> </label>  
						   					 <div class="col-sm-5 col-xs-10">
						   					 	<form:input type="text" class="form-control" id="bk_passport_num" data-id="black" path="passport_num"/>
						   					 </div> 
						   				</div><!--  Field Passport Number Ends -->
						   				
						   				<!-- Field Nationality  -->
						  				<div class="form-group">
						  					<div id="nation_name_error" class="error_cus" style="color: red;" align="center">Enter Nationality </div>  
						   					<div id="botherror" class="error_cus" style="color: red;" align="center">Fill Fields </div>  
						   					 <label class="col-sm-4 col-xs-12" for="nationality">Nationality<span class="required"> *</span></label>   
						   					 <%-- <div class="col-sm-5 col-xs-10">
						   					 	<form:input type="text" class="form-control " id="nationality" path="nationality"/>
						    			 	</div>  --%>
						    			 	<div class="col-sm-5 col-xs-10">
						    					<div class="col-sm-8 col-xs-8 nation_name">
   									 				<form:input type="text"  class="form-control ui-autocomplete-input" path="countryName" id="countryname" autocomplete="off"/>  <!--countryname nationality autocomplete="off" -->
						    					</div>
						    					<div class="col-sm-4 col-xs-4 nation_code">
						             				<form:input type="text"  readonly="readonly" class="form-control" path="nationality" id="nationality"/>
						    					</div>
						    				</div>
						 				 </div><!-- Field Nationality Ends  --> 
						 				 
						 				 <!-- SurName  -->
						 				 <div class="form-group">
						  					<div id="name_error" class="error_cus" style="color: red;" align="center">Enter Sur Name </div>  
						   					 <label class="col-sm-4 col-xs-12" for="surname">Surname</label>   
						   					 <div class="col-sm-5 col-xs-10">
						   					 	<form:input type="text" class="form-control " id="surname" path="surname"/>
						    			 	</div> 
						 				 </div><!-- SurName Ends -->
						 				 
						 				  <!-- First name  -->
						 				 <div class="form-group">
						  					<div id="first_name_error" class="error_cus" style="color: red;" align="center">Enter First Name </div>  
						   					 <label class="col-sm-4 col-xs-12" for="firstName">First Name</label>   
						   					 <div class="col-sm-5 col-xs-10">
						   					 	<form:input type="text" class="form-control " id="firstName" path="firstName"/>
						    			 	</div> 
						 				 </div><!-- First name Ends -->
						 				 
						 				 <!-- Middle name  -->
						 				 <div class="form-group">
						 				 	<div id="middle_name_error" class="error_cus" style="color: red;" align="center">Enter Middle Name </div>  
						 				 
						   					 <label class="col-sm-4 col-xs-12" for="middleName">Middle Name</label>   
						   					 <div class="col-sm-5 col-xs-10">
						   					 	<form:input type="text" class="form-control " id="middleName" path="middleName"/>
						    			 	</div> 
						 				 </div><!-- Middle name Ends -->
						 				  <div class="form-group">
						 				 	<div id="middle_name_error" class="error_cus" style="color: red;" align="center">select Gender </div>  
						 				 
						   					 <label class="col-sm-4 col-xs-12" for="gender">Gender</label>   
						   					  <div class="col-sm-5 col-xs-10"><form:select class="form-control"  id="gendr" path="gender" >
						   <form:option value="no" >select</form:option> 
							    <form:option value="Male">Male</form:option>
							    <form:option value="Female">Female</form:option>
							     <form:option value="Others">Others</form:option>	 				  
							 </form:select></div>
						 				 </div>
						 				 
						 				  <!-- BlackListed Date  -->
						 				 <div id="black_dob_error" class="error_cus" style="color: red;" align="center">Enter Date of Birth</div> 
										  	<div class="form-group">  
										    	<label class="col-sm-4 col-xs-12" for="Black_listed_date"> Date of Birth </label>   
										    	<div class="col-sm-5 col-xs-10">
										    		<form:input type="text"  class="form-control datepicker"  id="quantity12" path="dob" />
										     	</div> 
										  </div><!-- BlackListed Date Ends  -->
						 				 
						 				 <!-- BlackListed Date  -->
						 				 <div id="black_date_error" class="error_cus" style="color: red;" align="center">Enter Date</div> 
										  	<div class="form-group">  
										    	<label class="col-sm-4 col-xs-12" for="Black_listed_date">BlackListed Date <span class="required"> *</span></label>   
										    	<div class="col-sm-5 col-xs-10">
										    		<form:input type="text"  class="form-control datepicker"  id="quantity11" path="blacklisted_date" />
										     	</div> 
										  </div><!-- BlackListed Date Ends  -->
										  
										  <!-- Remarks  -->
										  <div id="reason_error" class="error_cus" style="color: red;" align="center">Enter Reason</div> 
						  				  <div class="form-group">  
						    					<label class="col-sm-4 col-xs-12" for="Black_listed_reason">BlackListed Reason<span class="required"> *</span> </label>   
						    					<div class="col-sm-5 col-xs-10">
						    						<form:textarea class="form-control lg-inp" id="reason" path="blacklisted_reason"></form:textarea>
						     					</div> 
						  				  </div><!-- Remarks Ends  --> 
						  				  <br>
						  					<br>
						  				  <!-- Document upload  -->
						  				  <div class="form-group">
						   						<label class="col-sm-4 col-xs-12" for="Black_listed_reason"> Upload a Document </label>
						   						<div class="col-sm-5 col-xs-10">
						   							<input type="file" class="form-control" id="blacklisted_date" name="file" style="  border: none;padding-bottom: 45px;box-shadow: none;"/>
						     					</div> 
						   					</div> <!-- Document upload Ends  -->
						   					
						   					<div class="form-group text-center">
							  					<button type="submit" class="btn btn-primary rectborder" id="save"> Save </button>
												<a href="/visa/visa/listapplications"><button type="button" class="btn btn-primary rectborder">Cancel</button>     </a>  			    
						    				</div>
						   				
									</div><!-- form-class-nw Ends -->
								</form:form><!-- form Ends -->
		      			</div><!-- tbll Ends -->
		      		</div><!-- panel-body Ends -->
		      	</div><!-- panel Ends -->  
        	</div><!-- maindiv Ends -->
        </div><!-- container Ends -->  
        
    
      
	</tiles:putAttribute>
</tiles:insertDefinition>
    