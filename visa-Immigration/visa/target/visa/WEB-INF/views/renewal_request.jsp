<%@ taglib uri="http://www.springframework.org/tags/form" prefix="form" %>
<%@ taglib uri="http://www.springframework.org/tags" prefix="spring" %> 
<%@ taglib uri="http://tiles.apache.org/tags-tiles" prefix="tiles" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri = "http://java.sun.com/jsp/jstl/functions" prefix = "fn" %>

 

<tiles:insertDefinition name="new_inner_Template">
<tiles:putAttribute name="body">
    


    <!--main body part starts-->
    <div class="container">  	
    <div class="maindiv">    
		    <div class="panel panel-default panel-style">  
		      
		      <div class="panel-body">  
		    
			    <div class="tbll">
					<h1>VISA RENEWAL APPLICATION</h1>  
					<br/><br/>
					<%-- <c:out value="appid${id}"></c:out>
					<c:out value="${re_sid}"></c:out> --%>
<%-- 				    <form:form action="${pageContext.request.contextPath}/renewal/application/${id}/preview?rid=${re_sid}" method="post" commandName="renewal" enctype="multipart/form-data" >    <!-- enctype="multipart/form-data" -->
 --%>					
					    <form:form action="${pageContext.request.contextPath}/renewal/application/${id}/preview?param=${search_value}&visaid=${visaid}&passid=${passid}" method="post" commandName="renewal" enctype="multipart/form-data" >    <!-- enctype="multipart/form-data" -->
					    <div class="form-class-nw" >

                       
                         

					    <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="visa-no">Visa Number</label>  
						    <div class="col-sm-5 col-xs-10"><form:input type="text" value="${applicant.visainfo.visa_number}" path="" class="form-control" id="visa-no" readonly="true"/>  
						  </div> </div>


						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="passportno">Passport Number</label>  
						    <div class="col-sm-5 col-xs-10"><form:input type="text" class="form-control" value="${applicant.passport_info.passport_num}"  id="passportno" path="" readonly="true" />  
						  </div> </div>
						  

						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="sname">Surname</label>  
						    <div class="col-sm-5 col-xs-10"><form:input type="text" value="${applicant.passport_info.sur_name}" class="form-control" id="sname" path="" readonly="true" />  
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
						   <div class="col-sm-5 col-xs-10"><textarea class="form-control lg-inp" id="addr" readonly="true">${applicant.passport_info.address}</textarea>  
						  
						  </div></div> 
						  <br/>

						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="phno">Phone Number</label>  
						    <div class="col-sm-5 col-xs-10"><form:input type="text" class="form-control" id="phno" value="${applicant.phone}" path="" readonly="true"/>  
						  </div></div> 
						  
			 	<div id="email_error" class="error_cus" style="color: red;" align="center">Enter Email</div>			        

						   <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="emailid">Email ID<span class="required"></span></label>   
						    <div class="col-sm-5 col-xs-10"><form:input type="email" class="form-control" value="${applicant.email}" id="emailid" path="" readonly="true"/>  
						  </div></div> 
						   

						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="gendr">Gender</label>  
						    <div class="col-sm-5 col-xs-10"> <form:input type="text" class="form-control" value="${applicant.passport_info.gender}" id="gendr" path="" readonly="true"/>  
						  </div> </div>
						
					<fmt:formatDate value="${applicant.passport_info.dob}" pattern="dd-MMM-yyyy" var="dob" />
					<div id="dob_error" class="error_cus" style="color: red;" align="center">Enter Date</div>			        
										 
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
											    <label class="col-sm-4 col-xs-12" for="emailid">Email ID<span class="required"></span></label>   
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
						  
		<form:hidden path="passport_id"/>	
						  

						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="nationality">Nationality</label>  
						    <div class="col-sm-5 col-xs-10"><form:input type="text" class="form-control" id="nationality" value="${applicant.passport_info.nationality}" path="" readonly="true"/>  
						  </div> </div>
						  
<%-- 						  <c:out value="${renew.visainfo.classification }"></c:out>
 --%>						  
						  
						  <!-- classification editing starts -->
						 <fmt:formatDate value="${applicant.passport_info.passport_issueddate}" var="pass_issude" 
                                type="date" pattern="dd-MMM-yyyy" />
						    <fmt:formatDate value="${applicant.passport_info.passport_expirydate}" var="pass_expiry" 
                                type="date" pattern="dd-MMM-yyyy" />
						  
						        <div class="form-group">
                            <label class="col-sm-4 col-xs-12" for="dob">Passport Issued Date</label>
                            <div class="col-sm-5 col-xs-10"><div class='date' id='datetimepicker1'>
                               <form:input type='text' class="form-control" path="" value="${pass_issude}" id="pass_issue" readonly="true" />

                            </div></div>
                          </div>
					
					
					   <div class="form-group">
                            <label class="col-sm-4 col-xs-12" for="dob">Passport Expiry Date</label>
                            <div class="col-sm-5 col-xs-10"><div class='date' id='datetimepicker1'>
                               <form:input type='text' class="form-control" path="" value="${pass_expiry}" id="pass_expiry" readonly="true" />

                            </div></div>
                          </div>
						  
						
						    
						    
						    <div class="form-group" id="gen">  
						    <label class="col-sm-4 col-xs-12" for="visa-type">Visa Type<span class="required"> *</span></label>  
						    <div class="col-sm-5 col-xs-10"> <form:select class="form-control" id="visa-type" path="visainfo.visa_type">
<%-- 							   <form:option value="no" >select</form:option>
 --%>						      <c:if test="${empty renewal.visainfo.visa_type }">
 
 				 				<form:option  hidden="hidden" value="${renew.visainfo.visa_type }"  selected="true" disabled="disabled" style="color:red;" >${renew.visainfo.visa_type }</form:option>
 
							      </c:if>
							      <c:if test="${!empty renewal.visainfo.visa_type }">
 
 				 				<form:option  hidden="hidden" value="${renewal.visainfo.visa_type }"  selected="true" disabled="disabled" style="color:red;" >${renewal.visainfo.visa_type }</form:option>
 
							      </c:if>
							       <c:if test="${!empty visatypes }">
				 
				                  <c:forEach items="${visatypes}" var="visatypes">	
				 	              
                                  <form:option value="${visatypes}">${visatypes}</form:option>
                           
                                  </c:forEach>
                                  </c:if> 
							 				  
							 </form:select></div>  
						  </div> 
						   
					<div id="classi_error" class="error_cus" style="color: red;" align="center">Select Classification</div>
						  
						  
						  
						  <c:if test="${empty renewal.visainfo.classification }">

					   		<div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="duratn1">Classification<span class="required"> *</span></label>  
						    <div class="col-sm-5 col-xs-10"><form:select class="form-control" id="classification" path="visainfo.classification">
<%-- 							   <form:option value="no" >select</form:option> 
 --%>			
                                     <form:option value="${renew.visainfo.classification }" >${renew.visainfo.classification }</form:option>
 
 				  	
                            <%--   <c:if test="${empty renewal.visainfo.classification }">
                                    <form:option value="${renew.visainfo.classification }" >${renew.visainfo.classification }</form:option>
							      </c:if>
  --%>
 
 						   				    					  				    					  
								</form:select>
							</div> 
						   </div> 
                     </c:if>
                            
                    	<c:if test="${!empty renewal.visainfo.classification }">   
                       <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="duratn1">Classification<span class="required"> *</span></label>  
						    <div class="col-sm-5 col-xs-10"><form:select class="form-control" id="classification" path="visainfo.classification">
							   <form:option value="no" >select</form:option> 
						   <form:option  hidden="hidden" value="${renewal.visainfo.classification}"  selected="true" disabled="disabled" style="color:red;" >${renewal.visainfo.classification}</form:option>                               
							   
							  							   				    					  				    					  
								</form:select>
							</div> 
						   </div> 
                       
                       </c:if>
                             
                             
                             <%--  <div class="field-errors">
					    	<label class="col-sm-4 col-xs-12"></label >
					    	<span class="col-sm-5 col-xs-10"><form:errors path="visainfo.category" cssClass="error"/></span></div>
						   --%>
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
						  
						  
						  
						  
						  
						  
				         <!-- classification editing ends -->
						  

						<%-- 
						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="visa-type">Visa Type</label>  
						    <div class="col-sm-5 col-xs-10"><form:input type="text" class="form-control" id="visa-type" value="${applicant.visainfo.visa_type}" path="" readonly="true"/>  
						  </div></div>
							
							<form:hidden path="visainfo.visa_type" value="${applicant.visainfo.visa_type}"/>
			
			
						<div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="visa-type">Classification</label>   
						     <div class="col-sm-5 col-xs-10"><form:input type="text" path=""  value="${applicant.visainfo.classification}" class="form-control" id="visa-type" readonly="true" /></div>  
						  </div> 
						  
						<form:hidden path="visainfo.classification" />
			
 			  

						<div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="visa-type">Category</label>  
						    <div class="col-sm-5 col-xs-10"><form:input type="text" class="form-control" id="categry" value="${category}" path="" readonly="true"/>  
						  </div> </div>
							<form:hidden path="visainfo.category" value="${applicant.visainfo.category }" />

						 --%>
						
						 
						   <fmt:formatDate value="${applicant.arrival_date}" pattern="dd-MMM-yyyy" var="arivaldate" />
						     <fmt:formatDate value="${applicant.departure_date}" pattern="dd-MMM-yyyy" var="departuredate" />
						     
						    
						       <fmt:formatDate value="${applicant.visainfo.issued_date }" pattern="dd-MMM-yyyy" var="parivaldate" />
						     <fmt:formatDate value="${applicant.visainfo.expiry_date }" pattern="dd-MMM-yyyy" var="pdeparturedate" />
						     
						     
<%-- 						       <form:hidden path="visainfo.issued_date" value="${pdeparturedate }" /> 
 --%><%--                                <form:hidden path="visainfo.expiry_date" value="${pdeparturedate }" />
 --%>                                         
						     
						     
						  <%--  <c:out value="${applicant.arrival_date}"></c:out>
                           <c:out value="${dd} "></c:out>   --%>
                           
                           
                           
						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="arrival-calnd-date">Arrival</label>  
						 
						    <div class="col-sm-5 col-xs-10"><div class='date' id='datetimepicker1'>
			                    <form:input value="${arivaldate}" path=""  type="text"  class="form-control" id="" readonly="true" />
			                    <!-- <span class="input-group-addon"><span class="glyphicon glyphicon-calendar"></span>
			                    </span> -->
		                    </div></div>
						  </div> 
						  
						  
						   
						   <!-- previous duration -->
						    <c:if test="${!empty applicant.visainfo.duration }">
						   
						  <%--  <c:out value="${applicant.visainfo.duration}"></c:out> --%>
						    <c:set value="${applicant.visainfo.duration}" var="dur"></c:set>
								<c:choose>
							<c:when test="${dur == 1}">
							
							
							 <div class="form-group" id="dur_one">  
						    <label class="col-sm-4 col-xs-12" for="duratn1">Previous Duration</label>  
						   <div class="col-sm-5 col-xs-10">
						   <form:input type="text" class="form-control " id="" path="" value="${dur} Month" readonly="true"/>  
						 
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
						   <form:input type="text" class="form-control " id="" path="" value="${final1} Years" readonly="true"/>  
						 
							  </div>
							 <!-- <div class="col-sm-5 col-xs-10"><input  type="text" class="form-control preview-style" style="display:none" id="duratn2"/></div> -->
						  </div> 
							
							
							
							</c:when>
							
							
							<c:otherwise>
							  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="duratn1">Previous Duration</label>  
						   <div class="col-sm-5 col-xs-10">
						   <form:input type="text" class="form-control" id="" path="" value="${dur} Months" readonly="true"/>  
						  
							  </div>
							 <!-- <div class="col-sm-5 col-xs-10"><input  type="text" class="form-control preview-style" style="display:none" id="duratn2"/></div> -->
						  </div> 
							</c:otherwise>
							</c:choose>
							</c:if>
	                       <!-- previous duration -->
						 <%--  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="Departure-calnd-date">Departure</label>  
						
						    <div class="col-sm-5 col-xs-10"><div class='date' id='datetimepicker1'>
			                    <form:input value="${departuredate}" path="" type='text' class="form-control" readonly="true" />
			                    <!-- <span class="input-group-addon"><span class="glyphicon glyphicon-calendar"></span>
			                    </span> -->
		                    </div></div> 
						  </div>  --%>
						  

						 

						   <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="date-visa-issued">Old Visa Issued Date</label>  
						   
						    <div class="col-sm-5 col-xs-10"><div class='date' id='datetimepicker1'><!-- <div class='date' id='datetimepicker1'>  -->
			                    <form:input value="${parivaldate }" path="" type='text' class="form-control "  readonly="true"/>  <!-- id="date-visa-issued"  -->
			                   <!--  <span class="input-group-addon"><span class="glyphicon glyphicon-calendar"></span>
			                    </span> -->
		                    </div></div>
						  </div> 
                             
						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="visa-exp-date">Old Visa Expiry Date</label>  
						   
						    <div class="col-sm-5 col-xs-10"><div class='date' id='datetimepicker1'>
			                    <form:input type='text' value="${pdeparturedate}"  path=""  class="form-control" readonly="true" id="quantity2"/> <!-- id="visa-exp-date" -->
			                   <!--  <span class="input-group-addon"><span class="glyphicon glyphicon-calendar"></span>
			                    </span> -->
		                    </div></div>
						  </div> 
						  
						   
						     
						     <%--  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="nationality">Client/Dept./Sponsor Name</label>  
						    <div class="col-sm-5 col-xs-10">
						    	<!-- <div class="col-sm-6 col-xs-8 nation_name"> -->
   									 <form:input type="text" class="form-control" id="client-dept-sponsr" value="" path="sponsor_name" readonly="true" />
                                 <!--  </div> -->
						    </div> 
						  </div>
						   --%>
						   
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
						  
						  
						  
						  
						    
						  <c:if test="${renewal.sponsor_name=='Other' }">
						  <div class="form-group " id="" style="" >  
						    <label class="col-sm-4 col-xs-12" for=""></label>  
						    <div class="col-sm-5 col-xs-10"><form:input type="text" class="form-control" id="sponsor_other" value="" path="sponsor_other" readonly="true"  />
						  </div></div> 
 						</c:if>
						   
						   
						   
						      <%--   <div class="form-group">  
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
						   	
						  </div> --%>
						  
						  
						  <div class="field-errors">
					    	<label class="col-sm-4 col-xs-12"></label >
					    	<span class="col-sm-5 col-xs-10"><form:errors path="renewal_requestdate" cssClass="error"/></span></div>
	                 
			 	<div id="request_error" class="error_cus" style="color: red;" align="center">Enter Date</div>			        
						   
						    <div class="form-group bg-backgrnd">  
						    <label class="col-sm-4 col-xs-12" for="">Visa Renewal Request Date <span class="required"> *</span></label>  
						   
						    <div class="col-sm-5 col-xs-10"><div class='date' id='datetimepicker1'>
			                    <form:input  path="renewal_requestdate" type='text' class="form-control datepicker_max" id="renewal_req_date" />
			                </div></div>
						  </div> 
						   
						      <div class="field-errors">
					    	<label class="col-sm-4 col-xs-12"></label >
					    	<span class="col-sm-5 col-xs-10"><form:errors path="visainfo.duration" cssClass="error"/></span></div>
						   
						     <div id="duration_error" class="error_cus" style="color: red;" align="center">Select Duration</div>
						   
						   			 <div class="form-group bg-backgrnd">  
						    <label class="col-sm-4 col-xs-12" for="duratn1">Visa Renewal Duration <span class="required"> *</span></label>  
						   <div class="col-sm-5 col-xs-10"><form:select class="form-control" id="duratn1"  path="visainfo.duration">
							   
							   
							  <%--  <c:out value="${dura}"></c:out> --%>
							   <c:if test="${!empty dura}">
						    <form:option hidden="hidden" value="0 ">Others</form:option> 
						    </c:if>
							   
							    <form:option value="9">select</form:option>
							     <form:option value="1">1 Month</form:option>
							    <form:option value="3 ">3 Months</form:option>
							    <form:option value="6">6 Months</form:option>
							    <form:option value="12">12 Months</form:option>		
							    <form:option value="0">Others</form:option>				  
							 </form:select> </div>
							 <div class="col-sm-5 col-xs-10"><input  type="text" class="form-control" style="display:none" id="duratn2"/></div>
						  </div> 
						  
						   <div style="" class="form-group" id="dur">  	
						    <%-- <div class="field-errors">
					    	<label class="col-sm-4 col-xs-12"></label >
					    	<span class="col-sm-2 col-xs-10"><form:errors path="visainfo.months" cssClass="error"/></span>
					    	<span class="col-sm-4 col-xs-10"><form:errors path="visainfo.duration_type" cssClass="error"/></span>
					    	</div> --%>
					    	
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
						  </div> </div>
						  
						  <br>
					
					<form:hidden path="visainfo.id"/>
				<form:hidden path="paymentinfo.id"/>
				<form:hidden path="paymentinfo.total_amount"/>
			    <form:hidden path="paymentinfo.processing_fee"/>		  
						  
						     <div class="form-group" id="">  
						    <label class="col-sm-4 col-xs-12" for="Departure-calnd-date">Renew Visa Expiry Date</label>  
						    <div class="col-sm-5 col-xs-10"><div class='date' id='datetimepicker1'>
			                    <form:input type='text' class="form-control datepicker_exp" path="visainfo.expiry_date" id="quantity3" readonly="true" /><!-- readonly="true" datepicker_exp -->
			                  
			                    
		                    </div></div> 
						  </div>
						  
						 <fmt:formatDate value="${renewal.visainfo.expiry_date}" var="newdate" 
                                type="date" pattern="dd-MMM-yyyy" />
									  
						  <form:hidden path="" value="${newdate}" id="depdate"/>
				
						 
						  

                         <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="client-dept-sponsr">Officer Name</label>  
						    <div class="col-sm-5 col-xs-10"><form:input type="text" class="form-control" id="client-dept-sponsr"  value="${username}" path="officer_name" readonly="true" />  
						  </div> </div>
						  

						  
						   <div class="form-group lg-inp">  
						    <label class="col-sm-4 col-xs-12" for="">Remarks</label>  
						    <div class="col-sm-5 col-xs-10"><form:textarea class="form-control lg-inp" id="remarks" path="remarks" ></form:textarea> 
						  </div></div> 
						  
						  
						  
						  
						  
						  	  <c:choose>
						  
						  
						  <c:when test="${!empty lastupdated}">
						  
						
						  
						 <%--  <c:when test="${!empty lastupdated }"> --%>
						  
						 <%--  <c:out value="hello"></c:out> --%>
						   <div class="form-group lg-inp">  
						<label class="col-sm-4 col-xs-12" for="">Last Updated Details</label> 
						    <div class="col-sm-5 col-xs-10"><textarea class="form-control lg-inp" id="remarks" readonly="true">${lastupdated}</textarea> 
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
						  
						  
						  
						  
						  
						  
						  <div class="form-group" align="center" ><label class="form-control preview-style"  style="color: #263c75" >Previous Documents</label> </div>
						  
						  
						  <%--   <c:if test="${!empty documents }">
						  	<c:forEach items="${documents}" var="document" varStatus="loop">
						  		${document.doc_type }  ${document.file_name } 
						  		
						  		<div class="form-group">  
						   <label class="col-sm-4 col-xs-12" for="pay-receipt"> ${document.doc_type }</label>  
						    <div class="col-sm-5 col-xs-10"><form:input type="text" path="" value="${ document.file_name}" class="form-control" id="pay-receipt" readonly="true"/>  
						  </div> 
						  	<!-- Icon -->
						  <div class="col-sm-2 col-xs-2">
					              <a href="#" id="pop_${loop.index }"> 
					          			 <img src="<c:url value="/resources/images/view.png"></c:url>" class="img-thumbnail" alt="" width="30" height="30" style="max-width: inherit;">
					       		   </a>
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
						             </div>
					       
						           </div>
						         </div>
                             </div>
						  	
						  	</c:forEach>
						  
						  </c:if> 
						   --%>
						   
						     <c:if test="${!empty documents }">
						  	<c:forEach items="${documents}" var="document" varStatus="loop">
						  		<%-- ${document.doc_type }  ${document.file_name }  --%>
						  		
						  		
						  		<c:set var="name" value="${document.file_name}"></c:set>
						  		<c:set value="${fn:substringAfter(name, '.')}" var="final2"></c:set>
						  		
						  		
						  		<div class="form-group" id="hide_${document.id}">  
						   <label class="col-sm-4 col-xs-12" for="pay-receipt"> ${document.doc_type }</label>  
						    <div class="col-sm-5 col-xs-10"><form:input type="text" path="" value="${ document.file_name}" class="form-control" id="pay-receipt"/>  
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
<%-- 					     			 <img src="<c:url value="/resources/images/delete_icon.png" ></c:url>" class="img-thumbnail dialog_delete"  id="${document.id}"  alt="" width="30" height="30" style="max-width: inherit;">
 --%>					       		      <%-- <c:out value="${document.id }"></c:out> --%>    <!-- doc_delete -->
					       		   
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
										<a href="${pageContext.request.contextPath}/resources/images/${ document.file_name }" target="_blank">Download</a>
						            
						             
						            
<%-- 						               <img src="${pageContext.request.contextPath}/resources/images/${ document.file_name }" id="imagepreview_${loop.index }" style="width:100%;height:300px;">
 --%>						             </div>
						           
						           </div>
						         </div>
                             </div>
						  	
						  	</c:forEach>
						  
						  </c:if> 
						  
						  
						  
						  <hr>
						  
						<%--   <c:out value="${renewal.id}"></c:out>
						  
						 <c:out value="${renewal.applicant_id}"/> --%>
						  
						 
						   <c:if test="${not empty renewal.id }">
							<form:hidden path="Id" value="${renewal.id}"/>
							<form:hidden path="applicant_id" value="${renewal.applicant_id}"/>
						   </c:if> 
						  
		        	  <div class="form-group" align="center" ><label class="form-control preview-style"  style="color: #263c75" >Renewal Documents</label> </div>
						  
						  
<%-- 						  
						    <c:if test="${!empty documents1 }">
						  	<c:forEach items="${documents1}" var="document1" varStatus="loop">
						  		${document.doc_type }  ${document.file_name } 
						  		
						  		<div class="form-group">  
						   <label class="col-sm-4 col-xs-12" for="pay-receipt"> ${document1.doc_type }</label>  
						    <div class="col-sm-5 col-xs-10"><form:input type="text" path="" value="${ document1.file_name}" class="form-control" id="pay-receipt" readonly="true"/>  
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
						             
										<object style="width:100%;height:300px;"  id="imagepreview_${loop.index }" data="${pageContext.request.contextPath}/resources/images/${ document1.file_name }" >
										</object>
										<a href="${pageContext.request.contextPath}/resources/images/${ document1.file_name }" target="_blank">Download</a>
						             </div>
					       
						           </div>
						         </div>
                             </div>
						  	
						  	</c:forEach>
						  
						  </c:if> 
						  
						   --%>
						  
						  
						    <c:if test="${!empty documents1 }">
						  	<c:forEach items="${documents1}" var="document1" varStatus="loop">
						  		<%-- ${document.doc_type }  ${document.file_name }  --%>
						  		
						  		
						  		<c:set var="name" value="${document1.file_name}"></c:set>
						  		<c:set value="${fn:substringAfter(name, '.')}" var="final2"></c:set>
						  		
						  		
							<div class="form-group">  
						   <label class="col-sm-4 col-xs-12" for="pay-receipt"> ${document1.doc_type }</label>  
						    <div class="col-sm-5 col-xs-10"><form:input type="text" path="" value="${ document1.file_name}" class="form-control" id="pay-receipt" readonly="true"/>  
						  </div> 
						  	<!-- Icon -->
						  <div class="col-sm-2 col-xs-2">
					              <a href="#" id="pop_r${loop.index }"> 
					               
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
					     			 <img src="<c:url value="/resources/images/delete_icon.png" ></c:url>" class="img-thumbnail dialog_delete"  id="${document1.id}"  alt="" width="30" height="30" style="max-width: inherit;">
					       		      <%-- <c:out value="${document.id }"></c:out> --%>    <!-- doc_delete -->
					       		   
					       </div>
						  
						  </div>
						  
						  
						   <div class="modal fade" id="imagemodal_r${loop.index }" tabindex="-1" role="dialog" aria-labelledby="myModalLabel" aria-hidden="true">
						         <div class="modal-dialog">
						           <div class="modal-content">
						             <div class="modal-header">
						               <button type="button" class="close" data-dismiss="modal"><span aria-hidden="true">&times;</span><span class="sr-only">Close</span></button>              
						             </div>
						             <div class="modal-body">
						            
						             <c:choose>
					            
					                    <c:when test="${final2 == 'docx' || final2 == 'doc'}">
					                    <a href="${pageContext.request.contextPath}/resources/images/${document1.file_name}" target="_blank">
					                    
										<object style="width:100%;height:300px;"  id="imagepreview_r${loop.index}" data="${pageContext.request.contextPath}/resources/images/download3.png" >
										</object>
										</a>
										</c:when>
										<c:otherwise>
										
										<object style="width:100%;height:300px;"  id="imagepreview_r${loop.index}" data="${pageContext.request.contextPath}/resources/images/${document1.file_name}" >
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
						  
						
						    <div class="form-group text-center">
							  <button type="submit" class="btn btn-primary rectborder" id="pre_renewal">Preview</button>
							    
							  <button type="button" class="btn btn-primary rectborder" id="search_back">Cancel</button>       	<!-- renew_cancelbtn	 -->	    
						  
						    </div>						    
						    </div>
						</form:form>		
					</div>			
			    </div> 
            </div>
       </div>  
    </div>  
    <!--main body part**ends-->
    
    </tiles:putAttribute>
    </tiles:insertDefinition>