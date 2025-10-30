<%@ taglib uri="http://tiles.apache.org/tags-tiles" prefix="tiles" %>
<%@ taglib uri="http://www.springframework.org/tags/form" prefix="form" %>
<%@ taglib uri="http://www.springframework.org/tags" prefix="spring" %> 
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
 <%@ taglib uri = "http://java.sun.com/jsp/jstl/functions" prefix = "fn" %>
  <%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
 

<tiles:insertDefinition name="innerTemplate">
    <tiles:putAttribute name="body">
    
  
    <!--main body part starts-->
    <div class="container">  	  
        <div class="maindiv">  
		    <div class="panel panel-default panel-style">  
		      
		      <div class="panel-body panel-border-black">
		    
			    <div class="tbll">
					<h1>VISA APPLICATION - DIRECTOR PREVIEW</h1>  
					<br/><br/>
					
					    <form:form action="${pageContext.request.contextPath}/visa/checkavailability/directorapproval/${id}/${status}" method="post" commandName="applicantinfo">  
					    <div class="form-class-nw" >
						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="passportno">Passport Number</label>  
						    <div class="col-sm-5 col-xs-10"><form:input type="text"  path="passport_info.passport_num" class="form-control preview-style" id="passportno" readonly="true"/></div> 
						  </div> 
						  
						  <form:hidden path="passport_info.rev_id"  id="revid"/>
				          <form:hidden path="passport_info.app_id"/>
				          <form:hidden path="passport_info.country_name"/>
				          <form:hidden path="passport_info.id"/>
						  <form:hidden path="visainfo.id"/>
						  <form:hidden path="passport_info.previous_passid"/>
						  <form:hidden path="paymentinfo.id"/>
					      <form:hidden path="paymentinfo.is_invoiced"/>
				          

						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="sname">Surname</label>  
						    <div class="col-sm-5 col-xs-10"><form:input type="text" path="passport_info.sur_name" class="form-control preview-style" id="sname" readonly="true"/></div> 
						  </div> 
						  
                          
						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="fname">First Name</label>  
						    <div class="col-sm-5 col-xs-10"><form:input type="text" path="passport_info.first_name" class="form-control preview-style" id="fname" readonly="true"/></div>  </div>
						    

						    <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="mname">Middle Name</label>  
						    <div class="col-sm-5 col-xs-10"><form:input type="text" path="passport_info.middle_name" class="form-control preview-style" id="mname" readonly="true"/> </div> 
						  </div> 
						  
			              <form:hidden path="create_date"/>
						  
						 
						  <div class="form-group lg-inp">  
						    <label class="col-sm-4 col-xs-12" for="addr">Address</label>  
						    <div class="col-sm-5 col-xs-10"><form:textarea path="passport_info.address" class="form-control lg-inp preview-style" id="addr" readonly="true"></form:textarea> </div>
						  </div> 
						  <br/>

						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="phno">Phone Number</label>  
						    <div class="col-sm-5 col-xs-10"><form:input type="text" path="phone" class="form-control preview-style" id="phno" readonly="true"/></div> 
						  </div> 
						  

						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="emailid">Email ID</span></label>   
						    <div class="col-sm-5 col-xs-10"><form:input type="email" path="email" class="form-control preview-style" id="emailid" readonly="true"/> </div>
						  </div> 
						  
                          
                         
						  
						   <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="gendr">Gender</label>  
						     <div class="col-sm-5 col-xs-10"><form:input type="text" path="passport_info.gender" class="form-control preview-style" id="gendr" readonly="true"/></div>  
						  </div> 
						
							<div class="form-group">
                            <label class="col-sm-4 col-xs-12" for="dob">Date of Birth</label>
                            <div class="col-sm-5 col-xs-10"><div class='date' id='datetimepicker1'>
                               <form:input type='text' class="form-control preview-style" path="passport_info.dob" id="" readonly="true" />

                            </div></div>
                          </div>
						  
						  

						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="nationality">Nationality</label>  
						    <div class="col-sm-5 col-xs-10"><form:input type="text" path="passport_info.nationality" class="form-control preview-style" id="nationality" readonly="true"/>   </div> 
						  </div> 
						  


                           <div class="form-group">
                            <label class="col-sm-4 col-xs-12" for="dob">Passport Issued Date</label>
                            <div class="col-sm-5 col-xs-10"><div class='date' id='datetimepicker1'>
                               <form:input type='text' class="form-control preview-style" path="passport_info.passport_issueddate" id="pass_issue" readonly="true"/>

                            </div></div>
                          </div>
					
					
					   <div class="form-group">
                            <label class="col-sm-4 col-xs-12" for="dob">Passport Expiry Date</label>
                            <div class="col-sm-5 col-xs-10"><div class='date' id='datetimepicker1'>
                               <form:input type='text' class="form-control preview-style" path="passport_info.passport_expirydate" id="pass_expiry" readonly="true"/>

                            </div></div>
                          </div>
						  
						
							
							<div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="visa-type">Visa Type</label>   
						     <div class="col-sm-5 col-xs-10"><form:input type="text" path="visainfo.visa_type"  value="" class="form-control preview-style" id="visa-type" readonly="true" /></div>  
						  </div> 
						  
						 
						  
						  

						 <%--  <div class="form-group sel-icon-hide">  
						    <label class="col-sm-4 col-xs-12" for="categry">Category</label>  
						    <div class="col-sm-5 col-xs-10"><form:select path="visainfo.category" class="form-control preview-style " id="categry" disabled="disabled">
							    <form:option value="Single">Single</form:option>
							    <form:option value="Multiple">Multiple</form:option>
							    <form:option value="Others">Others</form:option>							  
							</form:select>  </div>
						  </div>  --%>
						  
						  
						 
						  
						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="categry">Category</label>  
						     <div class="col-sm-5 col-xs-10"><form:input type="text" path=""  value="${category}" class="form-control preview-style" id="categy" readonly="true"/></div>  
						  </div>
						  
						<%--   <c:out value="${applicantinfo.visainfo.category }"></c:out> --%>
						  
                            <form:hidden path="visainfo.category" />
                            
                            
                            
                            
                            
							<div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="visa-type">Classification</label>   
						     <div class="col-sm-5 col-xs-10"><form:input type="text" path="visainfo.classification"  value="" class="form-control preview-style" id="visa-type" readonly="true" /></div>  
						  </div> 
						  
                            
                            
                            
                            
                            
                             <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="arrival-calnd-date">Arrival</label>  
						   <!--  <input type="text" class="form-control" id="arrival-calnd-date">   -->
						    <div class="col-sm-5 col-xs-10"><div class='' id=''>
			                      <form:input type='text' path="arrival_date" class="form-control preview-style" readonly="true"/>
			                  </div>  
		                    </div>
						  </div> 


						
							  
						 <c:set value="${applicantinfo.visainfo.duration}" var="dur"></c:set>
						 <c:choose>
						 <c:when test="${dur == 1}">
							
							
						 <div class="form-group" id="dur_one">  
						 <label class="col-sm-4 col-xs-12" for="duratn1">Duration</label>  
						 <div class="col-sm-5 col-xs-10">
						 <form:input type="text" class="form-control preview-style" id="" path="" value="${dur} Month" readonly="true"/>  
						 </div>
						 </div> 
							
						</c:when>
							
						<c:when test="${dur>12 && type == 0}">
						<c:set value="${dur/12 }" var="year"></c:set>
							
						<c:set value="${fn:substringBefore(year, '.')}" var="final1"></c:set>
							<%-- <c:out value="${final1 }"></c:out> --%>
							
						 <div class="form-group" id="dur_one">  
						 <label class="col-sm-4 col-xs-12" for="duratn1">Duration</label>  
						 <div class="col-sm-5 col-xs-10">
						 <form:input type="text" class="form-control preview-style" id="" path="" value="${final1} Years" />  
						 
					     </div>
							 <!-- <div class="col-sm-5 col-xs-10"><input  type="text" class="form-control preview-style" style="display:none" id="duratn2"/></div> -->
						  </div> 
						</c:when>
						
						<c:when test="${dur>12 && type == 1}">
					
							
						 <div class="form-group" id="dur_one">  
						 <label class="col-sm-4 col-xs-12" for="duratn1">Duration</label>  
						 <div class="col-sm-5 col-xs-10">
						 <form:input type="text" class="form-control preview-style" id="" path="" value="${dur} Months" />  
						 
					     </div>
							 <!-- <div class="col-sm-5 col-xs-10"><input  type="text" class="form-control preview-style" style="display:none" id="duratn2"/></div> -->
						  </div> 
						</c:when>
						
						<c:otherwise>
					    <div class="form-group">  
					    <label class="col-sm-4 col-xs-12" for="duratn1">Duration</label>  
					    <div class="col-sm-5 col-xs-10">
						<form:input type="text" class="form-control preview-style" id="" path="" value="${dur} Months" />  
						  
						</div>
							 <!-- <div class="col-sm-5 col-xs-10"><input  type="text" class="form-control preview-style" style="display:none" id="duratn2"/></div> -->
						</div> 
						</c:otherwise>
						</c:choose>
						
						
					<%-- 	<c:out value="${applicantinfo.status }"></c:out>
						<c:if test="${applicantinfo.status == 'need_dtl_initial'}">
						
						 <div class="form-group" id="dur_one">  
						    <label class="col-sm-4 col-xs-12" for="">Duration</label>  
						   <div class="col-sm-5 col-xs-10">
						   <form:input type="text" class="form-control preview-style" id="duratn_one" path="visainfo.duration" value="" readonly="true"/>  
						 
							  </div></div>
						
						</c:if>
	 --%>
						<%-- <form:hidden path="visainfo.duration"/> --%>
						  
						 <form:hidden path="visainfo.duration"/>
						  <form:hidden path="visainfo.duration_type"/>
						  <form:hidden path="visainfo.months"/>
						 
							  
							  
		
						  

						 
						  

						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="Departure-calnd-date">Expiry Date</label>  
						    <!-- <input type="text" class="form-control" id="Departure-calnd-date"> --> 
						    <div class="col-sm-5 col-xs-10"><div class='' id=''>
			                     <form:input type='text' path="departure_date" class="form-control preview-style" readonly="true" />
			                    
		                    </div> </div>
						  </div> 
						  

						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="visa-rq-received">Visa Request Received</label>  
						    <!-- <input type="text" class="form-control" id="visa-rq-received"> -->  
						    <div class="col-sm-5 col-xs-10"><div class='' id=''>
			                    <form:input type='text' path="visainfo.request_date" class="form-control preview-style" readonly="true" />
			                    
		                    </div></div>
						  </div> 
						  
                          <form:hidden path="visainfo.visa_number" value="${visainfo.visa_number}"/>

					 	<%--   <div class="form-group">  
						   <label class="col-sm-4 col-xs-12" for="visa-no">Visa Number</label>  
						   <div class="col-sm-5 col-xs-10"> <form:input type='hidden' class="form-control preview-style" value="${visainfo.visa_number}" path="visainfo.visa_number" id="visa-no" readonly="readonly"/>  
						  </div> </div> --%>
						  
<%--
						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="date-visa-issued">Date Visa Issued</label>  						   
						    <div class="col-sm-5 col-xs-10"><div class='' id=''>
			                    <input type='text' class="form-control preview-style" id="date-visa-issued" readonly/>
			                   
		                    </div> </div>	
						  </div> 
						  


						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="visa-exp-date">Visa Expiry Date</label>  					
						    <div class="col-sm-5 col-xs-10"><div class='' id=''>
			                    <input type='text' class="form-control preview-style" id="visa-exp-date" readonly/>			                   
		                    </div> </div>
						  </div> 
						   --%>

						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="nationality">Client/Dept./Sponsor Name</label>  
						    <div class="col-sm-5 col-xs-10">
						    	<div class="col-sm-6 col-xs-8 nation_name">
   									 <form:input type="text" class="form-control preview-style" id="sponsor_name" path="sponsor_name" readonly="true" />
                                  </div>
						    </div>   
						   	
						  </div>
						  <c:if test="${applicantinfo.sponsor_name=='Other' }">
						  <div class="form-group " id="" style="" >  
						    <label class="col-sm-4 col-xs-12" for=""></label>  
						    <div class="col-sm-5 col-xs-10"><form:input type="text" class="form-control preview-style" id="sponsor_other" path="sponsor_other" readonly="true"  />
						  </div></div> 
 						</c:if>
					
						   
						   <%--   <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="nationality">Client/Dept./Sponsor Name</label>  
						    <div class="col-sm-5 col-xs-10">
						    	<div class="col-sm-6 col-xs-8 nation_name">
   									 <form:input type="text" class="form-control preview-style" id="sponsor_name" path="sponsor_name" readonly="true" />
						    	
                                             
                                  </div>
                                  
                                  <c:if test="${applicantinfo.sponsor_name=='Other' }">
						    	<div class="col-sm-6 col-xs-4" id="spp">
						             <form:input type="text" class="form-control preview-style" id="sponsor_other" path="sponsor_other" readonly="true"  />
						    	</div>
						    	</c:if>
						    </div>    <!-- onblur="this.value=removeSpaces(this.value)" -->
						   	
						  </div> --%>
						   
						   

						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="officer-name">Officer Name</label>  
						    <div class="col-sm-5 col-xs-10"> <form:input type="text" path="officer_name" class="form-control preview-style" readonly="true"  id="officer-name"/>  
						  </div> </div>
						  

						 <%--  <div class="form-group sel-icon-hide">  
						    <label class="col-sm-4 col-xs-12" for="eligible-waiver">Eligible For Fee Waiver</label>  
						   <div class="col-sm-5 col-xs-10"><form:select path="visainfo.fee_waiver" class="form-control preview-style" disabled="disabled"  id="eligible-waiver">
							    <form:option value="1">Yes</form:option>
							    <form:option value="0">No</form:option>							  
							 </form:select></div>  
						  </div>  --%>
						  

						<%--   <div class="form-group sel-icon-hide">  
						   <label class="col-sm-4 col-xs-12" for="eligible-visa">Eligible For Visa</label>  
						   <div class="col-sm-5 col-xs-10"><form:select path="is_eligible" class="form-control preview-style" disabled="disabled"  id="eligible-visa">
							    <form:option value="0">Yes</form:option>
							    <form:option value="1">No</form:option>							  
							 </form:select></div> 
						  </div>  --%>
						
						
						<c:set value="${applicantinfo.visainfo.fee_waiver}" var="fee"></c:set>
						  <c:if test="${fee == 0}">
						  <c:set value="No" var="y"></c:set>
						  </c:if>
						   <c:if test="${fee == 1}">
						  <c:set value="Yes" var="y"></c:set>
						  </c:if>
   <c:set var="sum"><fmt:formatNumber type="number" minFractionDigits="2" maxFractionDigits="2" value="${applicantinfo.paymentinfo.total_amount}" /></c:set>
	<c:set var="processfee"><fmt:formatNumber type="number" minFractionDigits="2" maxFractionDigits="2" value="${applicantinfo.paymentinfo.processing_fee}" /></c:set>
	<c:set var="specialfee"><fmt:formatNumber type="number" minFractionDigits="2" maxFractionDigits="2" value="${applicantinfo.paymentinfo.special_fee}" /></c:set>
						  
						 

                            <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="processing_fee">Visa Fee</label>
						    <div class="col-sm-5 col-xs-10">
						    <form:input type="text" class="form-control preview-style" id="visa_fee" value="${sum}" path="paymentinfo.total_amount" readonly="true"/>  
						      
						  </div></div> 
						  
						   <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="processing_fee">Processing Fee</label>   
						    <div class="col-sm-5 col-xs-10">
						    <form:input type="text" class="form-control preview-style" id="processing_fee" value="${processfee}" path="paymentinfo.processing_fee" readonly="true" /> 
						  </div></div> 
						  
						  
						   <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="special_fee">Special Fee</label>   
						    <div class="col-sm-5 col-xs-10">
						    <form:input type="text" class="form-control preview-style" id="special_fee" value="${specialfee}"  path="paymentinfo.special_fee" /> 
						  </div>
						  <div class="col-sm-2 col-xs-2">
						  	
<%-- 					       <form:checkbox path="paymentinfo.is_special_fee" id="is_special_fee"/>
 --%>					     
                           <form:hidden path="paymentinfo.is_special_fee" id="is_special_fee_preview"/>
                                
                               </div>
						  
						  </div>


							  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="">Fee Waiver</label>  
						   <div class="col-sm-5 col-xs-10"> <form:input type="text" path="" value="${y}" class="form-control preview-style" readonly="true"  id="fee-waiver1"/>  
						  </div> </div>
						  
						  <form:hidden path="visainfo.fee_waiver"/>

							  <c:set value="${applicantinfo.is_eligible}" var="eligible"></c:set>
						  <c:if test="${eligible == false}">
						  <c:set value="Yes" var="y"></c:set>
						  </c:if>
						   <c:if test="${eligible == true}">
						  <c:set value="No" var="y"></c:set>
						  </c:if>

                              

							  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="">Eligible For Visa</label>  
						   <div class="col-sm-5 col-xs-10"> <form:input type="text" path="" value="${y}" class="form-control preview-style" readonly="true"  id="eligible-visa"/>  
						  </div> </div>
						
						
						 <form:hidden path="is_eligible"/>
						
						
					<%-- 	  
						   <c:if test="${applicantinfo.visainfo.fee_waiver==0}">
						        <div class="form-group sel-icon-hide">  
						   <label class="col-sm-4 col-xs-12" for="director-approval"> Director Approval</label>  
						   <div class="col-sm-5 col-xs-10"><form:select path="visainfo.director_approval" class="form-control preview-style" id="director-approval1">
							    <form:option value="0">Approve</form:option>
							    <form:option value="1">Reject</form:option>	
							     <form:option value="2">Need Further Details</form:option>						  
							 </form:select> </div>
						  </div> 
						
                          --%>
                        
                          
                          
                          <c:set value="${applicantinfo.visainfo.director_approval}" var="approv"></c:set>
						  <c:if test="${approv == 0 }">
						  <c:set value="Approve" var="app"></c:set>
						  </c:if>
						   <c:if test="${approv == 1 }">
						  <c:set value="Reject" var="app"></c:set>
						  </c:if>
						   <c:if test="${approv == 2 }">
						  <c:set value="Need Further Details" var="app"></c:set>
						  </c:if>
						  
						  
						  
						<%--   <div class="form-group">  
						   <label class="col-sm-4 col-xs-12" for="director-approval"> Director Approval</label>  
						    <div class="col-sm-5 col-xs-10"><form:input type="text" class="form-control preview-style"  path="" value="${app}" id="director_approval1" readonly="true"/>  
						  </div> </div>
                          
						  		
						  		<form:hidden path="visainfo.director_approval"/> --%>
						  		<%-- 
						  		  <div class="form-group lg-inp" id="reason1">  
						    <label class="col-sm-4 col-xs-12" for="resn">Reason</label>  
						    <div class="col-sm-5 col-xs-10"><form:textarea class="form-control lg-inp preview-style" id="resn" path="visainfo.reason" readonly="true"></form:textarea>  
						  </div></div> 
						  <br/>
						   	 --%>
						<%--  
						   <div class="form-group lg-inp">  
						    <label class="col-sm-4 col-xs-12" for="">Remarks</label>  
						    <div class="col-sm-5 col-xs-10"><form:textarea path="remarks" class="form-control lg-inp preview-style" readonly="true" id="remarks"></form:textarea> 
						  </div> </div>
						  
						   --%>
						         <!-- UPLOAD POP UP STARTS-->
                          
                           
                             <c:if test="${!empty documents }">
						  	<c:forEach items="${documents}" var="document" varStatus="loop">
						  		<%-- ${document.doc_type }  ${document.file_name }  --%>
						  		
						  			<c:set var="name" value="${document.file_name}"></c:set>
						  		<c:set value="${fn:substringAfter(name, '.')}" var="final2"></c:set>
						  		
						  		
						  		<div class="form-group">  
						   <label class="col-sm-4 col-xs-12" for="pay-receipt"> ${document.doc_type }</label>  
						    <div class="col-sm-5 col-xs-10"><form:input type="text" path="" value="${ document.file_name}" class="form-control preview-style" id="pay-receipt" readonly="true"/>  
						  </div> 
						  	<!-- Icon -->
						  <div class="col-sm-2 col-xs-2">
						  
						  <a href="#" id="pop_${loop.index }" class="pop_class"> 
					               
					                <c:choose>
					            
					                  <c:when test="${final2 == 'docx' || final2 == 'doc'}">
					                    
					          	   <img src="<c:url value="/resources/images/download.png"></c:url>" class="img-thumbnail" alt="" width="30" height="30" style="max-width: inherit;">
					                    
					                    </c:when>
					              
					              <c:otherwise>
					              
					          			 <img src="<c:url value="/resources/images/view.png"></c:url>" class="img-thumbnail" alt="" width="30" height="30" style="max-width: inherit;">
					          	  </c:otherwise>
					          			  
					          	  </c:choose>
					              
					              </a>
						  
					              <%-- <a href="#" id="pop_${loop.index }"> 
					          			 <img src="<c:url value="/resources/images/view.png"></c:url>" class="img-thumbnail" alt="" width="30" height="30" style="max-width: inherit;">
					       		   </a>
					       		    --%>
					       </div>
						  
						  </div>
						  
						  
						   <div class="modal fade" id="imagemodal_${loop.index }" tabindex="-1" role="dialog" aria-labelledby="myModalLabel" aria-hidden="true">
						          <div class="modal-dialog" style="width:75%;height:90%;">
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
						             
						             
						             <%-- 
										<object style="width:100%;height:300px;"  id="imagepreview_${loop.index }" data="${pageContext.request.contextPath}/resources/images/${ document.file_name }" >
										</object> --%>
										<a href="${pageContext.request.contextPath}/resources/images/${ document.file_name }" target="_blank">Download</a>
						             </div>
					       
						           </div>
						         </div>
                             </div>
						  	
						  	</c:forEach>
						  
						  </c:if> 
						  
						<!--   UPLOAD POP UP ENDS -->

						    <fieldset class="fieldsetstyle field-custom">
								<legend class="lagendstyle leg-custom">Previous History</legend>
			                    
			                    <table class="table table-bordered table-responsive table-condensed" id="results_preview">
								  <thead>
								    <tr>      
								      <th class="c-black">Visa No.</th>     
								      <th class="c-black">Passport No.</th>
								      <th class="c-black">Name</th>
								      <!-- <th class="c-black ndisplay">DOB</th> -->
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

							
							<br/>
							
                             <fieldset class="fieldsetstyle field-custom">
								<legend class="lagendstyle leg-custom">Passport Details</legend>
			                    <table class="table table-bordered table-responsive table-condensed" id="results1_preview">
								  <thead>
								    <tr>      
								    <th class="c-black">Passport No.</th>
                                      <th class="c-black ndisplay">Nationality</th>
								      <th class="c-black">Sur Name.</th>
								      <th class="c-black">First Name.</th>

								      <!-- <th class="c-black ndisplay">Issuing Country</th>
								      <th class="c-black ndisplay">Place Of Issue</th>
								      <th class="c-black">Issued Date</th>
								      <th class="c-black">Expiration Date</th>
								      <th class="c-black">Passport Type</th>	 -->	     
								    </tr>
								  </thead>
								
								</table>
                            </fieldset>
						  
<%-- 				<c:out value="${applicantinfo.visainfo.director_approval }"></c:out>
 --%>				
				<c:if test="${applicantinfo.visainfo.director_approval==0 }">
				
						   <c:if test="${!empty applicantinfo.visainfo.reason || applicantinfo.visainfo.director_approval == 0}">
                     				<div class="form-group lg-inp">  
						  			<label class="col-sm-4 col-xs-12" for="resn">Reason From Director</label>  
								    <div class="col-sm-5 col-xs-10"><textarea class="form-control lg-inp preview-style" id="resn"  readonly="true">${applicantinfo.visainfo.reason }</textarea>  
								 	</div></div> 
							  <br/>
						  
							</c:if>	  
						</c:if>	
						  
						    <div class="form-group">  
						   <label class="col-sm-4 col-xs-12" for="director-approval"> Director Approval</label>  
						    <div class="col-sm-5 col-xs-10"><form:input type="text" class="form-control preview-style"  path="" value="${app}" id="director_approval1" readonly="true"/>  
						  </div> </div>
                          
						  		
						  		<form:hidden path="visainfo.director_approval"/>
						  
						 <%-- <c:if test="${!empty applicantinfo.visainfo.reason}">  --%>
						  <div class="form-group lg-inp" id="reason1">  
						    <label class="col-sm-4 col-xs-12" for="resn">Reason</label>  
						    <div class="col-sm-5 col-xs-10"><form:textarea class="form-control lg-inp preview-style" id="resn" path="visainfo.reason" readonly="true"></form:textarea>  
						  </div></div> 
						  <br/>
						 <%--  </c:if> --%>
						   
						   <div class="form-group lg-inp">  
						    <label class="col-sm-4 col-xs-12" for="">Remarks</label>  
						    <div class="col-sm-5 col-xs-10"><form:textarea path="remarks" class="form-control lg-inp preview-style" readonly="true" id="remarks"></form:textarea> 
						  </div> </div>
						  
						  
						  
						  <div class="form-group lg-inp">  
						    <label class="col-sm-4 col-xs-12" for="remarks">Last Updated Details</label>  
						     <div class="col-sm-5 col-xs-10"><form:textarea path="remark_details" class="form-control lg-inp preview-style" id="remarks" readonly="true"></form:textarea> </div> 
						  </div> 
						
						
						  
						  						 
						<div class="form-group text-center">							
							  <button type="submit" class="btn btn-primary rectborder" id="submit">Submit</button> 
							 <!--  <button id="edit_preview" class="btn btn-primary rectborder"> Edit </button> -->
							 
							<!--   <a href="javascript:history.go(-1).location.reload()">
                          
                          <button type="button" class="btn btn-primary rectborder">Edit</button>
                          </a> -->
							 
							  <button type="button" id="edit_preview22" onclick="window.location.href='/visa/visa/checkavailability/directorapproval/${id}/${status}'"  class="btn btn-primary rectborder"> Edit </button>      <%-- 	onclick="window.location.href='/visa/visa/applynew/${sav_id}'"	--%>	    
							 
							 
						    </div>
						    </div>							
						</form:form>		
						</div>  		
			    </div> 
            </div>
            

  
        </div>
    </div>  
    <!--main body part**ends-->


</body>
</tiles:putAttribute>
</tiles:insertDefinition>
