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
		      				<h1> EDIT DEPORTED VISITOR</h1>  
							<br/><br/>
								<form:form action="${pageContext.request.contextPath}/admin/deported/edit/preview/submit/${id}" method="post" commandName="deportedinfo" enctype="multipart/form-data">
									<div class="form-class-nw" >
									
										<!-- Field Passport Number -->
                         				<div class="form-group"> 
                         					<div id="passport_num_error" class="error_cus" style="color: red;" align="center">Invalid Passport Number.</div> 
						    				 <label class="col-sm-4 col-xs-12" for="passport_num"> Passport Number </label>  
						   					 <div class="col-sm-5 col-xs-10">
						   					 	<form:input type="text" class="form-control" id="bk_passport_num"  path="passport_num" readonly="true"/>
						   					 </div> 
						   				</div><!--  Field Passport Number Ends -->
						   				
						   				<!-- Field Nationality  -->
						  				<div class="form-group">
						  					<div id="nation_name_error" class="error_cus" style="color: red;" align="center">Enter Nationality </div>  
						   					 <label class="col-sm-4 col-xs-12" for="nationality">Nationality<span class="required"> *</span></label>   
						   					 <%-- <div class="col-sm-5 col-xs-10">
						   					 	<form:input type="text" class="form-control " id="nationality" path="nationality"/>
						    			 	</div>  --%>
						    			 	<div class="col-sm-5 col-xs-10">
						    					<div class="col-sm-8 col-xs-8 nation_name">
   									 				<form:input type="text"  class="form-control ui-autocomplete-input" path="countryName" id="countryname" autocomplete="off" readonly="true"/>
						    					</div>
						    					<div class="col-sm-4 col-xs-4 nation_code">
						             				<form:input type="text"  readonly="true" class="form-control" path="nationality" id="nationality"/>
						    					</div>
						    				</div>
						 				 </div><!-- Field Nationality Ends  --> 
						 				 						 				 <form:hidden path="file_name"/>
						 				 
						 				 <form:hidden path="file_name"/>
						 				 <!-- SurName  -->
						 				 <div class="form-group">
						  					<div id="first_name_error" class="error_cus" style="color: red;" align="center">Enter SurName </div>  
						   					 <label class="col-sm-4 col-xs-12" for="surname">Surname<span class="required"> *</span></label>   
						   					 <div class="col-sm-5 col-xs-10">
						   					 	<form:input type="text" class="form-control " id="surname" path="surname" readonly="true"/>
						    			 	</div> 
						 				 </div><!-- SurName Ends -->
						 				 
						 				  <!-- First name  -->
						 				 <div class="form-group">
						  					<div id="name_error" class="error_cus" style="color: red;" align="center">Enter First Name </div>  
						   					 <label class="col-sm-4 col-xs-12" for="firstName">First Name<span class="required"> *</span></label>   
						   					 <div class="col-sm-5 col-xs-10">
						   					 	<form:input type="text" class="form-control " id="firstName" path="firstName" readonly="true"/>
						    			 	</div> 
						 				 </div><!-- First name Ends -->
						 				 
						 				 <!-- Middle name  -->
						 				 <div class="form-group">
						 					<div id="middle_name_error" class="error_cus" style="color: red;" align="center">Enter Middle Name </div>  
						   					 <label class="col-sm-4 col-xs-12" for="middleName">Middle Name</label>   
						   					 <div class="col-sm-5 col-xs-10">
						   					 	<form:input type="text" class="form-control " id="middleName" path="middleName" readonly="true"/>
						    			 	</div> 
						 				 </div><!-- Middle name Ends -->
						 				 
						 				 <!-- Deportation letter issued date  -->
						 				 <div id="date_error" class="error_cus" style="color: red;" align="center">Enter Date</div> 
										  	<div class="form-group">  
										    	<label class="col-sm-4 col-xs-12" for="Black_listed_date">Deportation Letter Issued Date<span class="required"> *</span> </label>   
										    	<div class="col-sm-5 col-xs-10">
										    		<form:input type="text"  class="form-control"  id="quantity11" path="deportletter_issueddate" readonly="true" />
										     	</div> 
										  </div><!-- Deportation letter issued date Ends  -->
										  
										  	 <!-- Deportation date  -->
						 				 <div id="date_error" class="error_cus" style="color: red;" align="center">Enter Date</div> 
										  	<div class="form-group">  
										    	<label class="col-sm-4 col-xs-12" for="Black_listed_date">Deportation Date <span class="required"> *</span></label>   
										    	<div class="col-sm-5 col-xs-10">
										    		<form:input type="text"  class="form-control"  id="for_removal" path="deportation_date" readonly="true"/>
										     	</div> 
										  </div><!-- Deportation date Ends  -->
										  
										  
										  
										  <!-- Reason  -->
										  <div id="reason_error" class="error_cus" style="color: red;" align="center">Enter Reason</div> 
						  				  <div class="form-group">  
						    					<label class="col-sm-4 col-xs-12" for="Black_listed_reason">Deported Reason </label>   
						    					<div class="col-sm-5 col-xs-10">
						    						<form:textarea class="form-control lg-inp" id="reason" path="deported_reason" readonly="true"></form:textarea>
						     					</div> 
						  				  </div>
						  				  <br>
						  					<br>
						  				  <!-- Reason Ends  --> 
						  				  
						  				  	  <!-- Remarks  -->
										  <div id="remark_error" class="error_cus" style="color: red;" align="center">Enter Remark</div> 
						  				  <div class="form-group">  
						    					<label class="col-sm-4 col-xs-12" for="Black_listed_reason">Remark</label>   
						    					<div class="col-sm-5 col-xs-10">
						    						<form:textarea class="form-control lg-inp" id="remark" path="remarks" readonly="true"></form:textarea>
						     					</div> 
						  				  </div><!-- Remarks Ends  --> 
						  				  
						  				  
						  				  <br>
						  					<br>
						  				  <!-- Document upload  -->
						  				 <!--  <div class="form-group">
						   						<label class="col-sm-4 col-xs-12" for="Black_listed_reason"> Upload a Document </label>
						   						<div class="col-sm-5 col-xs-10">
						   							<input type="file" class="form-control" id="blacklisted_date" name="file" style="  border: none;padding-bottom: 45px;box-shadow: none;"/>
						     					</div> 
						   					</div> --> <!-- Document upload Ends  -->
						   					
						   						<c:if test="${deportedinfo.status==0}">
						  					
						  						 <div class="form-group">
						 				 	<div id="middle_name_error" class="error_cus" style="color: red;" align="center">Enter Middle Name </div>  
						 				 
						   					 <label class="col-sm-4 col-xs-12" for="middleName">Status</label>   
						   					 <div class="col-sm-5 col-xs-10">
						   					 	<form:input type="text" class="form-control " id="staus_black" path="" value="Deported" readonly="true"/>
						    			 	</div> 
						 				 </div>
						  					</c:if>
						  					
						  					<c:if test="${deportedinfo.status==1}">
						  					
						  						 <div class="form-group">
						 				 	<div id="middle_name_error" class="error_cus" style="color: red;" align="center">Enter Middle Name </div>  
						 				 
						   					 <label class="col-sm-4 col-xs-12" for="middleName">Status</label>   
						   					 <div class="col-sm-5 col-xs-10">
						   					 	<form:input type="text" class="form-control " id="staus_black" path="" value="Active" readonly="true"/>
						    			 	</div> 
						 				 </div>
						  					</c:if>
						   					
						   						<c:if test="${deportedinfo.status==0}">
						  					<div align="center">
						  					    <label for="chkPassport"  style="color: #263c75">
                                                 <input type="checkbox" id="chkPassport" />
                                                  Remove From Deportation
                                                </label>
						  					</div>
 						  					  
						   					 
						   					 
						   					 	 
						   					 	  <!-- BlackListed Date  -->
						   					 	  <div id="dvPassport" style="display: none"> <!--  hiding div -->
						   					 	  <!-- BlackListed Date  -->
						 				 <div id="removedate_error" class="error_cus" style="color: red;" align="center">Enter Date</div> 
										  	<div class="form-group">  
										    	<label class="col-sm-4 col-xs-12" for="Black_listed_removal_date">Deportation Removed Date<span class="required"> *</span></label>   
										    	<div class="col-sm-5 col-xs-10">
										    		<form:input type="text"  class="form-control datepicker_removing_bans"  id="removal_date" path="removal_date" />
										     	</div> 
										  </div><!-- BlackListed Date Ends  -->
										  
						   					 	 
						 				<%--  <div id="date_error" class="error_cus" style="color: red;" align="center">Enter Date</div> 
										  	<div class="form-group">  
										    	<label class="col-sm-4 col-xs-12" for="Black_listed_date">BlackList Removed Date </label>   
										    	<div class="col-sm-5 col-xs-10">
										    		<form:input type="text"  class="form-control datepicker"  id="quantity11" path="removal_date"/>
										     	</div> 
										  </div> --%><!-- BlackListed Date Ends  -->
										  
										  <!-- Remarks  -->
										  <div id="removal_reason_error" class="error_cus" style="color: red;" align="center">Enter Reason</div> 
						  				  <div class="form-group">  
						    					<label class="col-sm-4 col-xs-12" for="Black_listed_reason">Deportation Removed Reason<span class="required"> *</span> </label>   
						    					<div class="col-sm-5 col-xs-10">
						    						<form:textarea class="form-control lg-inp" id="removal_reason" path="removal_reason" ></form:textarea>
						     					</div> 
						  				  </div><!-- Remarks Ends  --> 
						  				  <br>
						  					<br>
						  					
						  					
						  				
						  					
						  					
						  				  <!-- Document upload  -->
						  				  <div class="form-group">
						   						<label class="col-sm-4 col-xs-12" for="Black_listed_reason"> Upload a Document </label>
						   						<div class="col-sm-5 col-xs-10">
						   							<input type="file" class="form-control" id="removal_file" name="file" style="  border: none;padding-bottom: 45px;box-shadow: none;"/>
						     					</div> 
						   					</div> <!-- Document upload Ends  -->
						   					
						   					<div class="form-group text-center">
							  					<button type="submit" class="btn btn-primary rectborder" data-id="${id}" id="remove_black"> Remove Deportation </button>
												<a href="/visa/admin/list/deported"><button type="button" class="btn btn-primary rectborder">Cancel</button>     </a>  			    
						    				</div>
						   					
						   					</div>
						   					
						   					</c:if>
						   					
						   					<div class="form-group text-center"  id="normal">
							  					<!-- <button type="submit" class="btn btn-primary rectborder" id="edit_deport"> Preview </button> -->
												<a href="/visa/admin/list/deported"><button type="button" class="btn btn-primary rectborder">Cancel</button>     </a>  			    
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
    