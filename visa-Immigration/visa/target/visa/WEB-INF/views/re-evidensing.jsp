<%@ taglib uri="http://tiles.apache.org/tags-tiles" prefix="tiles" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://www.springframework.org/tags/form" prefix="form" %>
<%@ taglib uri="http://www.springframework.org/tags" prefix="spring" %> 
<%@ taglib uri = "http://java.sun.com/jsp/jstl/functions" prefix = "fn" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>


<tiles:insertDefinition name="innerTemplate">
    <tiles:putAttribute name="body">
    
  
    <!--main body part starts-->
    <div class="container">  	   
		    <div class="panel panel-default panel-style">  
		      
		      <div class="panel-body">  
		    
			    <div class="tbll">
					<h1>RE-EVIDENCING OF VISA</h1>  
					<br/>
					<br/>
				<%-- 	<c:out value="${aid }"></c:out> --%>
				      <form:form action="${pageContext.request.contextPath}/renewal/re-evidensing1/${aid}/preview?param=${search_value}&visaid=${visaid}&passid=${passid}"  method="post" commandName="reevidence" enctype="multipart/form-data" >    <!-- enctype="multipart/form-data" -->
					
					
					    	<div class="form-class-nw">
					    	
					    	 <div class="field-errors">
					    	<label class="col-sm-4 col-xs-12"></label >
					    	<span class="col-sm-5 col-xs-10"><form:errors path="reevidence_requestdate" cssClass="error"/></span></div>
					    	
							<div id="request_error" class="error_cus" style="color: red;" align="center">Enter Date</div>
					    	
					    	 <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="visa-rq-received">Re-Evidence Request Received  <span class="required"> *</span></label>  
						    <div class="col-sm-5 col-xs-10"><div class='date' id='datetimepicker1'>
			                    <form:input type='text' class="form-control datepicker_max" path="reevidence_requestdate" id="quanti"/>
			                    
			                   <!--  <span class="input-group-addon"><span class="glyphicon glyphicon-calendar"></span>
			                    </span> -->
		                    </div></div>
		                   
		                   <form:hidden value="Business" path="" class="form-control" id="visa-type"/>  
		                       
						  </div> 
						  
						   <div class="field-errors">
					    	<label class="col-sm-4 col-xs-12"></label >
					    	<span class="col-sm-5 col-xs-10"><%-- <form:errors path="passport_info.passport_num" cssClass="error"/> --%></span></div> 
							
							  <div id="pass_error" class="error_cus" style="color: red;" align="center">Enter Passport Number</div>
						 
						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="passportno">New Passport Number <span class="required"> *</span></label>  
						    <div class="col-sm-5 col-xs-10"><form:input path="passport_info.passport_num" onblur="this.value=removeSpaces(this.value)" type="text" class="form-control" id="newpassportno" /></div>  
						 	
						  </div> 
						 
						
				          <form:hidden path="re_visaid"/>
				           <form:hidden path="re_passid"/>
				          <form:hidden path="passport_info.id"/>
						 <form:hidden path="visainfo.id"/>
						 
						 
                        
						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="passportno">Old Passport Number</label>  
						    <div class="col-sm-5 col-xs-10"><form:input type="text" class="form-control" value="${passport_info.passport_num}"  id="passportno" path="" readonly="true" />  
						  </div> </div>
								 						  <div id="sname_error" class="error_cus" style="color: red;" align="center">Enter Sur Name</div>
						  
     
                          <c:if test="${ empty reevidence.passport_info.sur_name }">
     
						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="sname">Surname<span class="required"> *</span></label>  
						    <div class="col-sm-5 col-xs-10"><form:input type="text" value="${passport_info.sur_name}" class="form-control" id="rsname" path="passport_info.sur_name"  />  
						  </div></div> 
						  
						  </c:if>
						  
						      <c:if test="${! empty reevidence.passport_info.sur_name }">
     
						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="sname">Surname<span class="required"> *</span></label>  
						    <div class="col-sm-5 col-xs-10"><form:input type="text"  class="form-control" id="rsname" path="passport_info.sur_name"  />  
						  </div></div> 
						  
						  </c:if>
						  
						  
						  
						    <c:if test="${ empty reevidence.passport_info.first_name }">
						  
						 	<div id="fname_error" class="error_cus" style="color: red;" align="center">Enter First Name</div>
						  
                          
						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="fname">First Name<span class="required"> *</span></label>  
						    <div class="col-sm-5 col-xs-10"><form:input type="text" value="${passport_info.first_name}" class="form-control"  id="rfname" path="passport_info.first_name" /></div></div>  
						    </c:if>
						    
						    	<div id="fname_error" class="error_cus" style="color: red;" align="center">Enter First Name</div>
						    
						        <c:if test="${ ! empty reevidence.passport_info.first_name }">
                          
						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="fname">First Name<span class="required"> *</span></label>  
						    <div class="col-sm-5 col-xs-10"><form:input type="text"  class="form-control"  id="rfname" path="passport_info.first_name" /></div></div>  
						    </c:if>
						    
						    
						    
						     <c:if test="${ empty reevidence.passport_info.middle_name }">

						    <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="mname">Middle Name</label>  
						    <div class="col-sm-5 col-xs-10"><form:input type="text" class="form-control" value="${passport_info.middle_name}" id="mname" path="passport_info.middle_name"  />  
						  </div> </div>
						  
						  </c:if>
						  
						   
						     <c:if test="${! empty reevidence.passport_info.middle_name }">

						    <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="mname">Middle Name</label>  
						    <div class="col-sm-5 col-xs-10"><form:input type="text" class="form-control"  id="mname" path="passport_info.middle_name"  />  
						  </div> </div>
						  
						  </c:if>
						  
						  
						     
						  
<!-- 						  <div id="addr_error" class="error_cus" style="color: red;" align="center">Enter Address</div>
 -->						  
						 
						  <c:if test="${ empty reevidence.passport_info.address }">

						  <div class="form-group lg-inp">  
						    <label class="col-sm-4 col-xs-12" for="addr">Address</label>  
						   <div class="col-sm-5 col-xs-10"><textarea   class="form-control lg-inp" id="raddr" >${passport_info.address }</textarea>
						  
						  </div></div> 
						  <br/>
						 
						  <form:hidden path="passport_info.address" id="newaddr" /> 
						 
						 </c:if>
						 
						  <c:if test="${!empty reevidence.passport_info.address }">
						  
						    <div class="form-group lg-inp">  
						    <label class="col-sm-4 col-xs-12" for="addr">Address<span class="required"> *</span></label>  
						   <div class="col-sm-5 col-xs-10"><form:textarea   class="form-control lg-inp" id="raddr" path="passport_info.address" ></form:textarea>
						  
						  </div></div> 
						  <br/>
						  
						  </c:if>
						 

						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="phno">Phone Number</label>  
						    <div class="col-sm-5 col-xs-10"><form:input type="text" class="form-control" id="phno" value="${applicant.phone}" path="" readonly="true"/>  
						  </div></div> 
						  
						  <div id="email_error" class="error_cus" style="color: red;" align="center">Update Email</div>

						   <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="emailid">Email ID<span class="required"></span></label>   
						    <div class="col-sm-5 col-xs-10"><form:input type="email" class="form-control" value="${applicant.email}" id="emailid" path="" readonly="true"/>  
						  </div></div> 
						  
						   <fmt:formatDate value="${passport_info.dob}" pattern="dd-MMM-yyyy" var="dob" />
						  <!-- PERSONAL DATA UPDATE -->
						<div class="form-group text-center">
							  <button data-target="#personalupdate" data-toggle="modal" id="view-hist" class="btn btn-link" type="button">Update</button>							
						    </div>
						    
						<!-- THE POPUP -->
						<!-- Modal -->
									<div id="personalupdate" class="modal fade" role="dialog">
									  <div class="modal-dialog">
									
									    <!-- Modal content-->
									    <div class="modal-content">
									      <div class="modal-header">
									        <button type="button" class="close" data-dismiss="modal">&times;</button>
									        <h4 class="modal-title">Personal Data</h4>
									      </div>
									      <div class="modal-body">
									      
									      	<div class="form-group">  
										    <label class="col-sm-4 col-xs-12" for="phno">Phone Number</label>  
										    <div class="col-sm-5 col-xs-10"><form:input type="text" class="form-control" id="u_phno" value="${applicant.phone}" path="" />  
										  </div></div> 
									<div id="uemail_error" class="error_cus" style="color: red;" align="center"> Invalid Email </div>		  
										  
									        <div class="form-group">  
											    <label class="col-sm-4 col-xs-12" for="emailid">Email ID<span class="required"></span></label>   
											    <div class="col-sm-5 col-xs-10"><form:input type="email" class="form-control" value="${applicant.email}" id="u_emailid" path="" />  
											  </div></div> 
										 	<div class="form-group">  
										    <label class="col-sm-4 col-xs-12" for="dob">Date of Birth</label>  
										 	    <div class="col-sm-5 col-xs-10"><div class='date' id='datetimepicker1'>
							                    <form:input value="${dob}" path=""  type="text"  class="form-control datepicker_dob" id="u_dob" />
							                 
						                    </div></div>
										  </div> 
										              <c:if test="${empty reevidence.passport_info.gender}">
							                	      <form:hidden  path="" value="${passport_info.gender}" id="u_gender"></form:hidden>
							                	      </c:if>
							                	      <c:if test="${!empty reevidence.passport_info.gender}">
							                	      <form:hidden  path="" value="${reevidence.passport_info.gender}" id="u_gender"></form:hidden>
							                	      </c:if>
							                	      
										  
										  
									      </div>
									      <div class="modal-footer">
									      	<button type="button" class="btn btn-primary update_personal_data" data-id="${aid }">Submit</button> 
									        <button type="button" class="btn btn-default" data-dismiss="modal">Close</button>
									      </div>
									    </div>
									
									  </div>
									  </div>
							<!-- ENDS -->
						   
						   
						   
						    <div class="field-errors">
					    	<label class="col-sm-4 col-xs-12"></label >
					    	<span class="col-sm-5 col-xs-10"><%-- <form:errors path="passport_info.gender" cssClass="error"/> --%></span></div>
    
						  <div id="gender_error" class="error_cus" style="color: red;" align="center">Select Gender</div>
						   
						    <div class="form-group" >  
						    <label class="col-sm-4 col-xs-12" for="gendr">Gender</label>  
						     <div class="col-sm-5 col-xs-10"><form:select class="form-control"  id="rgendr" path="passport_info.gender">
						        <%-- <form:option value="no" >select</form:option>  --%>
							    <form:option value="Male">Male</form:option>
							    <form:option value="Female">Female</form:option>
							    <form:option value="Others">Others</form:option>	 				  
							 </form:select></div>
						  </div> 
						   
						   <fmt:formatDate value="${passport_info.dob}" pattern="dd-MMM-yyyy" var="dob" />
										 
						<%-- <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="dob">Date of Birth</label>  
						 	    <div class="col-sm-5 col-xs-10"><div class='date' id='datetimepicker1'>
			                    <form:input value="${dob}" path=""  type="text"  class="form-control" id="" readonly="true" />
			                 
		                    </div></div>
						  </div>   --%>
						  
						     <c:if test="${ empty reevidence.passport_info.dob }">
						     
						  <div id="dob_error" class="error_cus" style="color: red;" align="center">Enter Date of Birth</div>
						     


						    <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="dob">Date of Birth<span class="required"> *</span></label>  
						    <div class="col-sm-5 col-xs-10"><form:input type="text" class="form-control datepicker_dob" value="${dob}" id="dob" path="passport_info.dob"  />  
						  </div> </div>
						  
						  </c:if>
						  
						   
						     <c:if test="${! empty reevidence.passport_info.dob }">

						    <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="mname">Date of Birth<span class="required"> *</span></label>  
						    <div class="col-sm-5 col-xs-10"><form:input type="text" class="form-control datepicker_dob"  id="dob" path="passport_info.dob"  />  
						  </div> </div>
						  
						  </c:if>
						  

						  
						  
						  	  
						  <div class="field-errors">
					    	<label class="col-sm-4 col-xs-12"></label >
					    	<span class="col-sm-5 col-xs-10"><%-- <form:errors path="passport_info.nationality" cssClass="error"/> --%></span></div>
                        <div id="nation_error" class="error_cus" style="color: red;" align="center">Enter Nationality</div>
                           
                            <c:if test="${empty reevidence.passport_info.nationality || empty reevidence.passport_info.country_name}">
                      
						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="nationality">Nationality<span class="required"> *</span></label>  
						    <div class="col-sm-5 col-xs-10">
						    	<div class="col-sm-8 col-xs-8 nation_name">
   									 <form:input type="text" class="form-control" value="${passport_info.country_name}" id="nationality" path="passport_info.country_name"  />
						    	</div>
						    	<div class="col-sm-4 col-xs-4 nation_code">
						             <form:input type="text" class="form-control" value="${passport_info.nationality}" id="nationality_code" path="passport_info.nationality"  readonly="true"/>
						    	</div>
						    </div>    <!-- onblur="this.value=removeSpaces(this.value)" -->
						   	
						  </div> 
						  
						  </c:if>
						  
						   <c:if test="${! empty reevidence.passport_info.country_name}">
                      
						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="nationality">Nationality<span class="required"> *</span></label>  
						    <div class="col-sm-5 col-xs-10">
						    	<div class="col-sm-8 col-xs-8 nation_name">
   									 <form:input type="text" class="form-control"  id="nationality" path="passport_info.country_name"  />
						    	</div>
						    	<div class="col-sm-4 col-xs-4 nation_code">
						             <form:input type="text" class="form-control"  id="nationality_code" path="passport_info.nationality"  />
						    	</div>
						    </div>    <!-- onblur="this.value=removeSpaces(this.value)" -->
						   	
						  </div> 
						  
						  </c:if>
						  
					   <c:if test="${!empty reevidence.passport_info.passport_issueddate}">

						  	<div id="pass_issue_error" class="error_cus" style="color: red;" align="center">Enter Passport Issued Date</div>

						<div class="form-group">
                            <label class="col-sm-4 col-xs-12" for="dob">Passport Issued Date<span class="required"> *</span></label>
                            <div class="col-sm-5 col-xs-10"><div class='date' id='datetimepicker1'>
                               <form:input type='text' class="form-control datepicker_dob" path="passport_info.passport_issueddate" id="pass_issue" />

                            </div></div>
                          </div>
					
					  </c:if>
					  
					   <fmt:formatDate value="${passport_info.passport_issueddate}" var="formattedDate" 
                                type="date" pattern="dd-MMM-yyyy" />
					   <fmt:formatDate value="${passport_info.passport_expirydate}" var="formattedDate2" 
                                type="date" pattern="dd-MMM-yyyy" />  
					
					  <c:if test="${empty reevidence.passport_info.passport_issueddate}">

						  	<div id="pass_issue_error" class="error_cus" style="color: red;" align="center">Enter Passport Issued Date</div>

						<div class="form-group">
                            <label class="col-sm-4 col-xs-12" for="dob">Passport Issued Date<span class="required"> *</span></label>
                            <div class="col-sm-5 col-xs-10"><div class='date' id='datetimepicker1'>
                               <form:input type='text' class="form-control datepicker_dob" value="${formattedDate}" path="passport_info.passport_issueddate" id="pass_issue" />

                            </div></div>
                          </div>
					
					  </c:if>
					
					
					
				   <c:if test="${!empty reevidence.passport_info.passport_expirydate}">
					
						  	
					<div id="pass_expiry_error" class="error_cus" style="color: red;" align="center">Enter Passport Expiry Date</div>
                   	<div id="pass_expiry_invalid_error" class="error_cus" style="color: red;" align="center">Enter Valid Date</div>
                    
						<div class="form-group">
                            <label class="col-sm-4 col-xs-12" for="dob">Passport Expiry Date<span class="required"> *</span></label>
                            <div class="col-sm-5 col-xs-10"><div class='date' id='datetimepicker1'>
                               <form:input type='text' class="form-control datepicker_min passvalidation_rev" path="passport_info.passport_expirydate" id="pass_expiry" />

                            </div></div>
                          </div>
					
						  </c:if>
						  
						   <c:if test="${empty reevidence.passport_info.passport_expirydate}">
					
						  	
					<div id="pass_expiry_error" class="error_cus" style="color: red;" align="center">Enter Passport Expiry Date</div>
                   	<div id="pass_expiry_invalid_error" class="error_cus" style="color: red;" align="center">Enter Valid Date</div>
                    
						<div class="form-group">
                            <label class="col-sm-4 col-xs-12" for="dob">Passport Expiry Date<span class="required"> *</span></label>
                            <div class="col-sm-5 col-xs-10"><div class='date' id='datetimepicker1'>
                               <form:input type='text' class="form-control datepicker_min passvalidation_rev" value="${formattedDate2}" path="passport_info.passport_expirydate" id="pass_expiry" />

                            </div></div>
                          </div>
					
						  </c:if>
						  
						  
						  
						 <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="visa-no">Visa Number</label>  
						    <div class="col-sm-5 col-xs-10"><form:input type="text" value="${visainfo.visa_number}" path="" class="form-control" id="visa-no" readonly="true"/>  
						  </div> </div>  
						 <form:hidden path="visainfo.visa_number"/>
						  
						  
					<%-- old	  
						  <div class="field-errors">
					    	<label class="col-sm-4 col-xs-12"></label >
					    	<span class="col-sm-5 col-xs-10"></span></div>
					    	
					    	
					    	  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="visa-rq-received">Passport Issued Date</label>  
						    <div class="col-sm-5 col-xs-10"><div class='date' id='datetimepicker1'>
			                    <form:input type='text' class="form-control datepicker" path="passport_info.passport_issueddate" id="quantit"/>
			                    
			                  
		                    </div></div>
		                   
						  </div> 

                            <div class="field-errors">
					    	<label class="col-sm-4 col-xs-12"></label >
					    	<span class="col-sm-5 col-xs-10"></span></div>
    
                      
						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="arrival-calnd-date">Passport Expiry Date</label>  
						    <div class="col-sm-5 col-xs-10"><div class='date' id='datetimepicker1'>
			                    <form:input type='text' class="form-control datepicker_min" path="passport_info.passport_expirydate" id="quantity2" />
			                   
			                    </span> 
			                   
		                    </div></div>
						  </div>  --%>
						  
						  	 
				           <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="officer-name">Officer Name</label>  
						   <div class="col-sm-5 col-xs-10"> <form:input type="text" class="form-control" id="officer-name" value="${username}" path="officer_name" readonly="true"/>  
						  </div> </div>

						  <div class="form-group lg-inp">  
						    <label class="col-sm-4 col-xs-12" for="remarks">Remarks</label>  
						    <div class="col-sm-5 col-xs-10"><form:textarea class="form-control lg-inp" id="remarks" path="remarks"></form:textarea>  
						  </div>
						 
						  </div> 
						  
						
							  <c:choose>
						  
						  
						  <c:when test="${!empty lastupdated}">
						  
						
						  
						 <%--  <c:when test="${!empty lastupdated }"> --%>
						  
						 <%--  <c:out value="hello"></c:out> --%>
						   <div class="form-group lg-inp">  
						<label class="col-sm-4 col-xs-12" for="">Last Updated Details</label> 
						    <div class="col-sm-5 col-xs-10"><textarea  class="form-control lg-inp" id="remarks" readonly="true">${lastupdated}</textarea> 
						  </div></div> 
						  
				<form:hidden path="remark_details" value="${lastupdated}"/>
						  
						 
						  </c:when>
						  
						
						 <c:otherwise>
					
						   <div class="form-group lg-inp">  
						<label class="col-sm-4 col-xs-12" for="">Last Updated Details</label> 
						    <div class="col-sm-5 col-xs-10"><textarea class="form-control lg-inp" id="remarks" readonly="true">Officer:${username} Date:${date}</textarea> 
						  </div></div> 
						  
					<form:hidden path="remark_details" value="Officer:${username} Date:${date}"/>
						  
						</c:otherwise>
						
						</c:choose>
						  

			 
                          <!--  DOCUMENTS VIEW -->
                           
                           
                           	
                           	  
						  <c:if test="${!empty docs }">
						  
                           <div class="form-group" align="center" ><label class="form-control preview-style"  style="color: #263c75"    for="">Re-Evidence Documents</label> </div>
						  
						  
						  	<c:forEach items="${docs}" var="document" varStatus="loop">
						  		<%-- ${document.doc_type }  ${document.file_name }  --%>
						  	    <c:set var="name" value="${document.file_name}"></c:set>
						  		<c:set value="${fn:substringAfter(name, '.')}" var="final2"></c:set>
						  		
						  		
						  		
						  		<div class="form-group" >  
						   <label class="col-sm-4 col-xs-12" for="pay-receipt"> ${document.doc_type }</label>  
						   <div class="col-sm-5 col-xs-10"><form:input type="text" path="" value="${ document.file_name}" class="form-control" id="pay-receipt" readonly="true"/>  
						   </div> 
						  	<!-- Icon -->
						   <div class="col-sm-2 col-xs-2">
					              <a href="#" id="pop_${loop.index }"> 
					              
					                  <c:choose>
					            
					                  <c:when test="${final2 == 'doc' || final2 == 'docx'}">
					                    
					          	   <img src="<c:url value="/resources/images/download.png"></c:url>" class="img-thumbnail" alt="" width="30" height="30" style="max-width: inherit;">
					                    
					                    </c:when>
					              
					              <c:otherwise>
					              
					          			 <img src="<c:url value="/resources/images/view.png"></c:url>" class="img-thumbnail" alt="" width="30" height="30" style="max-width: inherit;">
					          	  </c:otherwise>
					          			  
					          	  </c:choose>
					              
					              
					              
<%-- 					          			 <img src="<c:url value="/resources/images/view.png"></c:url>" class="img-thumbnail" alt="" width="30" height="30" style="max-width: inherit;">
 --%>					       		   </a>
					     			 <img src="<c:url value="/resources/images/delete_icon.png" ></c:url>" class="img-thumbnail dialog_delete"  id="${document.id}"  alt="" width="30" height="30" style="max-width: inherit;">
					              
					              
<%-- 					          			 <img src="<c:url value="/resources/images/view.png"></c:url>" class="img-thumbnail" alt="" width="30" height="30" style="max-width: inherit;">
 --%>					       		 
					       		   
					       		   
					      </div>
						  
						  </div>
						  
						  
						   <div class="modal fade" id="imagemodal_${loop.index }" tabindex="-1" role="dialog" aria-labelledby="myModalLabel" aria-hidden="true">
						         <div class="modal-dialog">
						           <div class="modal-content">
						             <div class="modal-header">
						               <button type="button" class="close" data-dismiss="modal"><span aria-hidden="true">&times;</span><span class="sr-only">Close</span></button>              
						             </div>
						             <div class="modal-body">
						             
						                <c:choose>
					            
					                    <c:when test="${final2 == 'docx' || final2 == 'doc'}">
					                    <a href="${pageContext.request.contextPath}/resources/images/${document.file_name}" target="_blank">
					                    
										<object style="width:100%;height:300px;"  id="imagepreview_${loop.index}" data="${pageContext.request.contextPath}/resources/images/download3.png" >
										</object>
										</a>
										</c:when>
										<c:otherwise>
										
										<object style="width:100%;height:300px;"  id="imagepreview_${loop.index}" data="${pageContext.request.contextPath}/resources/images/${document.file_name}" >
										</object>
										
										</c:otherwise>
										</c:choose>
						             
						             
						            <%--  <object style="width:100%;height:300px;"  id="imagepreview_${loop.index }" data="${pageContext.request.contextPath}/resources/images/${ document.file_name }" >
										</object> --%>
										<a href="${pageContext.request.contextPath}/resources/images/${ document.file_name }" target="_blank">Download</a>
						             
						              
<%-- 						               <img src="${pageContext.request.contextPath}/resources/images/${ document.file_name }" id="imagepreview_${loop.index }" style="width:100%;height:300px;">
 --%>						             </div>
						           
						           </div>
						         </div>
                             </div>
						  	
						  	</c:forEach>
						  
						  </c:if> 
						  
						    <c:if test="${not empty reevidence.id }">
							<form:hidden path="id" value="${reevidence.id}"/>
							</c:if> 
						  
						  
						  
						  
						  
						  
                              <!--  DOCUMENTS VIEW -->
                           
					
						      
						    <!--    UPLOAD DOCUMENTS  -->

						   <div class="form-group" id="upload-cat1">  
						   <label class="col-sm-4 col-xs-12" for="upld-doc1">Upload New Documents</label>  
						     <div class="col-sm-5 col-xs-10"><select class="form-control" onchange="show_choosefile1()" id="upld-doc1" name="doc_type">
							    <option disabled="disabled" selected="selected" value="select">select</option> 
							  <option value="Passport"> Passport </option>
							    <option value="Document-I"> Document-I </option>	
							    <option value="Document-II">Document-II</option>						  
							 </select></div> 
						   </div>
						  


						   <div class="form-group" id="chose-file1" style="display:none;">  
							    <label class="col-sm-4 col-xs-12" for="up-file1"></label>  						   
								<div class="col-sm-5 col-xs-10" ><input type="file"  id="up-file1" name="files"/></div>
							    
							    <div class="col-sm-2 col-xs-2" >
								<img onclick="show_upload_option1()" id="addmore1" src="<c:url value="/resources/images/addmore.png"/>" class="img-thumbnail" alt="" width="30" height="30"/>
								</div>
								
							</div>
						  
						  
						  <div class="form-group" id="upload-cat2" style="display:none;">  
						   <label class="col-sm-4 col-xs-12" for="upld-doc2"></label>  
						     <div class="col-sm-5 col-xs-10"><select class="form-control" onchange="show_choosefile2()" id="upld-doc2" name="doc_type">
						        <option disabled="disabled" selected="selected" value="select">select</option>
							   <option value="Passport"> Passport </option>
							    <option value="Document-I"> Document-I </option>	
							    <option value="Document-II">Document-II</option>	
							    							  
							 </select></div> 
						   </div>
						  

						  <div class="form-group" id="chose-file2" style="display:none;">  
							    <label class="col-sm-4 col-xs-12" for="up-file2"></label>  						   
								<div class="col-sm-5 col-xs-10" ><input type="file"  id="up-file2" name="files"/></div>
							    
							    <div class="col-sm-2 col-xs-2" >
								  <a><img  onclick="show_upload_option2()" id="addmore2"  src="<c:url value="/resources/images/addmore.png"/>" class="img-thumbnail" alt="" width="30" height="30" /></a>
								</div>
							</div>
						  

						  <div class="form-group" id="upload-cat3" style="display:none;">  
						   <label class="col-sm-4 col-xs-12" for="upld-doc3"></label>  
						     <div class="col-sm-5 col-xs-10"><select class="form-control" onchange="show_choosefile3()" id="upld-doc3" name="doc_type">
							     <option disabled="disabled" selected="selected" value="select">select</option> 
							   <option value="Passport"> Passport </option>
							    <option value="Document-I"> Document-I </option>	
							    <option value="Document-II">Document-II</option>							  
							 </select></div> 
						   </div>
						  

						  <div class="form-group" id="chose-file3" style="display:none;">  
							    <label class="col-sm-4 col-xs-12" for="up-file3"></label>  						   
								<div class="col-sm-5 col-xs-10" ><input type="file"  id="up-file3" name="files"/></div>
							   
							    <div class="col-sm-2 col-xs-2" >
								  <img id="addmore3"  src="<c:url value="/resources/images/addmore.png"/>" class="img-thumbnail" alt="" width="30" height="30" onclick="show_upload_option3()" />
								</div>								 
							</div> 
				 <!--UPLOAD DOCUMENTS-ENDS -->
				 
						  
						  

                         <form:hidden path="" value="${search_value}" id="in"/>
                         <form:hidden path="" value="${visaid}" id="search_visaid"/>
                         <form:hidden path="" value="${passid}" id="search_passid"/>
                          
                           
			
							<br/>
						  <div class="form-groupdiv text-center VisaInfo">
							  <button type="submit" class="btn btn-primary rectborder" id="pre_reevidence">Preview</button>
							 
							   
							  <button type="button" class="btn btn-primary rectborder" id="search_back">Cancel</button>    <!--  re_cancelbtn 		 -->	    
						
						    </div>
						    </div>
						</form:form>				
			    </div> 
            </div>
            
            </div>
    
       
    </div>  
    <!--main body part**ends-->

</body>
</tiles:putAttribute>.
</tiles:insertDefinition>