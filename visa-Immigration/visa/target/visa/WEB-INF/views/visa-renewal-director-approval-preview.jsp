<%@ taglib uri="http://www.springframework.org/tags/form" prefix="form" %>
<%@ taglib uri="http://www.springframework.org/tags" prefix="spring" %> 
<%@ taglib uri="http://tiles.apache.org/tags-tiles" prefix="tiles" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
  <%@ taglib uri = "http://java.sun.com/jsp/jstl/functions" prefix = "fn" %>

 

<tiles:insertDefinition name="innerTemplate">
    <tiles:putAttribute name="body">
 
 <div class="container">  	   
        <div class="maindiv"> 
		    <div class="panel panel-default panel-style">   
		      
		      <div class="panel-body panel-border-black">
		    
			    <div class="tbll">
					<h1>VISA RENEWAL APPLICATION - CHECK ELIGIBILITY PREVIEW </h1>  <!-- CHECK ELIGIBILITY -->
				<%--  <c:out value="${renewal.status}"></c:out>  --%>
					
					<br/>
					    <form:form action="${pageContext.request.contextPath}/renewal/checkavailability/directorapproval/${id}/${rstatus}/${pid}/preview/submit" method="post" commandName="renewal" >  
					    <div class="form-class-nw">
					    <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="visa-no">Visa Number</label>  
						    <div class="col-sm-5 col-xs-10"><form:input type="text" class="form-control preview-style" value="${applicant.visainfo.visa_number }" path="" readonly="true" id="visa-no"/>  
						  </div> </div>

                            <form:hidden path="" value="${applicant.passport_info.rev_id }" id="re_revid"/>

						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="passportno">Passport Number</label>  
						    <div class="col-sm-5 col-xs-10"><form:input type="text" class="form-control preview-style" value="${applicant.passport_info.passport_num}" path="" readonly="true" id="passportno"/>  
						  </div> </div>
						  

						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="sname">Surname</label>  
						    <div class="col-sm-5 col-xs-10"><form:input type="text" class="form-control preview-style" value="${applicant.passport_info.sur_name}" path="" readonly="true"  id="sname"/>  
						  </div></div> 
						  
                          
						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="fname">First Name</label>  
						    <div class="col-sm-5 col-xs-10"><form:input type="text" class="form-control preview-style" value="${applicant.passport_info.first_name}" path="" readonly="true"  id="fname"/></div></div>  
						    

						    <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="mname">Middle Name</label>  
						    <div class="col-sm-5 col-xs-10"><form:input type="text" class="form-control preview-style" value="${applicant.passport_info.middle_name}" path="" readonly="true"  id="mname"/>  
						  </div> </div>
						  

						  <div class="form-group lg-inp">  
						    <label class="col-sm-4 col-xs-12" for="addr">Address</label>  
						   <div class="col-sm-5 col-xs-10"><textarea class="form-control lg-inp preview-style" readonly="true"  id="addr">${applicant.passport_info.address}</textarea>
						  </div></div> 
						  

						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="phno">Phone Number</label>  
						    <div class="col-sm-5 col-xs-10"><form:input type="text" class="form-control preview-style" value="${applicant.phone}" path="" readonly="true"  id="phno"/>  
						  </div></div> 
						  

						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="emailid">Email ID</label>   
						    <div class="col-sm-5 col-xs-10"><form:input type="email" class="form-control preview-style" value="${applicant.email}" path=""  id="emailid" readonly="true"/>  
						  </div></div> 
						  

							 <form:hidden path="applicant_id"/>
 						  	 <form:hidden path="passport_id"/>
 						 	 <form:hidden path="visainfo.id"/>
 						 	 <form:hidden path="paymentinfo.id"/>
					         <form:hidden path="paymentinfo.is_invoiced"/>				  	      
 
 
                               <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="gendr">Gender</label>  
						     <div class="col-sm-5 col-xs-10"><form:input type="text" path="" value="${applicant.passport_info.gender}" class="form-control preview-style" id="gendr" readonly="true"/></div>  
						  </div> 
						  
						  <fmt:formatDate value="${applicant.passport_info.dob}" pattern="dd-MMM-yyyy" var="dob" />
										 
						<div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="dob">Date of Birth</label>  
						 	    <div class="col-sm-5 col-xs-10"><div class='date' id='datetimepicker1'>
			                    <form:input value="${dob}" path=""  type="text"  class="form-control preview-style" id="" readonly="true" />
			                 
		                    </div></div>
						  </div>  
						  

						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="nationality">Nationality</label>  
						    <div class="col-sm-5 col-xs-10"><form:input type="text" class="form-control preview-style" value="${applicant.passport_info.nationality}" path="" id="nationality" readonly="true"/>  
						  </div> </div>
						  

                           <fmt:formatDate value="${applicant.passport_info.passport_issueddate}" var="pass_issude" 
                                type="date" pattern="dd-MMM-yyyy" />
						    <fmt:formatDate value="${applicant.passport_info.passport_expirydate}" var="pass_expiry" 
                                type="date" pattern="dd-MMM-yyyy" />
						  
						        <div class="form-group">
                            <label class="col-sm-4 col-xs-12" for="dob">Passport Issued Date</label>
                            <div class="col-sm-5 col-xs-10"><div class='date' id='datetimepicker1'>
                               <form:input type='text' class="form-control preview-style" path="" value="${pass_issude}" id="pass_issue" readonly="true" />

                            </div></div>
                          </div>
					
					
					   <div class="form-group">
                            <label class="col-sm-4 col-xs-12" for="dob">Passport Expiry Date</label>
                            <div class="col-sm-5 col-xs-10"><div class='date' id='datetimepicker1'>
                               <form:input type='text' class="form-control preview-style" path="" value="${pass_expiry}" id="pass_expiry" readonly="true" />

                            </div></div>
                          </div>
					
							<%-- <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="visa-type">Visa Type</label>   
						     <div class="col-sm-5 col-xs-10"><form:input type="text" path=""  value="${applicant.visainfo.visa_type}" class="form-control preview-style" id="visa-type" readonly="true" /></div>  
						  </div> 
						  
						  <form:hidden path="visainfo.visa_type"/>
						  
						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="visa-type">Classification</label>   
						     <div class="col-sm-5 col-xs-10"><form:input type="text" path=""  value="${applicant.visainfo.classification }" class="form-control preview-style" id="visa-type" readonly="true" /></div>  
						  </div> 
						  
						<form:hidden path="visainfo.classification" />
			

						  
						    <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="categry">Category</label>  
						     <div class="col-sm-5 col-xs-10"><form:input type="text" path="" value="${category}" class="form-control preview-style" id="categry" readonly="true"/></div>  
						  </div> 
						  
						  
						  <form:hidden path="visainfo.category"/> --%>
						  
						  
						    <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="visa-type">Visa Type</label>   
						     <div class="col-sm-5 col-xs-10"><form:input type="text" path="visainfo.visa_type"  value="" class="form-control preview-style" id="visa-type" readonly="true" /></div>  
						  </div> 
						  
<%-- 						  <form:hidden path="visainfo.visa_type"/>
 --%>						  
						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="visa-type">Classification</label>   
						     <div class="col-sm-5 col-xs-10"><form:input type="text" path="visainfo.classification"  value="" class="form-control preview-style" id="classification" readonly="true" /></div>  
						  </div> 
						  
<%-- 						<form:hidden path="visainfo.visa_type" />
 --%>			

						    <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="categry">Category</label>  
						     <div class="col-sm-5 col-xs-10"><form:input type="text" path="" value="${category }" class="form-control preview-style" id="categry" readonly="true"/></div>  
						  </div> 
						  
 
                           <form:hidden path="visainfo.category"/>
						  
						  
						       <fmt:formatDate value="${applicant.arrival_date}" pattern="dd-MMM-yyyy" var="arivaldate" />
						     <fmt:formatDate value="${applicant.departure_date}" pattern="dd-MMM-yyyy" var="departuredate" />


                                    <fmt:formatDate value="${applicant.visainfo.issued_date }" pattern="dd-MMM-yyyy" var="parivaldate" />
						     <fmt:formatDate value="${applicant.visainfo.expiry_date }" pattern="dd-MMM-yyyy" var="pdeparturedate" />
						     

<%--                                <form:hidden path="visainfo.issued_date" value="${pdeparturedate }" /> 
 --%>                               <%--  <form:hidden path="visainfo.expiry_date" value="${pdeparturedate }" /> --%>
                                         

						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="arrival-calnd-date">Arrival</label>  
						 
						    <div class="col-sm-5 col-xs-10"><div class='' id=''>
			                    <form:input type='text' value="${arivaldate}" path=""  class="form-control preview-style" readonly="true"/>
			                   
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
						   <form:input type="text" class="form-control preview-style" id="duratn_one" path="" value="${dur} Month" readonly="true"/>  
						 
							  </div>
							 <!-- <div class="col-sm-5 col-xs-10"><input  type="text" class="form-control preview-style" style="display:none" id="duratn2"/></div> -->
						  </div> 
							
							</c:when>
							
							<c:when test="${dur>12}">
							<c:set value="${dur/12 }" var="year"></c:set>
							
							<c:set value="${fn:substringBefore(year, '.')}" var="final1"></c:set>
							<%-- <c:out value="${final1 }"></c:out> --%>
							
							
							
							 <div class="form-group" id="dur_one">  
						    <label class="col-sm-4 col-xs-12" for="duratn1">Previous Duration</label>  
						   <div class="col-sm-5 col-xs-10">
						   <form:input type="text" class="form-control preview-style " id="duratn_one" path="" value="${final1} Years" readonly="true"/>  
						 
							  </div>
							 <!-- <div class="col-sm-5 col-xs-10"><input  type="text" class="form-control preview-style" style="display:none" id="duratn2"/></div> -->
						  </div> 
							
							
							
							</c:when>
							
							
							
							
							<c:otherwise>
							  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="duratn1">Previous Duration</label>  
						   <div class="col-sm-5 col-xs-10">
						   <form:input type="text" class="form-control preview-style" id="duratn1" path="" value="${dur} Months" readonly="true"/>  
						  
							  </div>
							 <!-- <div class="col-sm-5 col-xs-10"><input  type="text" class="form-control preview-style" style="display:none" id="duratn2"/></div> -->
						  </div> 
							</c:otherwise>
							</c:choose>
							
	                       <!-- previous duration -->
	                       
						  </c:if>

						 <%--  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="Departure-calnd-date">Departure</label>  
						
						    <div class="col-sm-5 col-xs-10"><div class='' id=''>
			                    <form:input type='text' value="${departuredate}" path=""  class="form-control preview-style" readonly="true"/>
			                   
		                    </div></div> 
						  </div>  --%>
						  
						     
						
						  
						  
						  
						  
						  
						<%--  <div class="form-group" id="">  
						   <label class="col-sm-4 col-xs-12" for="Departure-calnd-date">Renewal Visa Expiry Date</label>  
						   <div class="col-sm-5 col-xs-10"><div class='date' id='datetimepicker1'>
			               <form:input type='text' class="form-control preview-style" path="visainfo.new_expiry_date" id="quantity3"  />
			               		                  
		                    </div></div> 
						  </div>   --%>
						   
 
						    
						    
						    
						    
						    
 
 
                           


                           <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="date-visa-issued">Old Visa Issued Date</label>  
						   
						    <div class="col-sm-5 col-xs-10"><div class='date' id='datetimepicker1'><!-- <div class='date' id='datetimepicker1'>  -->
			                    <form:input value="${parivaldate }" path="" type='text' class="form-control preview-style "  readonly="true"/>  <!-- id="date-visa-issued"  -->
			                   <!--  <span class="input-group-addon"><span class="glyphicon glyphicon-calendar"></span>
			                    </span> -->
		                    </div></div>
						  </div> 
                               <%--  <form:hidden path="visainfo.issued_date" value="${parivaldate }" /> 
                                <form:hidden path="visainfo.expiry_date" value="${pdeparturedate }" />
                                          --%>
						   <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="visa-exp-date">Old Visa Expiry Date</label>  
						   
						    <div class="col-sm-5 col-xs-10"><div class='date' id='datetimepicker1'>
			                    <form:input type='text' value="${pdeparturedate}"  path=""  class="form-control  preview-style" readonly="true" /> <!-- id="visa-exp-date" -->
			                   <!--  <span class="input-group-addon"><span class="glyphicon glyphicon-calendar"></span>
			                    </span> -->
		                    </div></div>
						  </div> 
						  
						  
						   <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="visa-rq-received">Visa Renewal Request Date</label>  						
						    <div class="col-sm-5 col-xs-10"><div class='' id=''>
			                    <form:input type='text' path="renewal_requestdate" class="form-control preview-style" readonly="true"/>
			                  
		                    </div></div>
						  </div> 
 					  
 					 
 					  
						   	<c:set value="${renewal.visainfo.duration}" var="dur"></c:set>
								<c:choose>
							<c:when test="${dur == 1}">
							
							
							 <div class="form-group" id="dur_one">  
						    <label class="col-sm-4 col-xs-12" for="duratn1">Renewal Duration</label>  
						   <div class="col-sm-5 col-xs-10">
						   <form:input type="text" class="form-control preview-style" id="" path="" value="${dur} Month" readonly="true"/>  
						 
							  </div>
							 <!-- <div class="col-sm-5 col-xs-10"><input  type="text" class="form-control preview-style" style="display:none" id="duratn2"/></div> -->
						  </div> 
							
							</c:when>
							
							<c:when test="${dur>12 && type==0 }">
							<c:set value="${dur/12 }" var="year"></c:set>
							
							<c:set value="${fn:substringBefore(year, '.')}" var="final1"></c:set>
							<%-- <c:out value="${final1 }"></c:out> --%>
							
							
							
							 <div class="form-group" id="dur_one">  
						    <label class="col-sm-4 col-xs-12" for="duratn1">Renewal Duration</label>  
						   <div class="col-sm-5 col-xs-10">
						   <form:input type="text" class="form-control preview-style" id="" path="" value="${final1} Years" readonly="true"/>  
						 
							  </div>
							 <!-- <div class="col-sm-5 col-xs-10"><input  type="text" class="form-control preview-style" style="display:none" id="duratn2"/></div> -->
						  </div> 
							
							</c:when>
							
							
							
								<c:when test="${dur>12 && type==1}">
							
							 <div class="form-group" id="dur_one">  
						    <label class="col-sm-4 col-xs-12" for="duratn1">Previous Duration</label>  
						   <div class="col-sm-5 col-xs-10">
						   <form:input type="text" class="form-control preview-style " id="duratn_one" path="" value="${dur} Months" readonly="true"/>  
						 
							  </div>
							 <!-- <div class="col-sm-5 col-xs-10"><input  type="text" class="form-control preview-style" style="display:none" id="duratn2"/></div> -->
						  </div> 
							
							
							
							</c:when>
							
							
							
							
							<c:otherwise>
							  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="duratn1">Renewal Duration</label>  
						   <div class="col-sm-5 col-xs-10">
						   <form:input type="text" class="form-control preview-style" id="" path="" value="${dur} Months" readonly="true"/>  
						  
							  </div>
							 <!-- <div class="col-sm-5 col-xs-10"><input  type="text" class="form-control preview-style" style="display:none" id="duratn2"/></div> -->
						  </div> 
							</c:otherwise>
							</c:choose>
							
							 <form:hidden path="status"/>
							 <form:hidden path="visainfo.duration"/>
							 <form:hidden path="visainfo.duration_type"/>
							 <form:hidden path="visainfo.months"/>
							 
						  
						  
						    <div class="form-group" id="">  
						    <label class="col-sm-4 col-xs-12" for="Departure-calnd-date">Renew Visa Expiry Date</label>  
						    <div class="col-sm-5 col-xs-10"><div class='date' id='datetimepicker1'>
			                    <form:input type='text' class="form-control preview-style" path="visainfo.expiry_date" id="quantity3" readonly="true" />
			                  
			                    
		                    </div></div> </div>
						  

						
						  
						  
<%-- 
						      <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="nationality">Client/Dept./Sponsor Name</label>  
						    <div class="col-sm-5 col-xs-10">
						    	<!-- <div class="col-sm-6 col-xs-8 nation_name"> -->
   									 <form:input type="text" class="form-control preview-style" id="client-dept-sponsr" value="${applicant.sponsor_name}" path="" readonly="true" />
                                 <!--  </div> -->
						    </div>   
						   	
						  </div>
						  <c:if test="${applicant.sponsor_name=='Other' }">
						  <div class="form-group " id="" style="" >  
						    <label class="col-sm-4 col-xs-12" for=""></label>  
						    <div class="col-sm-5 col-xs-10"><form:input type="text" class="form-control preview-style" id="sponsor_other" value="${applicant.sponsor_other}" path="" readonly="true"  />
						  </div></div> 
 						</c:if>
						    --%>
							    <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="nationality">Client/Dept./Sponsor Name</label>  
						    <div class="col-sm-5 col-xs-10">
						    	<!-- <div class="col-sm-6 col-xs-8 nation_name"> -->
   									 <form:input type="text" class="form-control preview-style" id="client-dept-sponsr" value="" path="sponsor_name" readonly="true" />
                                 <!--  </div> -->
						    </div>   
						   	
						  </div>
						  <c:if test="${renewal.sponsor_name=='Other' }">
						  <div class="form-group " id="" style="" >  
						    <label class="col-sm-4 col-xs-12" for=""></label>  
						    <div class="col-sm-5 col-xs-10"><form:input type="text" class="form-control preview-style" id="sponsor_other" value="" path="sponsor_other" readonly="true"  />
						  </div></div> 
 						</c:if>
						   
						  

						   
						 <%--    <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="nationality">Client/Dept./Sponsor Name</label>  
						    <div class="col-sm-5 col-xs-10">
						    	<div class="col-sm-6 col-xs-8 nation_name">
   									 <form:input type="text" class="form-control preview-style" id="client-dept-sponsr" value="${applicant.sponsor_name}" path="" readonly="true" />
						    	
                                             
                                  </div>
                                  
                                  <c:if test="${applicant.sponsor_name=='Other' }">
						    	<div class="col-sm-6 col-xs-4" id="spp">
						             <form:input type="text" class="form-control preview-style" id="sponsor_other" value="${applicant.sponsor_other}" path="" readonly="true"  />
						    	</div>
						    	</c:if>
						    </div>    <!-- onblur="this.value=removeSpaces(this.value)" -->
						   	
						  </div> --%>
						   

						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="officer-name">Officer Name</label>  
						   <div class="col-sm-5 col-xs-10"> <form:input type="text" class="form-control preview-style" value="" path="officer_name" readonly="true"  id="officer-name"/>  
						  </div> </div>
						  
						   <c:set value="${renewal.visainfo.fee_waiver}" var="fee"></c:set>
						  <c:if test="${fee == 0}">
						  <c:set value="No" var="y"></c:set>
						  </c:if>
						   <c:if test="${fee == 1}">
						  <c:set value="Yes" var="y"></c:set>
						  </c:if>
						  
						  
						   <c:set var="visafee"><fmt:formatNumber type="number" minFractionDigits="2" maxFractionDigits="2" value="${renewal.paymentinfo.total_amount}" /></c:set>
				           <c:set var="processfee"><fmt:formatNumber type="number" minFractionDigits="2" maxFractionDigits="2" value="${renewal.paymentinfo.processing_fee}" /></c:set>
						   <c:set var="specialfee"><fmt:formatNumber type="number" minFractionDigits="2" maxFractionDigits="2" value="${renewal.paymentinfo.special_fee}" /></c:set>
						  
<%--                        <c:out value="${renewal.paymentinfo.is_special_fee }"></c:out>
 --%>                           
                            <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="processing_fee">Visa Fee</label>   
						    <div class="col-sm-5 col-xs-10"><form:input type="text" class="form-control preview-style" id="visa_fee" value="${visafee}" path="paymentinfo.total_amount" readonly="true"/>  
						  </div></div> 
						  
						   <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="processing_fee">Processing Fee</label>   
						    <div class="col-sm-5 col-xs-10">
						    <form:input type="text" class="form-control preview-style" id="processing_fee" value="${processfee}" path="paymentinfo.processing_fee" readonly="true" /> 
						  </div></div>  
						
				    
						
					        <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="special_fee">Special Fee</label>   
						    <div class="col-sm-5 col-xs-10">
						    <form:input type="text" class="form-control preview-style" id="special_fee" value="${specialfee}"    path="paymentinfo.special_fee" /> 
						  </div>
						  <div class="col-sm-2 col-xs-2">
						  	
<%-- 					       <form:checkbox path="paymentinfo.is_special_fee" id="is_special_fee"/>
 --%>					     
                            <form:hidden path="paymentinfo.is_special_fee" id="is_special_fee_preview"/>
 
 
   </div>
						  
						  </div> 
                           
							  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="">Eligible for Fee Waiver</label>  
						   <div class="col-sm-5 col-xs-10"> <form:input type="text" path="" value="${y}" class="form-control preview-style" readonly="true"  id="fee-waiver1"/>  
						  </div> </div>
						  
						  <form:hidden path="visainfo.fee_waiver"/>

 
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

						
                                    <form:hidden path="visainfo.renewal"/>
                                    
                                  
                                     
                                <c:if test="${renewal.status=='need_dtl_initial'|| renewal.status=='need_dtl_final' }" >

                            <div class="form-group lg-inp" id="reason">  
						    <label class="col-sm-4 col-xs-12" for="resn">Reason</label>  
						    <div class="col-sm-5 col-xs-10"><form:textarea class="form-control preview-style lg-inp" path="visainfo.reason"  id="resn" readonly="true"/>
						  </div></div>

                                           </c:if>


                        <%--    <div class="form-group sel-icon-hide">  
						   <label class="col-sm-4 col-xs-12" for="director_approval">Director Approval</label>  
						   <div class="col-sm-5 col-xs-10"><form:select class="form-control preview-style" path="dir_approval"  id="director_approval">
							    <form:option value="1">Approve</form:option>
							    <form:option value="0">Disapprove</form:option>							  
							 </form:select> </div>
						  </div>  --%>
						  

						   <div class="form-group lg-inp">  
						    <label class="col-sm-4 col-xs-12" for="">Remarks</label>  

						   <div class="col-sm-5 col-xs-10"><form:textarea path="remarks" class="form-control lg-inp preview-style"   id="remarks" readonly="true"></form:textarea>
				  </div></div> 
						  
						  
						  
						    
						  <div class="form-group lg-inp">  
						    <label class="col-sm-4 col-xs-12" for="remarks">Last Updated Details</label>  
						     <div class="col-sm-5 col-xs-10"><form:textarea path="remark_details" class="form-control lg-inp preview-style" id="remarks" readonly="true"></form:textarea> </div> 
						  </div> 
						
						
						  
					 <div class="form-group" align="center" ><label class="form-control preview-style"  style="color: #263c75"    for="">Previous Documents</label> </div>
						    
						    		
						 <!-- PREVIOUS DOCUMENTS VIEW -->
						 
						<%-- 	  <c:if test="${!empty pdocuments }">
						  	<c:forEach items="${pdocuments}" var="document" varStatus="loop">
						  		${document.doc_type }  ${document.file_name } 
						  		
						  		<div class="form-group" >  
						   <label class="col-sm-4 col-xs-12" for="pay-receipt"> ${document.doc_type }</label>  
						    <div class="col-sm-5 col-xs-10"><form:input type="text" path="" value="${ document.file_name}" class="form-control preview-style" id="pay-receipt" readonly="true"/>  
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
						 
						 
						    
						    <!-- RENEWAL DOCUMENTS -->
						    
                              <hr>
						  
					<%-- 	  
						<div class="form-group" align="center" ><label class="form-control preview-style"  style="color: #263c75"    for="visa-no">Renewal Documents</label> </div>
						  
						        
						       <!-- UPLOAD POP UP STARTS-->
                          
                           
                              <c:if test="${!empty documents }">
                              
                             
                              
						  	<c:forEach items="${documents}" var="document" varStatus="loop">
						  		${document.doc_type }  ${document.file_name } 
						  		
						  		<div class="form-group" id="hide_${document.id}">  
						   <label class="col-sm-4 col-xs-12" for="pay-receipt"> ${document.doc_type }</label>  
						    <div class="col-sm-5 col-xs-10"><form:input type="text" path="" value="${ document.file_name}" class="form-control preview-style" id="pay-receipt" readonly="true"/>  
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
						  
						  
						  		 	<c:if test="${!empty pdocuments }">
						  	<c:forEach items="${pdocuments}" var="document" varStatus="loop">
						  		<%-- ${document.doc_type }  ${document.file_name }  --%>
						  		
						  		
						  		<c:set var="name" value="${document.file_name}"></c:set>
						  		<c:set value="${fn:substringAfter(name, '.')}" var="final2"></c:set>
						  		
						  		
							<div class="form-group">  
						   <label class="col-sm-4 col-xs-12" for="pay-receipt"> ${document.doc_type }</label>  
						    <div class="col-sm-5 col-xs-10"><form:input type="text" path="" value="${ document.file_name}" class="form-control preview-style" id="pay-receipt" readonly="true"/>  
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


					 <div class="form-group" align="center" ><label class="form-control preview-style"  style="color: #263c75"    for="">Renewal Documents</label> </div>


                               
						       <!-- UPLOAD POP UP STARTS-->
                          
                           
      
						     
						   <c:if test="${!empty documents }">
						  	<c:forEach items="${documents}" var="document1" varStatus="loop">
						  		<%-- ${document.doc_type }  ${document.file_name }  --%>
						  		
						  		
						  		<c:set var="name" value="${document1.file_name}"></c:set>
						  		<c:set value="${fn:substringAfter(name, '.')}" var="final3"></c:set>
						  		
						  		
							<div class="form-group">  
						   <label class="col-sm-4 col-xs-12" for="pay-receipt"> ${document1.doc_type }</label>  
						    <div class="col-sm-5 col-xs-10"><form:input type="text" path="" value="${ document1.file_name}" class="form-control preview-style" id="pay-receipt" readonly="true"/>  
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
<%-- 					     			 <img src="<c:url value="/resources/images/delete_icon.png" ></c:url>" class="img-thumbnail dialog_delete"  id="${document1.id}"  alt="" width="30" height="30" style="max-width: inherit;">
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
						   
						  
						  
						  
						  
						  
						<!--   UPLOAD POP UP ENDS -->
						  
						  
						  
						  	<br/>

						    <fieldset class="fieldsetstyle field-custom">
								<legend class="lagendstyle leg-custom">Previous History</legend>
			                    
			                    <table class="table table-bordered table-responsive table-condensed" id="renewal_history_preview">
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

							
							<br/>
							
                             <fieldset class="fieldsetstyle field-custom">
								<legend class="lagendstyle leg-custom">Passports</legend>
			                    <table class="table table-bordered table-responsive table-condensed" id="renewal_pass_preview">
								  <thead>
								    <tr>      
								     <th class="c-black">Passport No.</th>
                                      <th class="c-black ndisplay">Nationality</th>
								      <th class="c-black">Sur Name.</th>
								      <th class="c-black">First Name.</th>
								     <!--  <th class="c-black ndisplay">Issuing Country</th>
								      <th class="c-black ndisplay">Place Of Issue</th>
								      <th class="c-black">Issued Date</th>
								      <th class="c-black">Expiration Date</th>
								      <th class="c-black">Passport Type</th> -->		     
								    </tr>
								  </thead>
								
								</table>
                            </fieldset>

                            
                           
						
						    <div class="form-group text-center">
			  				  <button type="submit" class="btn btn-primary rectborder">Submit</button>	<!-- Send for Approval	 -->					
<!-- 						<a href="javascript:history.go(-1)"> -->
							  <button type="button" onclick="window.location.href='/visa/renewal/checkavailability/directorapproval/${id}/${rstatus}/${pid}'" class="btn btn-primary rectborder edit" id="edit">Edit</button>       			    
						<!-- </a> -->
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
