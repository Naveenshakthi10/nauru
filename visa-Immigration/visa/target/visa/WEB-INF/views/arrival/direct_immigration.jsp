<%@ taglib uri="http://tiles.apache.org/tags-tiles" prefix="tiles" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://www.springframework.org/tags/form" prefix="form" %>
<%@ taglib uri="http://www.springframework.org/tags" prefix="spring" %> 

<tiles:insertDefinition name="innerTemplate">
    <tiles:putAttribute name="body">
    
    <!--main body part starts-->
    <div class="container">  	
        <div class="maindiv">    
		    <div class="panel panel-default panel-style">  
		      
		      <div class="panel-body">
		    
			    <div class="tbll">
					<h1>VISA APPLICATION ON ARRIVAL</h1>  
					<br/><br/>
					
					    <form:form action="${pageContext.request.contextPath}/arrival/directimmigration/preview" commandName="immigration" method="post"  enctype="multipart/form-data">  
					    <div class="form-class-nw">
						  
						  

					

								   <div class="form-group"> 
								    <div id="pass_error" class="error_cus" style="color: red;" align="center">Enter Passport Number</div>  
								    <label class="col-sm-4 col-xs-12" for="passportno">Passport Number<span class="required"> *</span></label>  <!-- passport_info.passport_num -->
								    <div class="col-sm-5 col-xs-10"><form:input type="text" path="passport.passport_num" class="form-control" id="arrival_passportno"/></div>  
								  </div> 
								  
								  
						 <div id="pass_issue_error" class="error_cus" style="color: red;" align="center">Enter Passport Issued Date</div>

						<div class="form-group">
                            <label class="col-sm-4 col-xs-12" for="dob">Passport Issued Date<span class="required"> *</span></label>
                            <div class="col-sm-5 col-xs-10"><div class='date' id='datetimepicker1'>
                               <form:input type='text' class="form-control datepicker_dob" path="passport.passport_issueddate" id="pass_issue" />

                            </div></div>
                          </div>
					
					
						  	
					<div id="pass_expiry_error" class="error_cus" style="color: red;" align="center">Enter Passport Expiry Date</div>
                   	<div id="pass_expiry_invalid_error" class="error_cus" style="color: red;" align="center">Enter Valid Date</div>
                    
						<div class="form-group">
                            <label class="col-sm-4 col-xs-12" for="dob">Passport Expiry Date<span class="required"> *</span></label>

                            <div class="col-sm-5 col-xs-10"><div class='date' id='datetimepicker1'>
                               <form:input type='text' class="form-control datepicker_expi passvalidation_directimmi" path="passport.passport_expirydate" id="pass_expiry" />

                            
                            </div></div>
                          </div>
                         
								  
								  
								  	<div class="form-group"> 
<!-- 									 <div id="visa_error" class="error_cus" style="color: red;" align="center">Enter Visa Number</div>  
 -->								    <label class="col-sm-4 col-xs-12" for="gender">Visa Number</label>  <!-- passport_info.nationality -->
								    <div class="col-sm-5 col-xs-10"><form:input type="text" path="" value="${visano}" name="visano" class="form-control auto_visa" id="visa_num"/></div>  
								  </div> 

		                           <div class="form-group"> 
		                   		<div id="sname_error" class="error_cus" style="color: red;" align="center">Enter Surname</div>  
								    <label class="col-sm-4 col-xs-12" for="sname">Surname<span class="required"> *</span></label>  <!--passport_info.sur_name  -->
								    <div class="col-sm-5 col-xs-10"><form:input type="text" path="passport.sur_name" class="form-control" id="sname"/></div>  
								   </div> 
								  


								  <div class="form-group">  
								   <div id="fname_error" class="error_cus" style="color: red;" align="center">Enter FirstName</div>  
								    <label class="col-sm-4 col-xs-12" for="fname">First Name<span class="required"> *</span></label>  <!--passport_info.first_name  -->
								    <div class="col-sm-5 col-xs-10"><form:input type="text" path="passport.first_name" class="form-control" id="fname"/></div> 
								    </div> 
								    

								    <div class="form-group">  
								    <label class="col-sm-4 col-xs-12" for="mname">Middle Name</label>  <!--passport_info.middle_name  -->
								    <div class="col-sm-5 col-xs-10"><form:input type="text" path="passport.middle_name" class="form-control" id="mname"/></div>  
								  </div> 

								   <div class="form-group"> 
								<div id="dob_error" class="error_cus" style="color: red;" align="center">Enter Date Of Birth</div>  
								    <label class="col-sm-4 col-xs-12" for="">Date of Birth<span class="required"> *</span></label>  
								    <div class="col-sm-5 col-xs-10"><div class=' date' id='datetimepicker1' >
					                    <form:input type='text' class="form-control datepicker_dob" path="passport.dob" id="dob" /><!--passport_info.dob  -->
				                    </div></div>
								  </div> 
                                 <form:hidden path="" value="Bussiness" id="type"/>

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

   									 				<form:input type="text"  class="form-control ui-autocomplete-input" path="passport.country_name" id="countryname" autocomplete="on"/>  <!--countryname nationality autocomplete="off" -->
						    					</div>
						    					<div class="col-sm-4 col-xs-4 nation_code">
						             				<form:input type="text"  readonly="true" class="form-control" path="passport.nationality" id="nationality" />
						    					</div>
						    				</div>
						 				 </div><!-- Field Nationality Ends  --> 
								  
								<div class="form-group" > 
						        <div id="gendr_error" class="error_cus" style="color: red;" align="center">Select Gender</div>  
						        <label class="col-sm-4 col-xs-12" for="gendr">Gender<span class="required"> *</span></label>  
						        <div class="col-sm-5 col-xs-10"><form:select class="form-control"  id="gendr" path="passport.gender">
						        <form:option value="no" >select</form:option> 
							    <form:option value="Male">Male</form:option>
							    <form:option value="Female">Female</form:option>
							    <form:option value="Others">Others</form:option>	 				  
							    </form:select></div>
						        </div> 
							
							     <%--    <div class="form-group">  
								    <label class="col-sm-4 col-xs-12" for="gender">Status</label>  <!-- passport_info.nationality -->
								    <div class="col-sm-5 col-xs-10"><form:input type="text" path="passenger.status" class="form-control" id=""/></div>  
								  </div> 
								   --%>
								  
								  <jsp:useBean id="yourNewMap" class="java.util.HashMap" scope="request"/>
									<c:set target="${yourNewMap}" property="approved" value="Immigration Cleared"/>
									<c:set target="${yourNewMap}" property="onhold" value="On hold"/>
									<c:set target="${yourNewMap}" property="rejected" value="Rejected"/>
									<c:set target="${yourNewMap}" property="override" value="Override"/>
								  
								   <div class="form-group"> 
				 		          <div id="statuss_error" class="error_cus" style="color: red;" align="center">Select Status</div>  
						           <label class="col-sm-4 col-xs-12" for="gendr">Status<span class="required"> *</span></label>  
						           <div class="col-sm-5 col-xs-10">
								    <form:select class="form-control" id="statuss" name="status1" path="passenger.status">
									   <form:option value="select"><c:out value="Select" ></c:out></form:option>
								    	<c:forEach var="status" items="${yourNewMap}">
    											<form:option value="${status.key}"><c:out value="${status.value}" ></c:out></form:option>
											</c:forEach>
									 </form:select>
								    
								    </div>  
								  </div> 
								  
								  
								  	<div class="form-group" >
					  	        <div id="type_pass_error" class="error_cus" style="color: red;" align="center">Select Type</div>  
						    <label class="col-sm-4 col-xs-12" for="gendr">Type<span class="required"> *</span></label>  
						     <div class="col-sm-5 col-xs-10"><form:select class="form-control"  id="type_pass" path="passenger.type">
							    <form:option value="0" selected="true">Select</form:option>
							    <form:option value="1">Incoming</form:option>
							    <form:option value="2">Outgoing</form:option>
							   
							 </form:select></div>
						  </div> 
						  
						 <%--   <c:out value="${immigration.passenger.flight_num}"></c:out>
								   <c:if test="${!empty passenger.flight_num }">
								   
								   <div class="form-group">  
								     <div id="flight_num_error" class="error_cus" style="color: red;" align="center">Enter Flight</div>  
								 	
								    <label class="col-sm-4 col-xs-12" for="gender">Flight Number<span class="required"> *</span></label>  <!-- passport_info.nationality -->
								    <div class="col-sm-5 col-xs-10"><form:select class="form-control"  id="flight_num" path="passenger.flight_num">
								   
								     <form:option value="" >Select Flight No.</form:option>
								     <form:option  hidden="hidden" value="${passenger.flight_num}"  selected="true" disabled="disabled" style="color:red;" >${passenger.flight_num}</form:option>                               
								    
								    </form:select></div> 	
								    </div> 
								   </c:if>	  
								   --%> 
								   
								   <%-- <c:out value="${immigration.passport.country_name}"></c:out>
								   <c:out value="${immigration.passport.nationality}"></c:out>
								   <c:out value="${passenger.flight_num}"></c:out>
								   <c:out value="${flight }"></c:out>
								   <c:if test="${empty passenger.flight_num}"> --%>
								 	<div class="form-group">  
								     <div id="flight_num_error" class="error_cus" style="color: red;" align="center">Enter Flight</div>  
								 	
								    <label class="col-sm-4 col-xs-12" for="gender">Flight Number<span class="required"> *</span></label>  <!-- passport_info.nationality -->
								    <div class="col-sm-5 col-xs-10"><form:select class="form-control"  id="flight_num" path="passenger.flight_num">
								<c:if test="${!empty flight_no}">
									 <form:option   value="${flight_no}"  selected="true"   >${flight_no}</form:option>                               
						   </c:if>
						   
						   <c:if test="${empty flight_no }">
								     <form:option value="" >Select Flight No.</form:option>
								</c:if>    
								    </form:select></div> 	
								    </div> 
								<%--   </c:if> --%>
								
						
				<%--   <form:hidden path="passport.country_name"/>
					<form:hidden path="passenger.flight_num"/> --%>
										<div class="form-group lg-inp">  
						    <label class="col-sm-4 col-xs-12" for="remarks">Officer</label>  
						    <div class="col-sm-5 col-xs-10"><form:input type="text" class="form-control" id="officer" path="passenger.checking_officer" value="${user.name}" readonly="true"></form:input>  
						  </div>
								</div>
						   
						    <div class="form-group lg-inp">  
						    <label class="col-sm-4 col-xs-12" for="remarks">Remarks</label>  
						    <div class="col-sm-5 col-xs-10"><form:textarea class="form-control lg-inp" id="remarks" path="passenger.reason"></form:textarea>  
						  </div>
								</div>
								
							<%-- 	
								 <c:if test="${!empty pasenger.document_upload}">
						  			   <div class="form-group">  
						    					<label class="col-sm-4 col-xs-12" for="Black_listed_reason">Document </label>   
						    					<div class="col-sm-5 col-xs-10">
						    						<form:input class="form-control" id="direct_immi_view_doc" path="" readonly="true"></form:input>
						     					</div> 

						     					 <div class="col-sm-2 col-xs-2">
												<a class="passenger_doc" id="direct_immi_doc" href="#"> 
													<img width="30" height="30" style="max-width: inherit;" alt="" data-toggle="modal" data-target="#myModal_${immigration.passenger.id}" class="img-thumbnail" src="/visa/resources/images/view.png">
												</a>
												</div>
						     		 
						  				  </div> 
						  					
						  					
						  		 </c:if>
						  					 
						  					<!-- Document view starts -->
						  	
						   	<div class="modal fade" id="myModal_${immigration.passenger.id}" tabindex="-1" role="dialog" aria-labelledby="myModalLabel" aria-hidden="true">
						         <div class="modal-dialog" style="width:70%; height:90%">
						           <div class="modal-content">
						             <div class="modal-header">
						               <button type="button" class="close" data-dismiss="modal"><span aria-hidden="true">&times;</span><span class="sr-only">Close</span></button>              
						             </div>
						             <div class="modal-body" id="direct_immi_doc_append">
					             </div>
						           
						           </div>
						         </div>
                             </div> 
						   				<!-- Document view ends	  -->
								
								 --%>
								 
							<form:hidden value="Business" path="" id="visa-type"/>	 
								 
								 <c:if test="${!empty immigration.passenger.documentupload}">
						  					 <div id="reason_error" class="error_cus" style="color: red;" align="center">Enter Reason</div> 
						  				  <div class="form-group">  
						    					<label class="col-sm-4 col-xs-12" for="Black_listed_reason">Document </label>   
						    					<div class="col-sm-5 col-xs-10">
						    						<form:input class="form-control" id="blacklist_view_doc" path="passenger.documentupload" readonly="true"></form:input>
						     					</div> 

						     		 <div class="col-sm-2 col-xs-2">
												<a class="passenger_doc" id="blacklist_view_document" href="#"> 
													<img width="30" height="30" style="max-width: inherit;" alt="" data-toggle="modal" data-target="#myModal_" class="img-thumbnail" src="/visa/resources/images/view.png">
												</a>
												</div>
						  				  </div>
						  					
						  					
						  		</c:if>
								<div class="modal fade" id="myModal_" tabindex="-1" role="dialog" aria-labelledby="myModalLabel" aria-hidden="true">
						         <div class="modal-dialog" style="width:70%; height:90%">
						           <div class="modal-content"  >
						             <div class="modal-header">
						               <button type="button" class="close" data-dismiss="modal"><span aria-hidden="true">&times;</span><span class="sr-only">Close</span></button>              
						             </div>
						             <div class="modal-body" id="blacklist_view_document_append" ><!-- style="width:100%; height:75%" -->
<%-- 						               <img src="${pageContext.request.contextPath}/resources/images/${blacklistInfo.file_name }" id="imagepreview_${blacklistInfo.id}" style="width:100%;height:300px;">
 --%>						             </div>
						           
						           </div>
						         </div>
                             </div>
								
								<form:hidden path="passenger.id"/>
								 <!-- Document upload  -->
								 
								 <%--  <c:if test="${empty immigration.passenger.documentupload}">  --%>
						  				  <div class="form-group">
						   						<label class="col-sm-4 col-xs-12" for="Black_listed_reason"> Upload a Document </label>
						   						<div class="col-sm-5 col-xs-10">
						   							<input type="file" class="form-control" id="immmi_file" name="file" style="  border: none;padding-bottom: 45px;box-shadow: none;"/>
						     					</div> 
						   					</div> <!-- Document upload Ends  -->
						   					<%--  </c:if>  --%>
                                           <br>
						<div class="form-group text-center">
							  <button type="submit" class="btn btn-primary rectborder" id="direct_submit">Preview</button>
							<a href="/visa/visa/search">  <button type="button" class="btn btn-primary rectborder" id="">Cancel</button></a>       			    
						    </div>
						    </div>
						</form:form>				
			    </div> 
			    </div>  
            </div>
        </div>
    </div>  
    <!--main body part**ends-->
    </tiles:putAttribute>.
</tiles:insertDefinition>