<%@ taglib uri="http://www.springframework.org/tags/form" prefix="form" %>
<%@ taglib uri="http://www.springframework.org/tags" prefix="spring" %> 
<%@ taglib uri="http://tiles.apache.org/tags-tiles" prefix="tiles" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
  <%@ taglib uri = "http://java.sun.com/jsp/jstl/functions" prefix = "fn" %>

 

<tiles:insertDefinition name="new_inner_Template">
<tiles:putAttribute name="body">
    


    <!--main body part starts-->
    <div class="container">  	
    <div class="maindiv">    
		    <div class="panel panel-default panel-style">  
		      
		      <div class="panel-body">  
		    
			    <div class="tbll">
					<h1>VISA RENEWAL DIRECTOR APPROVAL</h1>  
					<br/><br/>
					
					    <form:form action="${pageContext.request.contextPath}/renewal/checkavailability/directorapproval/${id}/${rstatus}/${pid}/preview"  method="post" commandName="renewal">  
					    <div class="form-class-nw" >

					    <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="visa-no">Visa Number</label>  
						    <div class="col-sm-5 col-xs-10"><form:input type="text" value="${applicant.visainfo.visa_number}" path="" class="form-control" id="visa-no" readonly="true"/>  
						  </div> </div>


						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="passportno">Passport Number</label>  
						    <div class="col-sm-5 col-xs-10"><form:input type="text" class="form-control" value="${applicant.passport_info.passport_num}"  id="passportno" path="" readonly="true" />  
						  </div> </div>
						  
						  
						  	  <div class="form-group text-center">
							  <button type="button" class="btn btn-link" id="view-hist1" data-toggle="collapse" data-target="#demo1">View History</button>							
							  <button type="button" class="btn btn-link" id="pass-details2" data-toggle="collapse" data-target="#demo2">Passport Details</button>       			    
						    </div>

						    <div class="collapse" id="demo1">
						    <fieldset class="fieldsetstyle field-custom">
								<legend class="lagendstyle leg-custom">Previous History</legend>
			                    
			                    <table class="table table-bordered table-responsive table-condensed" id="renewal_his">
								  <thead>
								    <tr>      
								      
								      <th class="c-black">Visa No.</th>
								      <th class="c-black">Passport No.</th>
								      <th class="c-black">Name</th>
								     <!--  <th class="c-black ndisplay">DOB</th> -->
								      <th class="c-black ndisplay">Nationality</th>
								      <th class="c-black ndisplay">Gender</th>
								      <th class="c-black ndisplay">Duration Of Stay</th>
								      <th class="c-black ndisplay">Visa Type</th>
									<th class="c-black ndisplay">Expiry Date</th> 
								      <th class="c-black">Status</th>
								   <th class="c-black">Active/ Inactive</th>
								    </tr>
								  </thead>
								
								</table>
                            </fieldset>	
                            </div>
							
							
							<div class="collapse" id="demo2">
                             <fieldset class="fieldsetstyle field-custom">
								<legend class="lagendstyle leg-custom">Passports</legend>
			                    <table class="table table-bordered table-responsive table-condensed" id="renewal_pass">
								  <thead>
								    <tr> 
								    <th class="c-black">Passport No.</th>
                                      <th class="c-black ndisplay">Nationality</th>
								      <th class="c-black">Sur Name.</th>
								      <th class="c-black">First Name.</th>     
								      
								  <!--     <th class="c-black ndisplay">Issuing Country</th>
								      <th class="c-black ndisplay">Place Of Issue</th>
								      <th class="c-black">Issued Date</th>
								      <th class="c-black">Expiration Date</th>
								      <th class="c-black">Passport Type</th> -->		     
								    </tr>
								  </thead>
							
								</table>
                            </fieldset>
                            </div>
						  

						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="sname">Surname</label>  
						    <div class="col-sm-5 col-xs-10"><form:input type="text" value="${applicant.passport_info.sur_name}" class="form-control" id="sname" path="" readonly="true"/>  
						  </div></div> 
						  
                          
						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="fname">First Name</label>  
						    <div class="col-sm-5 col-xs-10"><form:input type="text" value="${applicant.passport_info.first_name}" class="form-control"  id="fname" path="" readonly="true"/></div></div>  
						    

						    <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="mname">Middle Name</label>  
						    <div class="col-sm-5 col-xs-10"><form:input type="text" class="form-control" value="${applicant.passport_info.middle_name}" id="mname" path="" readonly="true" />  
						  </div> </div>
						  

						  <div class="form-group lg-inp">  
						    <label class="col-sm-4 col-xs-12" for="addr">Address</label>  
						   <div class="col-sm-5 col-xs-10"><textarea class="form-control lg-inp" id="addr" readonly="true" >${applicant.passport_info.address}</textarea>  
						  
						  </div></div> 
						  <br/>

						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="phno">Phone Number</label>  
						    <div class="col-sm-5 col-xs-10"><form:input type="text" class="form-control" id="phno" value="${applicant.phone}" path="" readonly="true"/>  
						  </div></div> 
						  

						   <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="emailid">Email ID<span class="required"></span></label>   
						    <div class="col-sm-5 col-xs-10"><form:input type="email" class="form-control" value="${applicant.email}" id="emailid" path="" readonly="true"/>  
						  </div></div> 
						   

						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="gendr">Gender</label>  
						    <div class="col-sm-5 col-xs-10"> <form:input type="text" class="form-control" value="${applicant.passport_info.gender}" id="gendr" path="" readonly="true"/>  
						  </div> </div>
						  
						  <fmt:formatDate value="${applicant.passport_info.dob}" pattern="dd-MMM-yyyy" var="dob" />
										 
						<div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="dob">Date of Birth</label>  
						 	    <div class="col-sm-5 col-xs-10"><div class='date' id='datetimepicker1'>
			                    <form:input value="${dob}" path=""  type="text"  class="form-control" id="dob" readonly="true" />
			                 
		                    </div></div>
						  </div>  
						  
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
											    <label class="col-sm-4 col-xs-12" for="emailid">Email ID</label>   
											    <div class="col-sm-5 col-xs-10"><form:input type="email" class="form-control" value="${applicant.email}" id="u_emailid" path="" />  
											  </div></div> 
											<div class="form-group">  
										    <label class="col-sm-4 col-xs-12" for="dob">Date of Birth</label>  
										 	    <div class="col-sm-5 col-xs-10"><div class='date' id='datetimepicker1'>
							                    <form:input value="${dob}" path=""  type="text"  class="form-control datepicker_dob" id="u_dob" />
							                 
						                    </div></div>
										  </div> 
										  
										  <div class="form-group">  
										    <label class="col-sm-4 col-xs-12" for="dob">Gender</label>  
										 	    <div class="col-sm-5 col-xs-10"><div class='date' id='datetimepicker1'>
<%-- 							                    <form:input value="${applicant.passport_info.gender }" path=""  type="text"  class="form-control" id="u_gender" />
 --%>							                 
                                                    <form:select class="form-control"  id="u_gender" path="" value="" >
							                	      <form:option  hidden="hidden"  value="${applicant.passport_info.gender }">${applicant.passport_info.gender }</form:option>
							                          <form:option value="Male">Male</form:option>
							                          <form:option value="Female">Female</form:option>
							                          <form:option value="Others">Others</form:option>	 				  
							                        </form:select>
						                            </div></div>
						                            </div>
										  
										  
										   
									      </div>
									      <div class="modal-footer">
									      	<button type="button" class="btn btn-primary update_personal_data" data-id="${id }">Submit</button> 
									        <button type="button" class="btn btn-default" data-dismiss="modal">Close</button>
									      </div>
									    </div>
									
									  </div>
									  </div>
							<!-- ENDS -->
						  

						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="nationality">Nationality</label>  
						    <div class="col-sm-5 col-xs-10"><form:input type="text" class="form-control" id="nationality" value="${applicant.passport_info.nationality}" path="" readonly="true"/>  
						  </div> </div>
						  
 							<form:hidden path="applicant_id"/>
 						    <form:hidden path="passport_id"/>
 						  	<form:hidden path="visainfo.id"/>
 						  	<form:hidden path="paymentinfo.id"/>
					        <form:hidden path="paymentinfo.is_invoiced"/>					  	      
 
                                 <fmt:formatDate value="${applicant.passport_info.passport_issueddate}" var="pass_issude" 
                                type="date" pattern="dd-MMM-yyyy" />
						    <fmt:formatDate value="${applicant.passport_info.passport_expirydate}" var="pass_expiry" 
                                type="date" pattern="dd-MMM-yyyy" />
						  
						        <div class="form-group">
                            <label class="col-sm-4 col-xs-12" for="dob">Passport Issued Date</label>
                            <div class="col-sm-5 col-xs-10"><div class='date' id='datetimepicker1'>
                               <form:input type='text' class="form-control" path="" value="${pass_issude}" id="pass_issue_re" readonly="true" />

                            </div></div>
                          </div>
					
					
					   <div class="form-group">
                            <label class="col-sm-4 col-xs-12" for="dob">Passport Expiry Date</label>
                            <div class="col-sm-5 col-xs-10"><div class='date' id='datetimepicker1'>
                               <form:input type='text' class="form-control" path="" value="${pass_expiry}" id="pass_expiry_re" readonly="true" />

                            </div></div>
                          </div>
					

						<%--  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="visa-type">Visa Type</label>  
						    <div class="col-sm-5 col-xs-10"><form:input type="text" class="form-control" id="visa-type" value="${applicant.visainfo.visa_type}" path="" readonly="true"/>  
						  </div> </div>
							
							<form:hidden path="visainfo.visa_type"  value="${applicant.visainfo.visa_type}"/>
						  
						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="visa-type">Classification</label>   
						     <div class="col-sm-5 col-xs-10"><form:input type="text" path=""  value="${applicant.visainfo.classification }" class="form-control" id="visa-type" readonly="true" /></div>  
						  </div> 
						  
						<form:hidden path="visainfo.classification" />
			
						  
						  

						<div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="visa-type">Category</label>  
						    <div class="col-sm-5 col-xs-10"><form:input type="text" class="form-control" id="categry" value="${category}" path="" readonly="true"/>  
						  </div> </div>
							<form:hidden path="visainfo.category" value="${applicant.visainfo.category}"/>
						   --%>
						   
						 
						   <div class="form-group" id="gen">  
						    <label class="col-sm-4 col-xs-12" for="visa-type">Visa Type<span class="required"> *</span></label>  
						    <div class="col-sm-5 col-xs-10"> <form:select class="form-control" id="visa-type" path="visainfo.visa_type">
<%-- 							   <form:option value="no" >select</form:option>
 --%>						     
							      
 
 				 				<form:option  hidden="hidden" value="${renewal.visainfo.visa_type }" >${renewal.visainfo.visa_type }</form:option>
 
							      
							       <c:if test="${!empty visatypes }">
				 
				                  <c:forEach items="${visatypes}" var="visatypes">	
				 	              
                                  <form:option value="${visatypes}">${visatypes}</form:option>
                           
                                  </c:forEach>
                                  </c:if> 
							 				  
							 </form:select></div>  
						  </div> 
						   
						  
						 
						  
						  
										  <div id="classi_error" class="error_cus" style="color: red;" align="center">Select Classification</div>
						  
						  
					
						  
                            
                            
<%--                     	<c:if test="${!empty renewal.visainfo.classification }">   
 --%>                       <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="duratn1">Classification<span class="required"> *</span></label>  
						    <div class="col-sm-5 col-xs-10"><form:select class="form-control" id="classification" path="visainfo.classification">
<%-- 							  <form:option value="no" >select</form:option> 
 --%>						   
  				 				<form:option  hidden="hidden" value="${renewal.visainfo.classification }"  selected="true" disabled="disabled" >${renewal.visainfo.classification }</form:option>
 
<%--  <form:option   value="${renewal.visainfo.classification}"  >${renewal.visainfo.classification}</form:option>                               
 --%>							  							   				    					  				    					  
								</form:select>
							</div> 
						   </div> 
                       
<%--                        </c:if>
 --%>                             
                             
                              <div class="field-errors">
					    	<label class="col-sm-4 col-xs-12"></label >
					    	<span class="col-sm-5 col-xs-10"><form:errors path="visainfo.category" cssClass="error"/></span></div>
						  
 						<div id="category_error" class="error_cus" style="color: red;" align="center">Select Category</div>

                            <c:if test="${empty renewal.visainfo.category  }">

						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="categry">Category<span class="required"> *</span></label>  
						    <div class="col-sm-5 col-xs-10"><form:select class="form-control" id="categry" path="visainfo.category">
<%-- 							    <form:option value="0" >select</form:option> 
 --%>							   		
 	                                     
                                      <form:option value="${renew.visainfo.category }" >${category }</form:option>
   
							 </form:select></div>  
						  </div> 
						  
						  
						  
						  </c:if>
						
						 <c:if test="${!empty renewal.visainfo.category }">
						    
						  <%--    <c:out value="inside edit${category }"></c:out> --%>
						    
						    <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="categry">Category</label>  
						    <div class="col-sm-5 col-xs-10"><form:select class="form-control" id="categry" path="visainfo.category" value="">
                            
                            <c:if test="${renewal.visainfo.category == 0}">
						   <%--  <c:out value="category value"></c:out> --%>
						    <form:option value="0" >select</form:option> 
 							</c:if>
 							<c:if test="${renewal.visainfo.category !=0 }">
 							      
                             <form:option  hidden="hidden" value="${renewal.visainfo.category}"  selected="true" disabled="disabled" style="color:red;" >${category}</form:option>                               
							</c:if>                            
							 </form:select></div>  
						  </div> 
						    
						    <%-- <form:hidden path="visainfo.category"/> --%>
						    </c:if>
						  
				
						  

                             <fmt:formatDate value="${applicant.arrival_date}" pattern="dd-MMM-yyyy" var="arivaldate" />
						     <fmt:formatDate value="${applicant.departure_date}" pattern="dd-MMM-yyyy" var="departuredate" />
						     
						     <fmt:formatDate value="${applicant.visainfo.issued_date }" pattern="dd-MMM-yyyy" var="parivaldate" />
						     <fmt:formatDate value="${applicant.visainfo.expiry_date }" pattern="dd-MMM-yyyy" var="pdeparturedate" /> 



     <%--   <fmt:formatDate value="${applicant.visainfo.issued_date }" pattern="dd-MMM-yyyy" var="parivaldate" />
						     <fmt:formatDate value="${applicant.visainfo.expiry_date }" pattern="dd-MMM-yyyy" var="pdeparturedate" />
						     
 --%>
<%--                                 <form:hidden path="visainfo.issued_date" value="${pdeparturedate }" /> 
 --%>                                <%-- <form:hidden path="visainfo.expiry_date" value="${pdeparturedate }" /> --%>
                                         


                                <form:hidden path="applicant_id"/>


						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="arrival-calnd-date">Arrival</label>  
						 
						    <div class="col-sm-5 col-xs-10"><div class='date' id='datetimepicker1'>
			                    <form:input type='text' value="${arivaldate}" path=""  class="form-control" readonly="true"/>
			                    <!-- <span class="input-group-addon"><span class="glyphicon glyphicon-calendar"></span>
			                    </span> -->
		                    </div></div>
						  </div> 
						  
						  
						     <!-- previous duration -->
						
						  <c:if test="${!empty applicant.visainfo.duration}">  
						  
						<c:set value="${applicant.visainfo.duration}" var="dur"></c:set>
								<c:choose>
							<c:when test="${dur == 1}">
							
							
							 <div class="form-group" id="dur_one">  
						    <label class="col-sm-4 col-xs-12" for="duratn1">Previous Duration</label>  
						   <div class="col-sm-5 col-xs-10">
						   <form:input type="text" class="form-control " id="duratn_one" path="" value="${dur} Month" readonly="true"/>  
						 
							  </div>
							 <!-- <div class="col-sm-5 col-xs-10"><input  type="text" class="form-control preview-style" style="display:none" id="duratn2"/></div> -->
						  </div> 
							
							</c:when>
							
							<c:when test="${dur>12 }">
							<c:set value="${dur/12 }" var="year"></c:set>
							
							<c:set value="${fn:substringBefore(year, '.')}" var="final1"></c:set>
							<%-- <c:out value="${final1 }"></c:out> --%>
							
							
							
							 <div class="form-group" id="dur_one">  
						    <label class="col-sm-4 col-xs-12" for="duratn1">Previous Duration</label>  
						   <div class="col-sm-5 col-xs-10">
						   <form:input type="text" class="form-control " id="duratn_one" path="" value="${final1} Years" readonly="true"/>  
						 
							  </div>
							 <!-- <div class="col-sm-5 col-xs-10"><input  type="text" class="form-control preview-style" style="display:none" id="duratn2"/></div> -->
						  </div> 
							
							
							
							</c:when>
							
							
							<c:otherwise>
							  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="duratn1">Previous Duration</label>  
						   <div class="col-sm-5 col-xs-10">
						   <form:input type="text" class="form-control" id="duratn1" path="" value="${dur} Months" readonly="true"/>  
						  
							  </div>
							 <!-- <div class="col-sm-5 col-xs-10"><input  type="text" class="form-control preview-style" style="display:none" id="duratn2"/></div> -->
						  </div> 
							</c:otherwise>
							</c:choose>
							
	                       <!-- previous duration -->
	                      </c:if>  
						  

						 <%--  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="Departure-calnd-date">Departure</label>  
						
						    <div class="col-sm-5 col-xs-10"><div class='date' id='datetimepicker1'>
			                    <form:input value="${departuredate}" path="" type='text' class="form-control" readonly="true" />
			                    <!-- <span class="input-group-addon"><span class="glyphicon glyphicon-calendar"></span>
			                    </span> -->
		                    </div></div> 
						  </div>  --%>
						  

						 

						   <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="">Old Visa Issued Date</label>  
						   
						    <div class="col-sm-5 col-xs-10"><div class='date' id='datetimepicker1'>
			                    <form:input value="${parivaldate}" path="" type='text' class="form-control " readonly="true"  />
			                   <!--  <span class="input-group-addon"><span class="glyphicon glyphicon-calendar"></span>
			                    </span> -->
		                    </div></div>
						  </div> 

						  <%--  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="">Old Visa Expiry Date</label>  
						   
						    <div class="col-sm-5 col-xs-10"><div class='date' id='datetimepicker1'>
			                    <form:input type='text' value="${pdeparturedate }"  path=""  class="form-control " readonly="true"  />
			                   <!--  <span class="input-group-addon"><span class="glyphicon glyphicon-calendar"></span>
			                    </span> -->
		                    </div></div>
						  </div> 
						  
						  
						  
						   
						  
						  
						    <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="visa-rq-received">Visa Renewal Request Date</label>  						
						    <div class="col-sm-5 col-xs-10"><div class='date' id='datetimepicker1'>
			                    <form:input type='text' path="renewal_requestdate" value=""  class="form-control datepicker" id="quantity2"/>
			                    <!-- <span class="input-group-addon"><span class="glyphicon glyphicon-calendar"></span>
			                    </span> -->
		                    </div></div>
						  </div> 
						  
						  
						  
						  <c:set value="${renewal.visainfo.duration}" var="dur"></c:set>
								<c:choose>
							<c:when test="${dur == 1}">
							
							
							 <div class="form-group" id="dur_one">  
						    <label class="col-sm-4 col-xs-12" for="duratn1">Visa Renewal Duration</label>  
						   <div class="col-sm-5 col-xs-10">
						   <form:input type="text" class="form-control" id="" path="" value="${dur} Month" />  
						 
							  </div>
						  </div> 
							
							</c:when>
							
							<c:when test="${dur>12 && type==0 }">
							<c:set value="${dur/12 }" var="year"></c:set>
							
							<c:set value="${fn:substringBefore(year, '.')}" var="final1"></c:set>
							
							 <div class="form-group" id="dur_one">  
						    <label class="col-sm-4 col-xs-12" for="duratn1">Visa Renewal Duration</label>  
						   <div class="col-sm-5 col-xs-10">
						   <form:input type="text" class="form-control " id="" path="" value="${final1} Years" />  
						 
							  </div>
						  </div> 
							
							</c:when>
							
							
								<c:when test="${dur>12 && type==1 }">
							
							 <div class="form-group" id="dur_one">  
						    <label class="col-sm-4 col-xs-12" for="duratn1">Visa Renewal Duration</label>  
						   <div class="col-sm-5 col-xs-10">
						   <form:input type="text" class="form-control " id="" path="" value="${dur} Months" />  
						 
							  </div>
						  </div> 
							
							</c:when>
							
							
							<c:otherwise>
							  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="duratn1">Visa Renewal Duration</label>  
						   <div class="col-sm-5 col-xs-10">
						   <form:input type="text" class="form-control" id="" path="" value="${dur} Months" />  
						  
							  </div>
							 <!-- <div class="col-sm-5 col-xs-10"><input  type="text" class="form-control preview-style" style="display:none" id="duratn2"/></div> -->
						  </div> 
							</c:otherwise>
							</c:choose>
							
	 
							 <form:hidden path="visainfo.duration"/>
							 <form:hidden path="visainfo.duration_type"/>
							 <form:hidden path="visainfo.months"/>
						  
						  
						    <div class="form-group" id="">  
						    <label class="col-sm-4 col-xs-12" for="Departure-calnd-date">Renew Visa Expiry Date</label>  
						    <div class="col-sm-5 col-xs-10"><div class='date' id='datetimepicker1'>
			                    <form:input type='text' class="form-control datepicker_exp" path="visainfo.expiry_date" id="quantity3" readonly="true"  />
			                  
			                    
		                    </div></div> 
						  </div>
						    --%>
						  
						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="visa-exp-date">Old Visa Expiry Date</label>  
						   
						    <div class="col-sm-5 col-xs-10"><div class='date' id='datetimepicker1'>
			                    <form:input type='text' value="${pdeparturedate}"  path=""  class="form-control" readonly="true" id="quantity2"/> <!-- id="visa-exp-date" -->
			                   <!--  <span class="input-group-addon"><span class="glyphicon glyphicon-calendar"></span>
			                    </span> -->
		                    </div></div>
						  </div> 
						  
						  	  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="visa-rq-received">Visa Renewal Request Date</label>  						
						    <div class="col-sm-5 col-xs-10"><div class='date' id='datetimepicker1'>
			                    <form:input type='text' path="renewal_requestdate" value=""  class="form-control" id="quantity11" readonly="true"/>
			                    <!-- <span class="input-group-addon"><span class="glyphicon glyphicon-calendar"></span>
			                    </span> -->
		                    </div></div>
						  </div> 

						  <c:set value="${renewal.visainfo.duration}" var="dur"></c:set>
						 <c:choose>
						 <c:when test="${dur==1 }">
						 <c:set value="${dur} Month" var="final2"></c:set>
						 </c:when>
						 </c:choose>
						 
						 <c:if test="${dur>12 && type==0 }">
						 <c:set value="${dur/12 }" var="year"></c:set>
						 <c:set value="${fn:substringBefore(year, '.')}" var="final1"></c:set>
						 <c:set value="${final1} Years" var="final2"></c:set>
						 
						 
						 
						 </c:if>
						 
						  <c:if test="${dur>12 && type==1 }">
						
						 <c:set value="${dur} Months" var="final2"></c:set>
						 
						 
						 
						 </c:if>
						<c:if test="${dur <=12 }">
						<c:set value="${dur} Months" var="final2"></c:set>
						</c:if>
						
					
						 			
					<!-- duration edit -->	 
					 
					 <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="duratn1">Visa Renewal Duration</label>  
						   <div class="col-sm-5 col-xs-10"><form:select class="form-control" id="duratn1" path="visainfo.duration"   >
				 				
				 				<form:option  hidden="hidden" value="${dur}"  selected="true" disabled="disabled" style="color:red;" >${final2}</form:option>
				 				<form:option value="1 ">1 Month</form:option>
							    <form:option value="3 ">3 Months</form:option>
							    <form:option value="6 ">6 Months</form:option>
							    <form:option value="12 ">12 Months</form:option>
							    <form:option value="0">Others</form:option>	
							 </form:select> </div>
							 <div class="col-sm-5 col-xs-10"><input  type="text" class="form-control" style="display:none" id="duratn2"/></div>
						  </div> 
						  
						   <div style="" class="form-group" id="dur">  	
						  
						   <div class="yearmontherror">
									  <label class="col-sm-4 col-xs-12"></label>
									  <div id="month_error" class="error_cus col-sm-2 col-xs-10" style="color: red; display: block;" align="center">Enter Value</div>
									  <div id="year_error" class="error_cus col-sm-2 col-xs-10" style="color: red; display: block;" align="center">Select Year/Month</div>
							</div>
						  
							 <label class="col-sm-4 col-xs-12" ></label>
							 <div style="" class="col-sm-2 col-xs-10 splitt"  ><form:input class="form-control "  id="mon" type="text" path="visainfo.months" maxlength="2" /></div>
						     <div style="" class="col-sm-2 col-xs-10 splitt"  ><form:select class="form-control"  path="visainfo.duration_type" id="dur_type">
						     <form:option value="9">select</form:option>
						     <form:option value="0">Years</form:option>	
							 <form:option value="1">Months</form:option>						    					  				    					  
							</form:select>
						  </div>
						   </div>
			
						  <form:hidden path="visainfo.duration"/> 
						  <form:hidden path="visainfo.duration_type"/>
						  <form:hidden path="visainfo.months"/>

						
					
						   <div class="form-group" id="">  
						    <label class="col-sm-4 col-xs-12" for="Departure-calnd-date">Renew Visa Expiry Date</label>  
						    <div class="col-sm-5 col-xs-10"><div class='date' id='datetimepicker1'>
			                    <form:input type='text' class="form-control datepicker_min" path="visainfo.expiry_date" id="quantity3" readonly="true" /><!-- readonly="true" datepicker_exp  -->
			                  
			                    
		                    </div></div> 
						  </div>
						   <fmt:formatDate value="${renewal.visainfo.expiry_date}" var="newdate" 
                                type="date" pattern="dd-MMM-yyyy" />
									  
						  <form:hidden path="" value="${newdate}" id="depdate"/>
				
						  
						  <%--
						            <c:set value="${renewal.visainfo.renewal}" var="eligible"></c:set>
						  <c:if test="${eligible == false}">
						  <c:set value="Yes" var="y"></c:set>
						  </c:if>
						   <c:if test="${eligible == true}">
						  <c:set value="No" var="y"></c:set>
						  </c:if>

							   <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="">Eligible For Visa Extension</label>  
						   <div class="col-sm-5 col-xs-10"> <form:input type="text" path="" value="${y}" class="form-control preview-style" readonly="true"  id="eligible-visa"/>  
						  </div> </div>
 --%>
						
						  <c:set var="visafee"><fmt:formatNumber type="number" minFractionDigits="2" maxFractionDigits="2" value="${renewal.paymentinfo.total_amount}" /></c:set>
				     <c:set var="processfee"><fmt:formatNumber type="number" minFractionDigits="2" maxFractionDigits="2" value="${renewal.paymentinfo.processing_fee}" /></c:set>
					     <c:set var="specialfee"><fmt:formatNumber type="number" minFractionDigits="2" maxFractionDigits="2" value="${renewal.paymentinfo.special_fee}" /></c:set>
						  
						  
						  
						   <div class="form-group bg-backgrnd">  
						    <label class="col-sm-4 col-xs-12" for="visa_fee">Visa Fee</label>   
						    <div class="col-sm-5 col-xs-10">
<!-- 						     <div data-tip="Changing visatype/category after editing will affect the visa fee">
 -->						    <form:input type="text" class="form-control" id="visa_fee" value="${visafee}" path="paymentinfo.total_amount"  readonly="true"/> <!-- </div> --> 
						  </div></div> 
						 
						  <div class="form-group bg-backgrnd">  
						    <label class="col-sm-4 col-xs-12" for="processing_fee">Processing Fee</label>   
						    <div class="col-sm-5 col-xs-10">
						    <form:input type="text" class="form-control" id="processing_fee" value="${processfee}" path="paymentinfo.processing_fee" readonly="true" /> 
						  </div></div> 
						 
					 	<div id="special_fee_error" class="error_cus" style="color: red;" align="center">Enter Valid Fee</div>
						
						  <div class="form-group bg-backgrnd">  
						    <label class="col-sm-4 col-xs-12" for="special_fee">Special Fee</label>   
						    <div class="col-sm-5 col-xs-10">
						    <form:input type="text" class="form-control" id="special_fee"   path="paymentinfo.special_fee" /> 
						  </div>
						  <div class="col-sm-2 col-xs-2">
						  	
					       <form:checkbox path="paymentinfo.is_special_fee" id="is_special_fee"/>
					       </div>
						  
						  </div>
						
						
						
                                    <div class="form-group ">  
						    <label class="col-sm-4 col-xs-12" for="eligible-waiver">Eligible For Fee Waiver</label>  
						    <div class="col-sm-5 col-xs-10"><form:select class="form-control fee_waiver_change "  path="visainfo.fee_waiver" id="fee-waiver1" >
							    <form:option value="1">Yes</form:option>
							    <form:option value="0">No</form:option>							  
							 </form:select></div>   
						  </div> 
						  

						  
						 <div class="form-group ">  
						   <label class="col-sm-4 col-xs-12" for="">Eligible For Visa Extension</label>  
						   <div class="col-sm-5 col-xs-10"><form:select class="form-control" path="visainfo.renewal" id="" >
							    <form:option value="0">Yes</form:option>
							    <form:option value="1">No</form:option>							  
							 </form:select> </div>
						  </div> 

					  <c:if test="${rolename=='director'}">

						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="officer-name">Officer Name</label>  
						   <div class="col-sm-5 col-xs-10"><form:select path="officer_name"  class="form-control">
						   
						      <form:option style="color:red"  value="${renewal.officer_name}" /> <!-- username1 -->
						    <c:if test="${!empty username }">
				 
				            <c:forEach items="${username}" var="username" varStatus="loop">	
				 	      
				 	 
				 	     
                           <form:option value="${username.name}" id="${loop.index }" />
                           
                           </c:forEach>
                            </c:if>
                            </form:select> <%-- <form:input type="text" value="${username}" path="officer_name" class="form-control " readonly="true"  id="officer-name" />   --%>
						  </div> </div>
						  
						  </c:if>
						  
						  
						 
						  <c:if test="${rolename!='director'}">
						  
						    <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="officer-name">Officer Name</label>  <!-- value="${username1}" -->
						   <div class="col-sm-5 col-xs-10"><form:input type="text"  path="officer_name" class="form-control " readonly="true"  id="officer-name" /> <%-- <form:input type="text" value="${username}" path="officer_name" class="form-control " readonly="true"  id="officer-name" />   --%>
						  </div> </div>
						  
						  
						  </c:if>
						  
						  
						  
						  
						   <%--    <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="nationality">Client/Dept./Sponsor Name</label>  
						    <div class="col-sm-5 col-xs-10">
						    	<!-- <div class="col-sm-6 col-xs-8 nation_name"> -->
   									 <form:input type="text" class="form-control" id="client-dept-sponsr" value="${applicant.sponsor_name}" path="" readonly="true" />
                                 <!--  </div> -->
						    </div>   
						   	
						  </div>
						  <c:if test="${applicant.sponsor_name=='Other' }">
						  <div class="form-group " id="" style="" >  
						    <label class="col-sm-4 col-xs-12" for=""></label>  
						    <div class="col-sm-5 col-xs-10"><form:input type="text" class="form-control" id="sponsor_other" value="${applicant.sponsor_other}" path="" readonly="true"  />
						  </div></div> 
 						</c:if> --%>
 						
 						
 						 <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="nationality">Client/Dept./Sponsor Name</label>  
						    <div class="col-sm-5 col-xs-10">
                             <form:select class="form-control"  path="sponsor_name" id="client-sponsr">
						   <c:if test="${! empty renewal.sponsor_name}">
				       		 <option value="${renewal.sponsor_name}">${renewal.sponsor_name}</option>
						   </c:if>
						   
						   <c:if test="${empty renewal.sponsor_name}">
						     <option value=""   disabled="disabled" selected="selected">select</option>
						    	</c:if>					    					  				    					  
							</form:select>
 							</div>   
						  </div>
						  
						  
						   <div id="sothr_error" class="error_cus" style="color: red;" align="center">Enter sponsor name</div>
						 <div class="form-group sp" id="sp" style="" >  
						    <label class="col-sm-4 col-xs-12" for=""></label>  
						    <div class="col-sm-5 col-xs-10"><form:input type="text" class="form-control" id="sponsor_other" path="sponsor_other"  />
						  </div></div>
						  
						  
						   
						  
						  
						<%--   
						   <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="nationality">Client/Dept./Sponsor Name</label>  
						    <div class="col-sm-5 col-xs-10">
						    	<div class="col-sm-6 col-xs-8 nation_name">
   									 <form:input type="text" class="form-control" id="client-dept-sponsr" value="${applicant.sponsor_name}" path="" readonly="true" />
						    	
                                             
                                  </div>
                                  
                                  <c:if test="${applicant.sponsor_name=='Other' }">
						    	<div class="col-sm-6 col-xs-4" id="spp">
						             <form:input type="text" class="form-control" id="sponsor_other" value="${applicant.sponsor_other}" path="" readonly="true"  />
						    	</div>
						    	</c:if>
						    </div>    <!-- onblur="this.value=removeSpaces(this.value)" -->
						   	
						  </div>
						  
						  
						   --%>
						  
                                <form:hidden path="visainfo.renewal"/>
						  
						  
						    
					 <div class="form-group" align="center" ><label class="form-control preview-style"  style="color: #263c75"  >Previous Documents</label> </div>
						    
						    		
						 <!-- PREVIOUS DOCUMENTS VIEW -->
						 
							<%--   <c:if test="${!empty pdocuments }">
						  	<c:forEach items="${pdocuments}" var="document" varStatus="loop">
						  		${document.doc_type }  ${document.file_name } 
						  		
						  		<div class="form-group" >  
						   <label class="col-sm-4 col-xs-12" for="pay-receipt"> ${document.doc_type }</label>  
						    <div class="col-sm-5 col-xs-10"><form:input type="text" path="" value="${ document.file_name}" class="form-control" id="pay-receipt" readonly="true"/>  
						  </div> 
						  	<!-- Icon -->
						  <div class="col-sm-2 col-xs-2">
					              <a href="#" id="pop_p${loop.index }"> 
					          			 <img src="<c:url value="/resources/images/view.png"></c:url>" class="img-thumbnail" alt="" width="30" height="30" style="max-width: inherit;">
					       		   </a>
					       </div>
						  
						  </div>
						  
						  
						   <div class="modal fade" id="imagemodal_p${loop.index }" tabindex="-1" role="dialog" aria-labelledby="myModalLabel" aria-hidden="true">
						         <div class="modal-dialog">
						           <div class="modal-content">
						             <div class="modal-header">
						               <button type="button" class="close" data-dismiss="modal"><span aria-hidden="true">&times;</span><span class="sr-only">Close</span></button>              
						             </div>
						             <div class="modal-body">
						             
						             <object style="width:100%;height:300px;"  id="imagepreview_${loop.index }" data="${pageContext.request.contextPath}/resources/images/${ document.file_name }" >
										</object>
										<a href="${pageContext.request.contextPath}/resources/images/${ document.file_name }" target="_blank">Download</a>
						             
						              
						               <img src="${pageContext.request.contextPath}/resources/images/${ document.file_name }" id="imagepreview_${loop.index }" style="width:100%;height:300px;">
						             </div>
						           
						           </div>
						         </div>
                             </div>
						  	
						  	</c:forEach>
						  
						  </c:if> 
						  
						  
						  
						  --%>
						  
						  
						  
						 
						 <!-- PREVIOUS DOCUMENTS VIEW -->
						 
<!-- renewal document -->
   
						    <hr>
                     <%--           
                       <div class="form-group" align="center" ><label class="form-control preview-style"  style="color: #263c75"    for="visa-no">Renewal Documents</label> </div>
                               
                                 
						  
						       <!-- UPLOAD POP UP STARTS-->
                          
                           
                              <c:if test="${!empty documents }">
                              
                             
                              
						  	<c:forEach items="${documents}" var="document" varStatus="loop">
						  		${document.doc_type }  ${document.file_name } 
						  		
						  		<div class="form-group" id="hide_${document.id}">  
						   <label class="col-sm-4 col-xs-12" for="pay-receipt"> ${document.doc_type }</label>  
						    <div class="col-sm-5 col-xs-10"><form:input type="text" path="" value="${ document.file_name}" class="form-control" id="pay-receipt" readonly="true"/>  
						  </div> 
						  	<!-- Icon -->
						  <div class="col-sm-2 col-xs-2">
					              <a href="#" id="pop_${loop.index }"> 
					          			 <img src="<c:url value="/resources/images/view.png"></c:url>" class="img-thumbnail" alt="" width="30" height="30" style="max-width: inherit;">
					       		   </a>
					       		   
					       		   <img src="<c:url value="/resources/images/delete_icon.png" ></c:url>" class="img-thumbnail dialog_delete"  id="${document.id}"  alt="" width="30" height="30" style="max-width: inherit;">
					       </div>
						  
						  </div>
						  
						  
						   <div class="modal fade" id="imagemodal_${loop.index }" tabindex="-1" role="dialog" aria-labelledby="myModalLabel" aria-hidden="true">
						         <div class="modal-dialog">
						           <div class="modal-content">
						             <div class="modal-header">
						               <button type="button" class="close" data-dismiss="modal"><span aria-hidden="true">&times;</span><span class="sr-only">Close</span></button>              
						             </div>
						             <div class="modal-body">
						             
						                
						             <object style="width:100%;height:300px;"  id="imagepreview_${loop.index }" data="${pageContext.request.contextPath}/resources/images/${ document.file_name }" >
										</object>
										<a href="${pageContext.request.contextPath}/resources/images/${ document.file_name }" target="_blank">Download</a>
						             
						              
						             
						               <img src="${pageContext.request.contextPath}/resources/images/${ document.file_name }" id="imagepreview_${loop.index }" style="width:100%;height:300px;">
						             </div>
						           
						           </div>
						         </div>
                             </div>
						  	
						  	</c:forEach>
						  
						  </c:if>   --%>
						  
						<!--   UPLOAD POP UP ENDS -->




						 
<%-- 						    
						    <hr>
						    
						 <div class="form-group" align="center" ><label class="form-control preview-style"  style="color: #263c75"    for="visa-no">New Documents</label> </div>
						  
						  
						       <!-- UPLOAD POP UP STARTS-->
                          
                           
                              <c:if test="${!empty documents }">
                              
                             
                              
						  	<c:forEach items="${documents}" var="document" varStatus="loop">
						  		${document.doc_type }  ${document.file_name } 
						  		
						  		<div class="form-group" id="hide_${document.id}">  
						   <label class="col-sm-4 col-xs-12" for="pay-receipt"> ${document.doc_type }</label>  
						    <div class="col-sm-5 col-xs-10"><form:input type="text" path="" value="${ document.file_name}" class="form-control" id="pay-receipt" readonly="true"/>  
						  </div> 
						  	<!-- Icon -->
						  <div class="col-sm-2 col-xs-2">
					              <a href="#" id="pop_${loop.index }"> 
					          			 <img src="<c:url value="/resources/images/view.png"></c:url>" class="img-thumbnail" alt="" width="30" height="30" style="max-width: inherit;">
					       		   </a>
					       		   
					       		   <img src="<c:url value="/resources/images/delete_icon.png" ></c:url>" class="img-thumbnail doc_delete"  id="${document.id}"  alt="" width="30" height="30" style="max-width: inherit;">
					       </div>
						  
						  </div>
						  
						  
						   <div class="modal fade" id="imagemodal_${loop.index }" tabindex="-1" role="dialog" aria-labelledby="myModalLabel" aria-hidden="true">
						         <div class="modal-dialog">
						           <div class="modal-content">
						             <div class="modal-header">
						               <button type="button" class="close" data-dismiss="modal"><span aria-hidden="true">&times;</span><span class="sr-only">Close</span></button>              
						             </div>
						             <div class="modal-body">
						               <img src="${pageContext.request.contextPath}/resources/images/${ document.file_name }" id="imagepreview_${loop.index }" style="width:100%;height:300px;">
						             </div>
						           
						           </div>
						         </div>
                             </div>
						  	
						  	</c:forEach>
						  
						  </c:if>  
						  
						<!--   UPLOAD POP UP ENDS -->

				 --%>		
				 
				 
				 
				 		 	<c:if test="${!empty pdocuments }">
						  	<c:forEach items="${pdocuments}" var="document" varStatus="loop">
						  		<%-- ${document.doc_type }  ${document.file_name }  --%>
						  		
						  		
						  		<c:set var="name" value="${document.file_name}"></c:set>
						  		<c:set value="${fn:substringAfter(name, '.')}" var="final2"></c:set>
						  		
						  		
							<div class="form-group">  
						   <label class="col-sm-4 col-xs-12" for="pay-receipt"> ${document.doc_type }</label>  
						    <div class="col-sm-5 col-xs-10"><form:input type="text" path="" value="${ document.file_name}" class="form-control" id="pay-receipt" readonly="true"/>  
						  </div> 
						  	<!-- Icon -->
						  <div class="col-sm-2 col-xs-2">
					              <a href="#" id="pop_p${loop.index }"> 
					               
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
<%-- 					     			 <img src="<c:url value="/resources/images/delete_icon.png" ></c:url>" class="img-thumbnail dialog_delete"  id="${document.id}"  alt="" width="30" height="30" style="max-width: inherit;">
 --%>					       		      <%-- <c:out value="${document.id }"></c:out> --%>    <!-- doc_delete -->
					       		   
					       </div>
						  
						  </div>
						  
						  
						   <div class="modal fade" id="imagemodal_p${loop.index }" tabindex="-1" role="dialog" aria-labelledby="myModalLabel" aria-hidden="true">
						          <div class="modal-dialog" style="width:75%;height:90%">
						           <div class="modal-content" style="width:100%;height:100%">
						             <div class="modal-header">
						               <button type="button" class="close" data-dismiss="modal"><span aria-hidden="true">&times;</span><span class="sr-only">Close</span></button>              
						             </div>
						             <div class="modal-body" style="height:100%">
						            
						             <c:choose>
					            
					                    <c:when test="${final2 == 'docx' || final2 == 'doc'}">
					                    <a href="${pageContext.request.contextPath}/resources/images/${document.file_name}" target="_blank">
					                    
										<object style="width:100%;height:75%;"  id="imagepreview_${loop.index}" data="${pageContext.request.contextPath}/resources/images/download3.png" >
										</object>
										</a>
										</c:when>
										<c:otherwise>
										
										<object style="width:100%;height:75%;"  id="imagepreview_${loop.index}" data="${pageContext.request.contextPath}/resources/images/${document.file_name}" >
										</object>
										
										</c:otherwise>
										</c:choose>
						            
						            
						           <%--  <object style="width:100%;height:300px;"  id="imagepreview_${loop.index }" data="${pageContext.request.contextPath}/resources/images/${ document.file_name }" >
										</object>--%>
										<a href="${pageContext.request.contextPath}/resources/images/${document.file_name }" target="_blank">Download</a>
						            
						             
						            
<%-- 						               <img src="${pageContext.request.contextPath}/resources/images/${ document.file_name }" id="imagepreview_${loop.index }" style="width:100%;height:300px;">
 --%>						             </div>
						           
						           </div>
						         </div>
                             </div>
						  	
						  	</c:forEach>
						  
						  </c:if> 
						  
						  
						 
						 <!-- PREVIOUS DOCUMENTS VIEW -->
						 
						 
						    
						    
						    
                              <hr>


					 <div class="form-group" align="center" ><label class="form-control preview-style"  style="color: #263c75"  >Renewal Documents</label> </div>


                               
						       <!-- UPLOAD POP UP STARTS-->
                          
                           
      
						     
						   <c:if test="${!empty documents }">
						  	<c:forEach items="${documents}" var="document1" varStatus="loop">
						  		<%-- ${document.doc_type }  ${document.file_name }  --%>
						  		
						  		
						  		<c:set var="name" value="${document1.file_name}"></c:set>
						  		<c:set value="${fn:substringAfter(name, '.')}" var="final3"></c:set>
						  		
						  		
							<div class="form-group" id="hide_${document1.id}">  
						   <label class="col-sm-4 col-xs-12" for="pay-receipt"> ${document1.doc_type }</label>  
						    <div class="col-sm-5 col-xs-10"><form:input type="text" path="" value="${ document1.file_name}" class="form-control" id="pay-receipt" readonly="true"/>  
						  </div> 
						  	<!-- Icon -->
						  <div class="col-sm-2 col-xs-2">
					              <a href="#" id="pop_${loop.index }"> 
					               
					                <c:choose>
					            
					                  <c:when test="${final3 == 'doc' || final3 == 'docx'}">
					                    
					          	   <img src="<c:url value="/resources/images/download.png"></c:url>" class="img-thumbnail" alt="" width="30" height="30" style="max-width: inherit;">
					                    
					                    </c:when>
					              
					              <c:otherwise>
					              
					          			 <img src="<c:url value="/resources/images/view.png"></c:url>" class="img-thumbnail" alt="" width="30" height="30" style="max-width: inherit;">
					          	  </c:otherwise>
					          			  
					          	  </c:choose>
					              
					              
					              
<%-- 					          			 <img src="<c:url value="/resources/images/view.png"></c:url>" class="img-thumbnail" alt="" width="30" height="30" style="max-width: inherit;">
 --%>					       		   </a>
					     			 <img src="<c:url value="/resources/images/delete_icon.png" ></c:url>" class="img-thumbnail dialog_delete_renewal"  id="${document1.id}"  alt="" width="30" height="30" style="max-width: inherit;">
					       		      <%-- <c:out value="${document.id }"></c:out> --%>    <!-- doc_delete -->
					       		   
					       </div>
						  
						  </div>
						  
						  
						   <div class="modal fade" id="imagemodal_${loop.index }" tabindex="-1" role="dialog" aria-labelledby="myModalLabel" aria-hidden="true">
						            <div class="modal-dialog" style="width:75%;height:90%">
						           <div class="modal-content" style="width:100%;height:100%">
						             <div class="modal-header">
						               <button type="button" class="close" data-dismiss="modal"><span aria-hidden="true">&times;</span><span class="sr-only">Close</span></button>              
						             </div>
						             <div class="modal-body" style="height:100%">
						            
						             <c:choose>
					            
					                    <c:when test="${final3 == 'docx' || final3 == 'doc'}">
					                    <a href="${pageContext.request.contextPath}/resources/images/${document1.file_name}" target="_blank">
					                    
										<object style="width:100%;height:75%;"  id="imagepreview_${loop.index}" data="${pageContext.request.contextPath}/resources/images/download3.png" >
										</object>
										</a>
										</c:when>
										<c:otherwise>
										
										<object style="width:100%;height:75%;"  id="imagepreview_${loop.index}" data="${pageContext.request.contextPath}/resources/images/${document1.file_name}" >
										</object>
										
										</c:otherwise>
										</c:choose>
						            
						            
						           <%--  <object style="width:100%;height:300px;"  id="imagepreview_${loop.index }" data="${pageContext.request.contextPath}/resources/images/${ document.file_name }" >
										</object>--%>
										<a href="${pageContext.request.contextPath}/resources/images/${ document1.file_name }" target="_blank">Download</a>
						            
						             
						            
<%-- 						               <img src="${pageContext.request.contextPath}/resources/images/${ document.file_name }" id="imagepreview_${loop.index }" style="width:100%;height:300px;">
 --%>						             </div>
						           
						           </div>
						         </div>
                             </div>
						  	
						  	</c:forEach>
						  
						  </c:if> 
						   
				 
				   
						  
						  	   
						 <!--   ADD-MORE POP-UP LINK STARTS-->
						 
						  <div class="form-group text-center"> 
										
				 	  <!-- Icon -->
						  
					              <a href="#" id="pop"  id="addmore"> 
					                       
					                  <!--    <button id="addmore" type="button">ADD MORE</button>  -->
					                 						    Add More Documents
 				       		   </a>
					    
						  </div>
					
					    <!--   ADD-MORE POP-UP LINK ENDS-->
					    
					    
					    
					<c:if test="${!empty renewal.visainfo.reason}">
                      <div class="form-group lg-inp">  
						    <label class="col-sm-4 col-xs-12" for="resn">Reason From Director</label>  
						    <div class="col-sm-5 col-xs-10"><textarea class="form-control lg-inp" id="resn" readonly="true">${renewal.visainfo.reason}</textarea>  
						  </div></div> 
						  <br/>
						 <%--  <form:hidden path="visainfo.reason" value="${applicantinfo.visainfo.reason}"/> --%>
				</c:if>	
					    
					    
					    
						
						   <div class="form-group bg-backgrnd">   
						   <label class="col-sm-4 col-xs-12" for="director_approval">Director Approval</label>  
						   <div class="col-sm-5 col-xs-10"><form:select class="form-control" id="director_approval" path="dir_approval">
							    <form:option value="0">Approve</form:option>
							    <form:option value="1">Reject</form:option>
							    <form:option value="2">Need Further Details</form:option>								  
							 </form:select> </div>
						  </div> 
						  
						  <div id="err" style="color: red;" align="center"></div>
						      <div class="form-group lg-inp" id="reason" style="color: red;">  
						    <label class="col-sm-4 col-xs-12" for="resn">Reason<span class="required">*</span></label>  
						    <div class="col-sm-5 col-xs-10"><form:textarea class="form-control lg-inp" id="resn" path="visainfo.reason"></form:textarea>  
						  </div></div>
						  
						  
						   <div class="form-group lg-inp">  
						    <label class="col-sm-4 col-xs-12" for="">Remarks</label>  
						    <div class="col-sm-5 col-xs-10"><form:textarea class="form-control lg-inp" id="remarks" path="remarks" value=""></form:textarea>  
						  </div></div> 
						  
						
							  
						   <div class="form-group lg-inp">  
						<label class="col-sm-4 col-xs-12" for="">Last Updated Details</label> 
						    <div class="col-sm-5 col-xs-10"><form:textarea class="form-control lg-inp" path="remark_details" readonly="true"></form:textarea>  
						  </div></div> 
						  
						
						
						    <div class="form-group text-center">
							  <button type="submit" class="btn btn-primary rectborder" id="pre_checks4">Preview</button>
							  <button  class="btn btn-primary rectborder" id="cancelr">Cancel</button>       			    
						    </div>						    
						    </div>
						</form:form>		
					</div>			
			    </div> 
            </div>
       </div>  
    </div>  
    
    
    
    
    
                              <!-- ADD MORE POP-UP PAGE STARTS-->  
    						  
						  <div class="modal fade" id="imagemodal" tabindex="-1" role="dialog" aria-labelledby="myModalLabel" aria-hidden="true">
						         <div class="modal-dialog">
						           <div class="modal-content">
						             <div class="modal-header">
						             
						               <button type="button" class="close" data-dismiss="modal"><span aria-hidden="true">&times;</span><span class="sr-only">Close</span></button>              
						             </div>
						            
						             <div class="modal-body" style="width:100%;height:300px;">
						             
						         
					

                            <form:form action="${pageContext.request.contextPath}/renewal/checkavailability/renewal/addmore/${id}" method="post"  enctype="multipart/form-data" >
 					   <div class="form-group" id="upload-cat1">  
						   <label class="col-sm-4 col-xs-12" for="upld-doc1">Upload Documents</label>  
						     <div class="col-sm-5 col-xs-10"><select class="form-control" onchange="show_choosefile1()" id="upld-doc1" name="doc_type">
							    <option disabled="disabled" selected="selected" value="select">select</option> 
							   <option value="Passport"> Passport </option>
							    <option value="Document-I"> Document-I </option>	
							    <option value="Document-II">Document-II</option>						  
							 </select></div> 
						   </div>
						  
						   <input type="hidden" value="/renewal/checkavailability/directorapproval/${id}/${rstatus}/${pid}" name="page_path">
 
						   <div class="form-group" id="chose-file1" style="display:none;">  
							    <label class="col-sm-4 col-xs-12" for="up-file1"></label>  						   
								<div class="col-sm-5 col-xs-10" ><input type="file"  id="up-file1" name="files" style="width: 100%;"/></div>
							    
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
				
				 
				             <div class="form-group text-center">
				                 
				              <button type="submit" class="btn btn-primary rectborder">Submit</button>
				               </div>
						          </form:form>
						            
						            
						            <!-- ADD MORE POP-UP PAGE ENDS--> 
						            
						               </div>
						           
						           </div>
						         </div>
                             </div>
    
    
    
    <!--main body part**ends-->
    
    </tiles:putAttribute>
    </tiles:insertDefinition>