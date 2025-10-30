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
		      
		      <div class="panel-body-border-black">
		    
			    <div class="tbll">
					<h1>VISA APPLICATION ON ARRIVAL PREVIEW</h1>  
					<br/><br/>
					
					    <form:form action="${pageContext.request.contextPath}/arrival/directimmigration/preview/submit" commandName="immigration" method="post" enctype="multipart/form-data">  
					    <div class="form-class-nw">
						  
						  
                                  <form:hidden path="passenger.passport_id"/>
                                  <form:hidden path="passenger.visa_id"/>
                                 
					

								   <div class="form-group">  
								    <label class="col-sm-4 col-xs-12" for="passportno">Passport Number</label>  <!-- passport_info.passport_num -->
								    <div class="col-sm-5 col-xs-10"><form:input type="text" path="passport.passport_num" class="form-control preview-style" id="arrival_passportno" readonly="true"/></div>  
								  </div> 
								  
								    <div class="form-group">
                            <label class="col-sm-4 col-xs-12" for="dob">Passport Issued Date</label>
                            <div class="col-sm-5 col-xs-10"><div class='date' id='datetimepicker1'>
                               <form:input type='text' class="form-control preview-style" path="passport.passport_issueddate" id="pass_issue" readonly="true" />

                            </div></div>
                          </div>
					
					
					   <div class="form-group">
                            <label class="col-sm-4 col-xs-12" for="dob">Passport Expiry Date</label>
                            <div class="col-sm-5 col-xs-10"><div class='date' id='datetimepicker1'>
                               <form:input type='text' class="form-control preview-style" path="passport.passport_expirydate" id="pass_expiry" readonly="true" />
                                 </div></div>
                          </div>
								  
								  
								  	<div class="form-group">  
								    <label class="col-sm-4 col-xs-12" for="gender">Visa Number</label>  <!-- visainfo.visa_number -->
								    <div class="col-sm-5 col-xs-10"><form:input type="text" path="" value="${visano}" name="visa_num" class="form-control preview-style" id="visa_num" readonly="true"/></div>  
								  </div> 

		                           <div class="form-group">  
								    <label class="col-sm-4 col-xs-12" for="sname">Surname</label>  <!--passport_info.sur_name  -->
								    <div class="col-sm-5 col-xs-10"><form:input type="text" path="passport.sur_name" class="form-control preview-style" id="sname" readonly="true"/></div>  
								   </div> 
								  


								  <div class="form-group">  
								    <label class="col-sm-4 col-xs-12" for="fname">First Name</label>  <!--passport_info.first_name  -->
								    <div class="col-sm-5 col-xs-10"><form:input type="text" path="passport.first_name" class="form-control preview-style" id="fname" readonly="true"/></div> 
								    </div> 
								    

								    <div class="form-group">  
								    <label class="col-sm-4 col-xs-12" for="mname">Middle Name</label>  <!--passport_info.middle_name  -->
								    <div class="col-sm-5 col-xs-10"><form:input type="text" path="passport.middle_name" class="form-control preview-style" id="mname" readonly="true"/></div>  
								  </div> 

								   <div class="form-group">  
								    <label class="col-sm-4 col-xs-12" for="">Date of Birth</label>  
								    <div class="col-sm-5 col-xs-10"><div class=' date' id='datetimepicker1' >
					                    <form:input type='text' class="form-control preview-style" path="passport.dob" readonly="true"/><!--passport_info.dob  -->
				                    </div></div>
								  </div> 
								 
						    <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="nationality">Nationality</label>  
						    <div class="col-sm-5 col-xs-10">
						    	<div class="col-sm-8 col-xs-8 nation_name">
   									 <form:input type="text" class="form-control preview-style" id="nationality" path="passport.country_name"  readonly="true"/>
						    	</div>
						    	<div class="col-sm-4 col-xs-4 nation_code">
						             <form:input type="text" class="form-control preview-style" id="nationality_code" path="passport.nationality" readonly="true" />
						    	</div>
						    </div>    <!-- onblur="this.value=removeSpaces(this.value)" -->
						   	
						  </div> 
								  
								   <div class="form-group" >  
						    <label class="col-sm-4 col-xs-12" for="gendr">Gender</label>  
						     <div class="col-sm-5 col-xs-10"><form:input class="form-control preview-style"  id="gendr" path="passport.gender" readonly="true"></form:input>
						   </div>
						  </div> 
							
							<div class="form-group">  
								    <label class="col-sm-4 col-xs-12" for="gender">Status</label>  <!-- passport_info.nationality -->
								    <div class="col-sm-5 col-xs-10"><form:input type="text" path="passenger.status" class="form-control preview-style" id="status" readonly="true"/></div>  
								  </div> 	  
								  
								 	<div class="form-group">  
								    <label class="col-sm-4 col-xs-12" for="gender">Flight Number</label>  <!-- passport_info.nationality -->
								    <div class="col-sm-5 col-xs-10"><form:input type="text" path="passenger.flight_num" class="form-control preview-style" id="flight_num" name="flight_no" readonly="true"/></div>  
								  </div> 	 
			
								  <c:if test="${immigration.passenger.type == 1 }" >


								  <c:set var="type" value="Incomming"></c:set>
								  </c:if>
								    <c:if test="${immigration.passenger.type == 2 }" >
								  <c:set var="type" value="Outgoing"></c:set>
								  </c:if>
								  
								  <c:set value="${immigration.passenger.flight_num}" var="flight_nooo" ></c:set>
								  <form:hidden path="" value="${flight_nooo }" name="flight_noo"/>
								  
							<div class="form-group" >  
						    <label class="col-sm-4 col-xs-12" for="gendr">Type</label>  

						     <div class="col-sm-5 col-xs-10"><form:input type="text" path="" value="${type}" class="form-control preview-style" readonly="true"/></div>
						  </div> 
						  <form:hidden path="passenger.type"/>
						  
						    
						    <div class="form-group lg-inp">  
						    <label class="col-sm-4 col-xs-12" for="remarks">Officer</label>  
						    <div class="col-sm-5 col-xs-10"><form:input type="text" class="form-control preview-style" id="remarks" path="passenger.checking_officer" value="${user.name}" readonly="true"></form:input>  
						  </div>
								</div>
						  
						  
						  
						  	<c:if test="${!empty immigration.passenger.documentupload}">
						  					 <div id="reason_error" class="error_cus" style="color: red;" align="center">Enter Reason</div> 
						  				  <div class="form-group">  
						    					<label class="col-sm-4 col-xs-12" for="Black_listed_reason">Document </label>   
						    					<div class="col-sm-5 col-xs-10">
						    						<form:input class="form-control preview-style" id="blacklist_view_doc" path="passenger.documentupload" readonly="true"></form:input>
						     					</div> 
<%-- 						     			 <img src="<c:url value="/resources/images/view.png"></c:url>" class="img-thumbnail" alt="" width="30" height="30" style="max-width: inherit;">
 --%>						     			<%-- <a href="#"  data-toggle="modal" data-target="#myModal_${blacklistInfo.id }"> <!-- View Image --> <img src="<c:url value="/resources/images/view.png"></c:url>" class="img-thumbnail" alt="" width="30" height="30" style="max-width: inherit;"></a></td>
						     		 --%>
						     		 <div class="col-sm-2 col-xs-2">
												<a class="passenger_doc" id="blacklist_view_document" href="#"> 
													<img width="30" height="30" style="max-width: inherit;" alt="" data-toggle="modal" data-target="#myModal_${immigration.passenger.id }" class="img-thumbnail" src="/visa/resources/images/view.png">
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
						  
						  
						    <div class="form-group lg-inp">  
						    <label class="col-sm-4 col-xs-12" for="remarks">Remarks</label>  
						    <div class="col-sm-5 col-xs-10"><form:textarea class="form-control lg-inp preview-style" id="remarks" path="passenger.reason" readonly="true"></form:textarea>  
						  </div>
								</div>
								
								
								<%--  <form:hidden path="passport.country_name"/>
								 <form:hidden path="passenger.flight_num"/> --%>
								<%--  <c:out value="${passport.id }"></c:out>
								 <c:out value="${passport.passport_number}"></c:out>
								 <c:out value="${immigration.passenger.id}"></c:out>
								 --%>
								 <form:hidden path="passenger.id"/>
<br>
									
						<div class="form-group text-center" id="">
							  <button type="submit" class="btn btn-primary rectborder" name="dir_submit" id="">Submit</button><!-- direct_submit -->
                          <!--  <a href="javascript:history.go(-1)">  -->
                          <button type="submit" class="btn btn-primary rectborder" value="editarrival" name="edit_arrival"  id="">Edit</button><!--edit_arrival   onclick="window.location.href='/visa/arrival/directimmigration/${id}'"-->
                           <!--  </a>  --> 						    </div>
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