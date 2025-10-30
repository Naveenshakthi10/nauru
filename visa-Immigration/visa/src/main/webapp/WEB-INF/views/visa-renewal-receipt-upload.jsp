<%@ taglib uri="http://www.springframework.org/tags/form" prefix="form" %>
<%@ taglib uri="http://www.springframework.org/tags" prefix="spring" %> 
<%@ taglib uri="http://tiles.apache.org/tags-tiles" prefix="tiles" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8"/> 
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<%@ taglib uri = "http://java.sun.com/jsp/jstl/functions" prefix = "fn" %>

 

<tiles:insertDefinition name="innerTemplate">
<tiles:putAttribute name="body">
 <div class="container">  	
    <div class="maindiv">    
		    <div class="panel panel-default panel-style">  
		      
		      <div class="panel-body">  
		    
			    <div class="tbll">
					<h1>VISA RENEWAL RECEIPT UPLOAD</h1>  
					<br/><br/>
					             <!-- enctype="multipart/form-data" id="fileFormr"  -->
					    <form:form action="${pageContext.request.contextPath}/renewal/checkavailability/directorapproval/${id}/${rstatus}/${pid}/preview/submit"  method="post"  commandName="renewal"   enctype="multipart/form-data">  
					    <div class="form-class-nw" >

					    <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="visa-no">Visa Number</label>  
						    <div class="col-sm-5 col-xs-10"><form:input type="text" class="form-control" value="${applicant.visainfo.visa_number }" path="" readonly="true" id="visa-no"/>  
						  </div> </div>


						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="passportno">Passport Number</label>  
						    <div class="col-sm-5 col-xs-10"><form:input type="text" class="form-control" value="${applicant.passport_info.passport_num}" path="" readonly="true"  id="passportno"/>  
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
						    <div class="col-sm-5 col-xs-10"><form:input type="text" value="${applicant.passport_info.sur_name}" path="" class="form-control" id="sname" readonly="true"/>  
						  </div></div> 
						  
                          
						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="fname">First Name</label>  
						    <div class="col-sm-5 col-xs-10"><form:input type="text" value="${applicant.passport_info.first_name}" path=""  class="form-control" id="fname" readonly="true"/></div></div>  
						    

						    <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="mname">Middle Name</label>  
						    <div class="col-sm-5 col-xs-10"><form:input type="text" value="${applicant.passport_info.middle_name}" path="" class="form-control" id="mname" readonly="true"/>  
						  </div> </div>
						  

						  <div class="form-group lg-inp">  
						    <label class="col-sm-4 col-xs-12" for="addr">Address</label>  
						   <div class="col-sm-5 col-xs-10"> <textarea class="form-control lg-inp" id="addr" readonly="true">${applicant.passport_info.address}</textarea>
						  </div></div> 
						  <br/>

						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="phno">Phone Number</label>  
						    <div class="col-sm-5 col-xs-10"><form:input type="text" class="form-control" value="${applicant.phone}" path="" id="phno" readonly="true"/>  
						  </div></div> 
						  

						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="emailid">Email ID</label>   
						    <div class="col-sm-5 col-xs-10"><form:input type="email" class="form-control" value="${applicant.email}" path="" id="emailid" readonly="true"/>  
						  </div></div> 
						  

						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="gendr">Gender</label>  
						    <div class="col-sm-5 col-xs-10"> <form:input class="form-control" value="${applicant.passport_info.gender}" path=""  id="gendr" readonly="true"/>
							   
	 						   <form:hidden path="applicant_id"/>
	 						   <form:hidden path="passport_id"/>
	 						   <form:hidden path="visainfo.id"/>
	 						   <form:hidden path="paymentinfo.id"/>
	 						   <form:hidden path="paymentinfo.is_invoiced"/>
	 						   <form:hidden path="paymentinfo.invoice_no"/>
	 						   	 <form:hidden path="visainfo.director_id"/>
	 
							    							  
							
						  </div> </div>
						  
						  <fmt:formatDate value="${applicant.passport_info.dob}" pattern="dd-MMM-yyyy" var="dob" />
										 
						<div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="dob">Date of Birth</label>  
						 	    <div class="col-sm-5 col-xs-10"><div class='date' id='datetimepicker1'>
			                    <form:input value="${dob}" path=""  type="text"  class="form-control" id="" readonly="true" />
			                 
		                    </div></div>
						  </div>  
						  

						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="nationality">Nationality</label>  
						    <div class="col-sm-5 col-xs-10"><form:input type="text" class="form-control" value="${applicant.passport_info.nationality}" path="" id="nationality" readonly="true"/>  
						  </div> </div>
						
						  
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

									 <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="visa-type">Visa Type</label>  
						    <div class="col-sm-5 col-xs-10"><form:input type="text" class="form-control" id="visa-type" path="visainfo.visa_type" readonly="true"/>  
						  </div> </div>
							
<%-- 							<form:hidden path="visainfo.visa_type"/>
 --%>						  
					<div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="visa-type">Classification</label>   
						     <div class="col-sm-5 col-xs-10"><form:input type="text"   path="visainfo.classification" class="form-control" id="visa-type" readonly="true" /></div>  
						  </div> 
						  
<%-- 						<form:hidden path="visainfo.classification" />
 --%>			
 
						<div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="visa-type">Category</label>  
						    <div class="col-sm-5 col-xs-10"><form:input type="text" class="form-control" id="categry" value="${category}" path="" readonly="true"/>  
						  </div> </div>
							<form:hidden path="visainfo.category"/>
	  


                             <fmt:formatDate value="${applicant.arrival_date}" pattern="dd-MMM-yyyy" var="arivaldate" />
						     <fmt:formatDate value="${applicant.arrival_date}" pattern="dd-MMM-yyyy" var="departuredate" />
						     
						  <%--    <fmt:formatDate value="${applicant.visainfo.issued_date }" pattern="dd-MMM-yyyy" var="parivaldate" />
						     <fmt:formatDate value="${applicant.visainfo.expiry_date }" pattern="dd-MMM-yyyy" var="pdeparturedate" /> 

 --%>
                             <fmt:formatDate value="${applicant.visainfo.issued_date }" pattern="dd-MMM-yyyy" var="parivaldate" />
						     <fmt:formatDate value="${applicant.visainfo.expiry_date }" pattern="dd-MMM-yyyy" var="pdeparturedate" />
						     

<%--                                 <form:hidden path="visainfo.issued_date" value="${pdeparturedate }" /> 
 --%>                            <%--     <form:hidden path="visainfo.expiry_date" value="${pdeparturedate }" /> --%>
                                         



						  <div class="form-group"> 
						   
						    <label class="col-sm-4 col-xs-12" for="arrival-calnd-date">Arrival</label>  
						 
						    <div class="col-sm-5 col-xs-10"><div class='' id=''>
			                    <form:input type='text'  value="${arivaldate}" path=""  class="form-control" readonly="true"/>
			                    <!-- <span class="input-group-addon"><span class="glyphicon glyphicon-calendar"></span> 
			                    </span>-->
		                    </div></div>
						  </div> 
						  

   
						   <!-- previous duration -->
						<c:if test="${! empty applicant.visainfo.duration}">   
						   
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
							</c:if>
	                       <!-- previous duration -->


						  <%-- <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="Departure-calnd-date">Departure</label>  
						
						    <div class="col-sm-5 col-xs-10"><div class='' id=''>
			                    <form:input type='text' value="${departuredate}" path="" class="form-control" readonly="true" />
			                  <!--   <span class="input-group-addon"><span class="glyphicon glyphicon-calendar"></span>
			                    </span> -->
		                    </div></div> 
						  </div>  --%>
						  
						     <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="date-visa-issued">Old Visa Issued Date</label>
						    <div class="col-sm-5 col-xs-10"><div class='' id=''>
			                    <form:input type='text' class="form-control" value="${parivaldate}" path="" id="date-visa-issued" readonly="true"  />
		                    </div> </div>
						  </div> 
						  


						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="visa-exp-date">Old Visa Expiry Date</label>  					
						    <div class="col-sm-5 col-xs-10"><div class='' id=''>
			                    <form:input type='text' class="form-control" value="${pdeparturedate}" path="" id="visa-exp-date"  readonly="true"/>
		                    </div> </div>
						  </div> 
						  
						  
						  
						  
						  
						    <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="visa-rq-received">Visa Renewal Request Date</label>  
						   
						    <div class="col-sm-5 col-xs-10"><div class='' id=''>
			                    <form:input type='text'  path="renewal_requestdate" class="form-control" readonly="true" />
			                   <!--  <span class="input-group-addon"><span class="glyphicon glyphicon-calendar"></span>
			                    </span> -->
		                    </div></div>
						  </div> 
						  
						  <c:set value="${renewal.visainfo.duration}" var="dur"></c:set>
								<c:choose>
							<c:when test="${dur == 1}">
							
							
							 <div class="form-group" id="dur_one">  
						    <label class="col-sm-4 col-xs-12" for="duratn1">Visa Renewal Duration</label>  
						   <div class="col-sm-5 col-xs-10">
						   <form:input type="text" class="form-control" id="" path="" value="${dur} Month" readonly="true"/>  
						 
							  </div>
						  </div> 
							
							</c:when>
							
							<c:when test="${dur>12 && type==0 }">
							<c:set value="${dur/12 }" var="year"></c:set>
							
							<c:set value="${fn:substringBefore(year, '.')}" var="final1"></c:set>
							
							
							
							 <div class="form-group" id="dur_one">  
						    <label class="col-sm-4 col-xs-12" for="duratn1">Visa Renewal Duration</label>  
						   <div class="col-sm-5 col-xs-10">
						   <form:input type="text" class="form-control " id="" path="" value="${final1} Years" readonly="true"/>  
						 
							  </div>
						  </div> 
							
							</c:when>
							
							
									<c:when test="${dur>12 && type==1 }">
												
							 <div class="form-group" id="dur_one">  
						    <label class="col-sm-4 col-xs-12" for="duratn1">Visa Renewal Duration</label>  
						   <div class="col-sm-5 col-xs-10">
						   <form:input type="text" class="form-control " id="" path="" value="${dur} Months" readonly="true"/>  
						 
							  </div>
						  </div> 
							
							</c:when>
							
							
							<c:otherwise>
							  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="duratn1">Visa Renewal Duration</label>  
						   <div class="col-sm-5 col-xs-10">
						   <form:input type="text" class="form-control" id="" path="" value="${dur} Months" readonly="true" />  
						  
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
			                    <form:input type='text' class="form-control" path="visainfo.expiry_date" id="quantity3" readonly="true" />
			                  
			                    
		                    </div></div> 
						  </div>
						  
						  
						  
						  
						  
						  
						   <form:input type="hidden"  path="applicant_id" class="form-control" id="applicant_id"/> 
						  
						  
						  <%-- 
						      <div class="form-group">  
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
 						</c:if>
						    --%>
						    
						     <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="nationality">Client/Dept./Sponsor Name</label>  
						    <div class="col-sm-5 col-xs-10">
						    	<!-- <div class="col-sm-6 col-xs-8 nation_name"> -->
   									 <form:input type="text" class="form-control" id="client-dept-sponsr" value="" path="sponsor_name" readonly="true" />
                                 <!--  </div> -->
						    </div>   
						   	
						  </div>
						  <c:if test="${renewal.sponsor_name=='Other' }">
						  <div class="form-group " id="" style="" >  
						    <label class="col-sm-4 col-xs-12" for=""></label>  
						    <div class="col-sm-5 col-xs-10"><form:input type="text" class="form-control" id="sponsor_other" value="" path="sponsor_other" readonly="true"  />
						  </div></div> 
 						</c:if>
						   
						   
						   
						  
						  
						  
						   <%-- <div class="form-group">  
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
						    <label class="col-sm-4 col-xs-12" for="officer-name">Officer Name</label>  
						   <div class="col-sm-5 col-xs-10"><form:input type="text" value="${username1}" path="officer_name" class="form-control " readonly="true"  id="officer-name" /> <%-- <form:input type="text" value="${username}" path="officer_name" class="form-control " readonly="true"  id="officer-name" />   --%>
						  </div> </div>
						  
						  
						  </c:if>
						  
						  
						  

						   <c:set value="${renewal.visainfo.fee_waiver}" var="fee"></c:set>
						  <c:if test="${fee == 0}">
						  <c:set value="No" var="y"></c:set>
						  </c:if>
						   <c:if test="${fee == 1}">
						  <c:set value="Yes" var="y"></c:set>
						  </c:if>

							  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="">Fee Waiver</label>  
						   <div class="col-sm-5 col-xs-10"> <form:input type="text" path="" value="${y}" class="form-control " readonly="true"  id="eligible-visa"/>  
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
						   <div class="col-sm-5 col-xs-10"> <form:input type="text" path="" value="${y}" class="form-control " readonly="true"  id="eligible-visa"/>  
						  </div> </div>
						
						
						 <form:hidden path="visainfo.renewal"/>
						  
						  
						     <c:if test="${renewal.dir_approval == 0}" >
						  <c:set value="Approve" var="approve"></c:set>
						  </c:if>
						  <c:if test="${renewal.dir_approval == 1}" >
						  <c:set value="Reject" var="approve"></c:set>
						  </c:if>
						
							
							 <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="dir_approval">Director Approval</label>  
						   <div class="col-sm-5 col-xs-10"> <form:input type="text" path="" value="${approve}" class="form-control" id="director_approval" readonly="true"/>  
						  </div> </div>
						  
					<c:if test="${renewal.status =='re_invoiced'}">
					<c:if test="${!empty renewal.visainfo.reason}">
                      <div class="form-group lg-inp">  
						    <label class="col-sm-4 col-xs-12" for="resn">Reason From Director</label>  
						    <div class="col-sm-5 col-xs-10"><textarea class="form-control lg-inp" id="resn" readonly="true">${renewal.visainfo.reason}</textarea>  
						  </div></div> 
						  <br/>
						<form:hidden path="visainfo.reason" value="${renewal.visainfo.reason }"/>
				</c:if>	</c:if>
						  
						  <form:hidden path="dir_approval"/>
						   
						  <form:hidden path="paymentinfo.is_special_fee"/>
						  <form:hidden path="paymentinfo.special_fee"/>
						  
						 <%--  <c:out value="${renewal.visainfo.fee_waiver}"></c:out> --%>
						    <c:if test="${renewal.visainfo.fee_waiver==0 }">
						
							<c:choose>
								<c:when test="${renewal.paymentinfo.is_special_fee == true }">
								<c:set var="billableTime"><fmt:formatNumber type="number" minFractionDigits="2" maxFractionDigits="2" value="${renewal.paymentinfo.special_fee}" /></c:set>
								</c:when>
								<c:otherwise>
								<c:set var="billableTime"><fmt:formatNumber type="number" minFractionDigits="2" maxFractionDigits="2" value="${renewal.paymentinfo.total_amount + renewal.paymentinfo.processing_fee}" /></c:set>
								</c:otherwise>
							</c:choose>
		      	  
						
						
						  
						  <div class="form-group">  
						   <label class="col-sm-4 col-xs-12" for="invoice">Total Amount</label>  
						    <div class="col-sm-5 col-xs-10"><form:input type="text" class="form-control" path="" value="${ billableTime}"  id="invoice" readonly="true"/>  
						  </div>
						  
						  <c:if test="${renewal.paymentinfo.total_amount != 0 }">
						  
						  <!--  </div> -->
						  
						  	<!--  Icon -->
						    <div class="col-sm-2 col-xs-2">
					               <a href="#" class="show_invoice_template_renewal" id="popmodal_${id }" data-toggle="modal" data-target="#myModal123"> 
					          			 <img src="<c:url value="/resources/images/view.png"></c:url>" class="img-thumbnail"  alt="" width="30" height="30" style="max-width: inherit;" >
					       		   </a>
					       </div>
						  </c:if>
											   <!-- Invioce popup -->
						 
	<div id="myModal123" class="modal fade">
    <div class="modal-dialog" style="width:1000px;">
    
      <!-- Modal content-->
      <div class="modal-content" id="div2">
        <div class="modal-header">
          <button type="button" class="close" data-dismiss="modal">&times;</button>
          <h4 class="modal-title"> </h4>
        </div>
        <div class="modal-body">


	    <div class="maindiv-preview" style="width:900px;">
	    
	    <div class="invoice_template_append"></div>
	    <div class="form-group text-center">
						        <button type="button" class="btn btn-primary rectborder" id="inv_print"> Print </button>
						    	<button type="button" class="btn btn-primary rectborder " id="inv_rev_email" data-id="new1_${id}" > Send Email</button>
	     </div>
	 </div>
            </div>
        </div>
        </div>
        </div>
       
   
						
						   </div>
						  
						  
						   <form:hidden path="paymentinfo.total_amount"/>
						  <form:hidden path="paymentinfo.processing_fee"/>
						  
                      <!--      <div id="paymnt" style="color: red;" align="center"></div> -->
                                <div class="form-group bg-backgrnd">  
						   <label class="col-sm-4 col-xs-12" for="payment-receiptno">Payment Receipt Number</label>  
						    <div class="col-sm-5 col-xs-10"><form:input type="text" path="paymentinfo.receipt_no" class="form-control" id="receiptno"/>  
						  </div> </div>

                           <c:choose>
						  
						
						  <c:when test="${! empty renewal.paymentinfo.receipt}">
						  
						  <c:set var="name" value="${renewal.paymentinfo.receipt}"></c:set>
						  		<c:set value="${fn:substringAfter(name, '.')}" var="final5"></c:set>
						  		
						  
						    <div class="form-group ">  
						  		 <label class="col-sm-4 col-xs-12" for="payment-receiptno">Payment Receipt</label>  
						    	<div class="col-sm-5 col-xs-10"><form:input type="text" path="" value="${renewal.paymentinfo.receipt}" class="form-control" id="receiptno"/>  
						  </div> 
						  
						  <div class="col-sm-2 col-xs-2">
						  
						   <c:choose>
					            
					                  <c:when test="${final5 == 'doc' || final5 == 'docx'}">
					                     <a href="#" id="pop_docur"> 
					                   
					          	   <img src="<c:url value="/resources/images/download.png"></c:url>" class="img-thumbnail" alt="" width="30" height="30" style="max-width: inherit;">
					                    </a>
					                    </c:when>
					              
					              <c:otherwise>
					               <a href="#" id="pop_vr"> 
					              
					          			 <img src="<c:url value="/resources/images/view.png"></c:url>" class="img-thumbnail" alt="" width="30" height="30" style="max-width: inherit;">
					          	  </a>
					       		 <img src="<c:url value="/resources/images/delete_icon.png" ></c:url>" class="img-thumbnail dialog_delete_receipt"  id="${id}"  alt="" width="30" height="30" style="max-width: inherit;">
					          	  
					          	  </c:otherwise>
					          			  
					          	  </c:choose>
						  
						<%--   <div id="other">
					              <a href="#" id="pop_v"> 
					          			 <img src="<c:url value="/resources/images/view.png"></c:url>" class="img-thumbnail" alt="" width="30" height="30" style="max-width: inherit;">
					       		   </a>
					       		  </div>
					       		   <div id="doc">
					              <a href="#" id="pop_docu"> 
					          			 <img src="<c:url value="/resources/images/download.png"></c:url>" class="img-thumbnail" alt="" width="30" height="30" style="max-width: inherit;">
					       		   </a>
					       		  </div>
					       
						   --%>
						  
						  </div>
						  </div>
						  
						   <!-- NOW -->
						  
						  				  <div class="modal fade" id="imagemodal_vr" tabindex="-1" role="dialog" aria-labelledby="myModalLabel" aria-hidden="true">
						         <div class="modal-dialog" style="width:75%;height:90%">
						           <div class="modal-content" style="width:100%;height:100%">
						             <div class="modal-header">
						               <button type="button" class="close" data-dismiss="modal"><span aria-hidden="true">&times;</span><span class="sr-only">Close</span></button>              
						             </div>
						             <div class="modal-body">
						             
						            
<%-- 						             	<object style="width:100%;height:300px;"  id="imagepreview" data="${pageContext.request.contextPath}/resources/images/${uploadReceipts}" >
 --%>										 <a href="" id="" target="_blank">
                                      
                                          <object style="width:100%;height:75%;"  id="imagepreview1" data="">                                         </object> 
                                             </a>
                                        <%--  
 						            	  <c:set var="name" value="${applicantinfo.paymentinfo.receipt}"></c:set>
						  		<c:set value="${fn:substringAfter(name, '.')}" var="final5"></c:set>
						  		
						  		 --%>
                                   
                                   <c:if test="${! empty renewal.paymentinfo.receipt }">
<%--                                    <c:out value="inside not empty"></c:out>
 --%>                                    <c:choose>
					            
					                  <c:when test="${final5 == 'doc' || final5 == 'docx'}">
					                     <a href="${pageContext.request.contextPath}/resources/images/${renewal.paymentinfo.receipt}" id=""> 
					                   
					                    <object style="width:100%;height:75%;"  id="imagepreview" data="${pageContext.request.contextPath}/resources/images/download3.png" >
										</object>
					                    </a>
					                  </c:when>
					              
					              <c:otherwise>
					              
					               <a href="${pageContext.request.contextPath}/resources/images/${renewal.paymentinfo.receipt}" id=""> 
					                   
					                    <object style="width:100%;height:75%;"  id="imagepreview" data="${pageContext.request.contextPath}/resources/images/${renewal.paymentinfo.receipt}" >
										</object>
					                    </a>
					          	  </c:otherwise>
					          			  
					          	  </c:choose>
                                   
                                    
                                   
                                  <%--  
                                   <a href="" id="" target="_blank">
                                   <object style="width:100%;height:300px;"  id="imagepreview11" data="/visa/resources/images/${renewal.paymentinfo.receipt}">
 
 
                                         </object> 
                                   </a> --%>
                                   </c:if>
                                         
										<a href="/visa/resources/images/${renewal.paymentinfo.receipt}"  id="hh" target="_blank">Download</a>
						             
						             
						             
<!-- 						               <img src="" id="imagepreview1" style="width:100%;height:300px;  ">
 -->						             </div>
 
                                          
						           
						           </div>
						         </div>
                             </div>
						  


						  <div class="modal fade" id="imagemodal_docur" tabindex="-1" role="dialog" aria-labelledby="myModalLabel" aria-hidden="true">
						        <div class="modal-dialog" style="width:75%;height:90%">
						           <div class="modal-content" style="width:100%;height:100%">
						             <div class="modal-header">
						               <button type="button" class="close" data-dismiss="modal"><span aria-hidden="true">&times;</span><span class="sr-only">Close</span></button>              
						             </div>
						          <div class="modal-body_doc">
                                         
                                           <c:if test="${empty renewal.paymentinfo.receipt}">
                                           <a href="" id="hhh" target="_blank">
					                    
                                            <object style="width:100%;height:75%;"  id="imagepreview" data="${pageContext.request.contextPath}/resources/images/download3.png" >
										</object>
                                            </a>
                                            
                                            </c:if>
                                            
                                            
                                      <c:if test="${! empty renewal.paymentinfo.receipt }"> 
                                  
					           
					              <%--  <a href="${pageContext.request.contextPath}/resources/images/${applicantinfo.paymentinfo.receipt}" id=""> 
					                   
					                    <object style="width:100%;height:300px;"  id="imagepreview" data="${pageContext.request.contextPath}/resources/images/download3.png" >
										</object>
					                    </a> --%>
                                   
                                   <a href="${pageContext.request.contextPath}/resources/images/${renewal.paymentinfo.receipt}" id="" target="_blank">
                                   <object style="width:100%;height:75%;"  id="imagepreview1" data="/visa/resources/images/download3.png">
 
 
                                         </object> 
                                   </a>
                                   </c:if>
                                            
                                            
                                            
                                            <a href=""  id="hhhh" target="_blank">Download</a>
                                            </div>
 
						           
						           </div>
						         </div>
                             </div>
                             
						  
						  
						  <!-- NOW  -->
						  
						  
						  </c:when>
						<c:otherwise>

						 <!-- <div id="paymnt1" style="color: red;" align="center"></div> -->
						  <div class="form-group bg-backgrnd" id="choose-file-input">  
						    <label class="col-sm-4 col-xs-12" for="upload-pay-receipt">Upload Payment Receipt</label>  
						    <div class="col-sm-5 col-xs-10"><form:input type="file" path="" name="file" id="upload-pay-receiptr"/>  
						  </div>  
						  
						 <!--  Icon -->
						    <div class="col-sm-2 col-xs-2">
					              <%-- <a href="#" id="pop"> 
					          			 <img src="<c:url value="/resources/images/view.png"></c:url>" class="img-thumbnail" alt="" width="30" height="30" style="max-width: inherit;">
					       		   </a> --%>
					       		   
					       		   <div id="otherr">
					              <a href="#" id="pop_vr"> 
					          			 <img src="<c:url value="/resources/images/view.png"></c:url>" class="img-thumbnail" alt="" width="30" height="30" style="max-width: inherit;">
					       		   </a>
					       		  </div>
					       		   <div id="docr">
					              <a href="#" id="pop_docur1" > 
					          			 <img src="<c:url value="/resources/images/download.png"></c:url>" class="img-thumbnail" alt="" width="30" height="30" style="max-width: inherit;">
					       		   </a>
					       		  </div>
					       		   
					       		   
					       </div>
						  
						  
						  </div>
						  
						  <div class="form-group text-center">
							  <button type="button"  id="btnUploadr" class="btn btn-primary rectborder">Upload</button>
							  <button type="button" id="btnClearr" class="btn btn-primary rectborder">Cancel</button>       			    
						    </div>
						  
						  <!-- NOW -->
						  
						  				  <div class="modal fade" id="imagemodal_vr" tabindex="-1" role="dialog" aria-labelledby="myModalLabel" aria-hidden="true">
						        <div class="modal-dialog" style="width:75%;height:90%">
						           <div class="modal-content" style="width:100%;height:100%">
						             <div class="modal-header">
						               <button type="button" class="close" data-dismiss="modal"><span aria-hidden="true">&times;</span><span class="sr-only">Close</span></button>              
						             </div>
						             <div class="modal-body">
						             
						            
<%-- 						             	<object style="width:100%;height:300px;"  id="imagepreview" data="${pageContext.request.contextPath}/resources/images/${uploadReceipts}" >
 --%>										 <a href="" id="" target="_blank">
                                      
                                          <object style="width:100%;height:75%;"  id="imagepreview1" data="">                                         </object> 
                                             </a>
                                        <%--  
 						            	  <c:set var="name" value="${applicantinfo.paymentinfo.receipt}"></c:set>
						  		<c:set value="${fn:substringAfter(name, '.')}" var="final5"></c:set>
						  		
						  		 --%>
                                   
                                   <c:if test="${! empty renewal.paymentinfo.receipt }">
                                   <c:out value="inside not empty"></c:out>
                                    <c:choose>
					            
					                  <c:when test="${final5 == 'doc' || final5 == 'docx'}">
					                     <a href="${pageContext.request.contextPath}/resources/images/${renewal.paymentinfo.receipt}" id=""> 
					                   
					                    <object style="width:100%;height:300px;"  id="imagepreview" data="${pageContext.request.contextPath}/resources/images/download3.png" >
										</object>
					                    </a>
					                  </c:when>
					              
					              <c:otherwise>
					              
					               <a href="${pageContext.request.contextPath}/resources/images/${renewal.paymentinfo.receipt}" id=""> 
					                   
					                    <object style="width:100%;height:300px;"  id="imagepreview" data="${pageContext.request.contextPath}/resources/images/${renewal.paymentinfo.receipt}" >
										</object>
					                    </a>
					          	  </c:otherwise>
					          			  
					          	  </c:choose>
                                   
                                    
                                   
                                   
                                   <a href="" id="" target="_blank">
                                   <object style="width:100%;height:300px;"  id="imagepreview11" data="/visa/resources/images/${renewal.paymentinfo.receipt}">
 
 
                                         </object> 
                                   </a>
                                   </c:if>
                                         
										<a href=""  id="hh" target="_blank">Download</a>
						             
						             
						             
<!-- 						               <img src="" id="imagepreview1" style="width:100%;height:300px;  ">
 -->						             </div>
 
                                          
						           
						           </div>
						         </div>
                             </div>
						  


						  <div class="modal fade" id="imagemodal_docur1" tabindex="-1" role="dialog" aria-labelledby="myModalLabel" aria-hidden="true">
						        <div class="modal-dialog" style="width:75%;height:90%">
						           <div class="modal-content" style="width:100%;height:100%">
						             <div class="modal-header">
						               <button type="button" class="close" data-dismiss="modal"><span aria-hidden="true">&times;</span><span class="sr-only">Close</span></button>              
						             </div>
						          <div class="modal-body_doc">
                                         
                                           <c:if test="${empty renewal.paymentinfo.receipt}">
                                           <a href="" id="hhh" target="_blank">
					                    
                                            <object style="width:100%;height:75%;"  id="imagepreview" data="${pageContext.request.contextPath}/resources/images/download3.png" >
										</object>
                                            </a>
                                            
                                            </c:if>
                                            
                                            
                                      <c:if test="${! empty renewal.paymentinfo.receipt }"> 
                                  
					           
					              <%--  <a href="${pageContext.request.contextPath}/resources/images/${applicantinfo.paymentinfo.receipt}" id=""> 
					                   
					                    <object style="width:100%;height:300px;"  id="imagepreview" data="${pageContext.request.contextPath}/resources/images/download3.png" >
										</object>
					                    </a> --%>
                                   
                                   <a href="${pageContext.request.contextPath}/resources/images/${renewal.paymentinfo.receipt}" id="" target="_blank">
                                   <object style="width:100%;height:75%;"  id="imagepreview1" data="/visa/resources/images/download3.png">
 
 
                                         </object> 
                                   </a>
                                   </c:if>
                                            
                                            
                                            
                                            <a href=""  id="hhhh" target="_blank">Download</a>
                                            </div>
 
						           
						           </div>
						         </div>
                             </div>
                             
						  
						  
						  <!-- NOW  -->
						<!--   <div class="modal fade" id="imagemodal_vr" tabindex="-1" role="dialog" aria-labelledby="myModalLabel" aria-hidden="true">
						         <div class="modal-dialog">
						           <div class="modal-content">
						             <div class="modal-header">
						               <button type="button" class="close" data-dismiss="modal"><span aria-hidden="true">&times;</span><span class="sr-only">Close</span></button>              
						             </div>
						             <div class="modal-body">
						               <img src="" id="imagepreviewr" style="width:100%;height:300px;">
						               
						               <a href=""  id="hh" target="_blank">Download</a>
						             </div>
						           
						           </div>
						         </div>
                             </div> -->
						  
</c:otherwise>
</c:choose>

						<!--    <div class="form-group text-center">
							  <button type="button"  id="btnUploadr" class="btn btn-primary rectborder">Upload</button>
							  <button type="button" id="btnClearr" class="btn btn-primary rectborder">Cancel</button>       			    
						    </div> -->
						    
						    
						    </c:if>
						     <c:if test="${renewal.status == 'need_dtl_final' }">
				         
 
						  <div class="form-group lg-inp" id="reason">  
						    <label class="col-sm-4 col-xs-12" for="resn">Reason from Director</label>  
						    <div class="col-sm-5 col-xs-10"><form:textarea class="form-control lg-inp" id="resn" path="visainfo.reason"></form:textarea>  
						  </div></div> 
						  <br/>
						  
						  </c:if>
						    
						  
						  
						  		   <form:hidden path="Id"/>
						  		   
						  		   
						  		   <br>
						  		   	 <div class="form-group" align="center" ><label class="form-control preview-style"  style="color: #263c75"  >Previous Documents</label> </div>
						    
						    		
						 <!-- PREVIOUS DOCUMENTS VIEW -->
						<%--  
							  <c:if test="${!empty pdocuments }">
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
						 
						 
						    
						    <hr>
                               
                <%--       <div class="form-group" align="center" ><label class="form-control preview-style"  style="color: #263c75"    for="visa-no">Renewal Documents</label> </div>
                               
						  		   
						  
						      <!-- UPLOAD POP UP STARTS -->
                           
                              <c:if test="${!empty documents }">
						  	<c:forEach items="${documents}" var="document" varStatus="loop">
						  		${document.doc_type }  ${document.file_name } 
						  		
						  		<c:set value="${loop.index }" var="index"></c:set>
						  		<c:out value="${index}"></c:out>
						  		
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
						             <div class="modal-body">
						            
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
						         <<div class="modal-dialog" style="width:75%;height:90%">
						           <div class="modal-content" style="width:100%;height:100%">
						             <div class="modal-header">
						               <button type="button" class="close" data-dismiss="modal"><span aria-hidden="true">&times;</span><span class="sr-only">Close</span></button>              
						             </div>
						             <div class="modal-body">
						            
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
						  
						  
						  
						  
						  		  
						 	   <!-- ADD-MORE POP-UP LINK STARTS -->
						 
						  <div class="form-group text-center"> 
					
				 	
						   
					              <a href="#" id="pop_doc"  > 
					                       
					                    
					                     <!-- <button id="addmore" type="button">ADD MORE</button>  -->
					                 						    Add More Documents
					                  
 				       		   </a>
					  						  
						  </div>
					
					     <!--  ADD-MORE POP-UP LINK ENDS -->
						
							 
						  
						  
						  
						   <div class="form-group lg-inp">  
						    <label class="col-sm-4 col-xs-12" for="">Remarks</label>  
						    <div class="col-sm-5 col-xs-10"><form:textarea class="form-control lg-inp" path="remarks"   id="remarks"/>
						  </div></div> 
						  
						  
						  
						   	  
						   <div class="form-group lg-inp">  
						<label class="col-sm-4 col-xs-12" for="">Last Updated Details</label> 
						    <div class="col-sm-5 col-xs-10"><form:textarea class="form-control lg-inp" id="remarks" path="remark_details" readonly="true"></form:textarea>  
						  </div></div> 
						  
						  
						   	 <form:input type="hidden" value="" path="paymentinfo.receipt" id="uploadReceiptr"/>  
						    <!--   <div id="imgContainer" >			 
						     </div>  -->
						
						<%-- <c:out value="${renewal.dir_approval }"></c:out>
						<c:out value="${renewal.visainfo.renewal }"></c:out> --%>
						<form:hidden path="dir_approval"/>
						<form:hidden path="visainfo.renewal"/>
						
						    <div class="form-group text-center">
							  <button type="submit" class="btn btn-primary rectborder" id="pay">Submit</button><!-- Preview -->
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
    						  
						  <div class="modal fade" id="imagemodal_doc" tabindex="-1" role="dialog" aria-labelledby="myModalLabel" aria-hidden="true">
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
						            
						            
						           
						            
						            
						            
						             </div>
						           
						           </div>
						         </div>
                             </div>
    
     <!-- ADD MORE POP-UP PAGE ENDS--> 
    
    </tiles:putAttribute>
    </tiles:insertDefinition>
    <!--main body part**ends-->
