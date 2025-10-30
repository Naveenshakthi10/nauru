<%@ taglib uri="http://www.springframework.org/tags/form" prefix="form" %>
<%@ taglib uri="http://www.springframework.org/tags" prefix="spring" %> 
<%@ taglib uri="http://tiles.apache.org/tags-tiles" prefix="tiles" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<%@ taglib uri = "http://java.sun.com/jsp/jstl/functions" prefix = "fn" %>
 

<tiles:insertDefinition name="innerTemplate">
    <tiles:putAttribute name="body">
    
    
    								<jsp:useBean id="yourNewMap" class="java.util.HashMap" scope="request"/>
									<c:set target="${yourNewMap}" property="check_eligibility" value="Check Eligibility"/>
									<c:set target="${yourNewMap}" property="re_dirapproval1" value="Pending Initial Approval"/>
									<c:set target="${yourNewMap}" property="re_geninvoice" value="Generate Invoice"/>
									<c:set target="${yourNewMap}" property="re_dirapproval2" value="Pending Final Approval"/>
									<c:set target="${yourNewMap}" property="re_invoiced" value="Invoiced"/>
									<c:set target="${yourNewMap}" property="cancelled" value="Cancelled"/>
									<c:set target="${yourNewMap}" property="blacklisted" value="Blacklisted"/>
									<c:set target="${yourNewMap}" property="not_eligible" value="Not Eligible"/>
									<c:set target="${yourNewMap}" property="re_renew_visa" value="Renew Visa"/>
									<c:set target="${yourNewMap}" property="Rejected" value="Rejected"/>
									<c:set target="${yourNewMap}" property="Reject" value="Rejected"/>
									<c:set target="${yourNewMap}" property="renewed" value="Renewed"/>
									<c:set target="${yourNewMap}" property="need_dtl_initial" value="Need Further Details"/>
								    <c:set target="${yourNewMap}" property="need_dtl_final" value="Need Further Details"/>
				         	    	
    
    
 <!--main body part starts-->
      <div class="container">  	
        <div class="maindiv">    
		    <div class="panel panel-default panel-style">  
		      
		      <div class="panel-body">
		    
			    <div class="tbll preview_disable">
					<h1>VISA - VISA RENEWAL</h1>  
					<br/><br/>
				<%-- 	<c:out value="${passport_info.passport_num }"></c:out> --%>
					    <form:form action=" " commandName="renewal">  
					    <div class="form-class-nw" >
						  
						
						  
						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="passportno">Passport Number</label> 
						   
						    <div class="col-sm-5 col-xs-10"><form:input type="text" class="form-control" value="${passport_info.passport_num }" path="" id="passportno"/>  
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
                                      <th class="c-black">Nationality</th>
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
						    <div class="col-sm-5 col-xs-10"><form:input type="text" path=""  value="${passport_info.sur_name }" class="form-control" id="sname"/>  
						  </div></div> 
						   
						  	 <div id="letter_append_15" class="modal fade ">      <!-- letter_append_final  -->
    <div class="modal-dialog" style="width:1000px;">
    
      <!-- Modal content-->
      <div class="modal-content">
      <div class="modal-header">
          <button type="button" class="close" data-dismiss="modal">&times;</button>
          <h4 class="modal-title"> </h4>
        </div>
        <div class="modal-body">


	    <div class="maindiv-preview" style="width:900px;">
	      
	      <div class="visa_letter_append"></div>
       
           
		   	<c:if test="${renewal.visainfo.is_cancelled ==0}">
			<button type="button" id="print_pdf" class="btn btn-primary rectborder">  Print  </button> <!-- Print -->
			<button type="button" id="email" data-id="${renewal.id }" class="btn btn-primary rectborder renewal_send_email"> Send Via Email </button><!--  Email -->					
		  	</c:if>
	     </div>      
            </div>
        </div>
        </div>
        </div>
                          
						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="fname">First Name</label>  
						    <div class="col-sm-5 col-xs-10"><form:input type="text" path=""  value="${passport_info.first_name }" class="form-control" id="fname"/></div></div>  
						    

						    <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="mname">Middle Name</label>  
						    <div class="col-sm-5 col-xs-10"><form:input type="text" path=""  value="${passport_info.middle_name }" class="form-control" id="mname"/></div>
						  </div> 
						  						 

						  <div class="form-group lg-inp">  
						    <label class="col-sm-4 col-xs-12" for="addr">Address</label>  
						    <div class="col-sm-5 col-xs-10"><textarea class="form-control lg-inp" path=""  value="" id="addr"> ${passport_info.address }</textarea>
						  </div> </div>
						  <br/>

						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="phno">Phone Number</label>  
						    <div class="col-sm-5 col-xs-10"><form:input type="text" path=""  value="${applicant.phone }" class="form-control" id="phno"/>   
						  </div> </div>
						  

						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="emailid">Email ID</label>   
						   <div class="col-sm-5 col-xs-10"> <form:input type="email" path=""  value="${applicant.email}" class="form-control" id="email_id"/> 
						  </div> </div>
						  

						   <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="gendr">Gender</label>  
						     <div class="col-sm-5 col-xs-10"><form:input type="text" path="" value="${passport_info.gender}" class="form-control " id="gendr" readonly="true"/></div>  
						  </div> 
						  
						  
						  <fmt:formatDate value="${passport_info.dob}" pattern="dd-MMM-yyyy" var="dob" />
										 
						<div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="dob">Date of Birth</label>  
						 	    <div class="col-sm-5 col-xs-10"><div class='date' id='datetimepicker1'>
			                    <form:input value="${dob}" path=""  type="text"  class="form-control" id="" readonly="true" />
			                 
		                    </div></div>
						  </div>  
						  

						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="nationality">Nationality</label>  
						    <div class="col-sm-5 col-xs-10"><form:input type="text" path=""  value="${passport_info.nationality }" class="form-control" id="nationality"/>  
						  </div> </div>
						  
                            <fmt:formatDate value="${passport_info.passport_issueddate}" var="pass_issude" 
                                type="date" pattern="dd-MMM-yyyy" />
						    <fmt:formatDate value="${passport_info.passport_expirydate}" var="pass_expiry" 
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
						     <fmt:formatDate value="${applicant.departure_date}" pattern="dd-MMM-yyyy" var="departuredate" />
						     
						   <fmt:formatDate value="${applicant.visainfo.issued_date }" pattern="dd-MMM-yyyy" var="parivaldate" />
						     <fmt:formatDate value="${applicant.visainfo.expiry_date }" pattern="dd-MMM-yyyy" var="pdeparturedate" /> 

 
 

						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="arrival-calnd-date">Arrival</label>  
						   <!--  <input type="text" class="form-control" id="arrival-calnd-date">   -->
						    <div class="col-sm-5 col-xs-10"><div class='date' id='datetimepicker1'>
			                   <form:input type='text' value="${arivaldate}" path="" class="form-control datepicker" />
			                   <!--  <span class="input-group-addon"><span class="glyphicon glyphicon-calendar"></span>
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
							</c:if>
	                       <!-- previous duration -->
						  
						  

						<%--   <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="Departure-calnd-date">Departure</label>  
						    <!-- <input type="text" class="form-control" id="Departure-calnd-date"> --> 
						    <div class="col-sm-5 col-xs-10"><div class='date' id='datetimepicker1'>
			                     <form:input type='text' value="${departuredate}" path="" class="form-control datepicker" />
			                   <!--  <span class="input-group-addon"><span class="glyphicon glyphicon-calendar"></span>
			                    </span> -->
		                    </div> </div>
						  </div> 
						   --%>
						   
						   <fmt:formatDate value="${applicant.visainfo.issued_date }" pattern="dd-MMM-yyyy" var="parivaldate" />
                             <fmt:formatDate value="${applicant.visainfo.expiry_date }" pattern="dd-MMM-yyyy" var="pdeparturedate" />



                           <div class="form-group">
                            <label class="col-sm-4 col-xs-12" for="date-visa-issued">Old Visa Issued Date</label>
                            <div class="col-sm-5 col-xs-10"><div class='' id=''>
                                <form:input type='text' class="form-control " value="${parivaldate}" path="" id="" readonly="true"  />
                            </div> </div>
                          </div>


                           <div class="form-group ">
                            <label class="col-sm-4 col-xs-12" for="visa-exp-date">Old Visa Expiry Date</label>
                            <div class="col-sm-5 col-xs-10"><div class='' id=''>
                                <form:input type='text' class="form-control " value="${pdeparturedate}" path="" id=""  readonly="true"/>
                            </div> </div>
                          </div>
						   
						   
						   

						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="visa-rq-received">Visa Renewal Request Date</label>  
						    <!-- <input type="text" class="form-control" id="visa-rq-received"> -->  
						    <div class="col-sm-5 col-xs-10"><div class='date' id='datetimepicker1'>
			                   <form:input type='text' path="renewal_requestdate" class="form-control datepicker" />
			                    <!-- <span class="input-group-addon"><span class="glyphicon glyphicon-calendar"></span>
			                    </span> -->
		                    </div></div>
						  </div> 
						  
						  
						  
						 
						  
						  
						<c:if test="${renewal.status == 'renewed' }">
						  <div class="form-group">  
						   <label class="col-sm-4 col-xs-12" for="visa-no">Visa Number</label>  <!--  value="NRU320531" -->
						    <div class="col-sm-5 col-xs-10"><form:input type='text' path="visainfo.visa_number" class="form-control" id="visa_number_id" /> 
						  </div> 
						  
						    <div class="col-sm-2 col-xs-2">
					               <a data-target="#letter_append_15" data-toggle="modal" id="popmodal_${id}" class="final_renew_button" href="#"> 
<!-- 					          			 <img width="30" height="30" style="max-width: inherit;" data-toggle="tooltip" data-placement="top" title="View Visa"   alt="" class="img-thumbnail" src="/visa/resources/images/view.png">
 -->		
  <img style="max-width: inherit;" data-toggle="tooltip" data-placement="top" title="View Visa" alt="" class="img-thumbnail" src="/visa/resources/images/view.png" width="30" height="30">
 			       		   </a>
					       </div>
						  
						  </div>
						  

						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="date-visa-issued">Renew Visa Issued Date</label>  						   
						    <div class="col-sm-5 col-xs-10"><div class='' id='datetimepicker6'>
			                    <form:input type='text' class="form-control datepicker" path="visainfo.issued_date" id="date-visa-issued" />
			                    <!-- <span class="input-group-addon"><span class="glyphicon glyphicon-calendar"></span>
			                    </span> -->
		                    </div> </div>
						  </div> 
						  
						  </c:if>
						  
						    <c:set value="${renewal.visainfo.duration}" var="dur"></c:set>
							<c:choose>
							<c:when test="${dur == 1}">
							
							
							 <div class="form-group" id="dur_one">  
						    <label class="col-sm-4 col-xs-12" for="duratn1">Visa Renewal Duration</label>  
						   <div class="col-sm-5 col-xs-10">
						   <form:input type="text" class="form-control " id="duratn_one" path="" value="${dur} Month" readonly="true"/>  
						 
							  </div>
							 <!-- <div class="col-sm-5 col-xs-10"><input  type="text" class="form-control preview-style" style="display:none" id="duratn2"/></div> -->
						  </div> 
							
							</c:when>
							
							<c:when test="${dur>12 && type == 0 }">
							<c:set value="${dur/12 }" var="year"></c:set>
							
							<c:set value="${fn:substringBefore(year, '.')}" var="final1"></c:set>
							<%-- <c:out value="${final1 }"></c:out> --%>
							
							
							
							 <div class="form-group" id="dur_one">  
						    <label class="col-sm-4 col-xs-12" for="duratn1">Visa Renewal Duration</label>  
						   <div class="col-sm-5 col-xs-10">
						   <form:input type="text" class="form-control " id="duratn_one" path="" value="${final1} Years" readonly="true"/>  
						 
							  </div>
							 <!-- <div class="col-sm-5 col-xs-10"><input  type="text" class="form-control preview-style" style="display:none" id="duratn2"/></div> -->
						  </div> 
							
							</c:when>
							
							
							<c:when test="${dur>12 && type == 1 }">
							
							
							
							 <div class="form-group" id="dur_one">  
						    <label class="col-sm-4 col-xs-12" for="duratn1">Visa Renewal Duration</label>  
						   <div class="col-sm-5 col-xs-10">
						   <form:input type="text" class="form-control " id="duratn_one" path="" value="${dur} Months" readonly="true"/>  
						 
							  </div>
							 <!-- <div class="col-sm-5 col-xs-10"><input  type="text" class="form-control preview-style" style="display:none" id="duratn2"/></div> -->
						  </div> 
							
							</c:when>
							
							
							
							<c:otherwise>
							  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="duratn1">Visa Renewal Duration</label>  
						   <div class="col-sm-5 col-xs-10">
						   <form:input type="text" class="form-control " id="duratn1" path="" value="${dur} Months" readonly="true"/>  
						  
							  </div>
							 <!-- <div class="col-sm-5 col-xs-10"><input  type="text" class="form-control preview-style" style="display:none" id="duratn2"/></div> -->
						  </div> 
							</c:otherwise>
							</c:choose>
							
	 
							 <form:hidden path="visainfo.duration"/>
							 <form:hidden path="visainfo.duration_type"/>
							 <form:hidden path="visainfo.months"/>
						  
						    <c:set var="sum"><fmt:formatNumber type="number" minFractionDigits="2" maxFractionDigits="2" value="${renewal.paymentinfo.total_amount}" /></c:set>
					 <c:set var="processfee"><fmt:formatNumber type="number" minFractionDigits="2" maxFractionDigits="2" value="${renewal.paymentinfo.processing_fee}" /></c:set>
					 <c:set var="specialfee"><fmt:formatNumber type="number" minFractionDigits="2" maxFractionDigits="2" value="${renewal.paymentinfo.special_fee}" /></c:set>  
						 
 

						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="visa-exp-date">Renew Visa Expiry Date</label>  					
						    <div class="col-sm-5 col-xs-10"><div class='date' id='datetimepicker7'>
			                    <form:input type='text' path="visainfo.expiry_date" class="form-control datepicker" id="" />
			                    <!-- <span class="input-group-addon"><span class="glyphicon glyphicon-calendar"></span>
			                    </span> -->
		                    </div> </div>
						  </div> 
						  
						  
						  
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
						  

						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="officer-name">Officer Name</label>  
						    <div class="col-sm-5 col-xs-10"><form:input type="text" id="issued_officer_p"  path="officer_name" class="form-control" />  
						  </div> </div>  
						  
						
						  <!-- Final Pending Approval  -->
						  <%--  <c:if test="${renewal.status != 're_dirapproval2'}"> --%>
						   
						    
						    <c:if test="${renewal.status == 're_dirapproval2' || renewal.status == 're_dirapproval1' || renewal.status == 'need_dtl_initial'
									     || renewal.status == 're_geninvoice' || renewal.status == 're_invoiced' || renewal.status == 'need_dtl_final'
									     || renewal.status == 're_renew_visa' || renewal.status == 'renewed'   }">
						   			
						  <c:set value="${renewal.visainfo.fee_waiver}" var="fee"></c:set>
						  <c:if test="${fee == 0}">
						  <c:set value="No" var="y"></c:set>
						  </c:if>
						   <c:if test="${fee == 1}">
						  <c:set value="Yes" var="y"></c:set>
						  </c:if>
						  
						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="">Eligible for Fee Waiver</label>  
						   <div class="col-sm-5 col-xs-10"> <form:input type="text" path="" value="${y}" class="form-control " readonly="true"  id="eligible-visa"/>  
						  </div> </div>
						  
						  <form:hidden path="visainfo.fee_waiver"/>
						   			
						   				<div class="form-group">  
									   <label class="col-sm-4 col-xs-12" for="eligible-visa">Eligible For Visa Extenstion</label>  
									  <div class="col-sm-5 col-xs-10"><form:select class="form-control" path="visainfo.renewal" id="eligible-visa">
										    <form:option value="1">No</form:option>
										    <form:option value="0">Yes</form:option>							  
										 </form:select></div>
									  </div> 
									  
							 </c:if>
									
								<!-- now	 -->
								
								
								
								  <c:if test="${renewal.status == 'check_eligibility' || renewal.status == 're_dirapproval1' || renewal.status == 're_geninvoice' }">
						    <c:if test="${renewal.paymentinfo.is_special_fee== false }">
						   <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="processing_fee">Visa Fee</label>   
						    <div class="col-sm-5 col-xs-10">
							<form:input type="text" class="form-control" id="visa_fee" value="${sum}" path="paymentinfo.total_amount" /> 
						   </div>
						   </div>
						  
<%-- 						  <c:out value="${applicantinfo.paymentinfo.is_special_fee}"></c:out>
 --%>						
						   <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="processing_fee">Processing Fee</label>   
						    <div class="col-sm-5 col-xs-10">
							<form:input type="text" class="form-control" id="visa_fee" value="${processfee}" path="paymentinfo.processing_fee" /> 
						     
						   </div>
						   </div>
						  </c:if>  
						   </c:if>
						     
						    <c:if test="${renewal.status == 're_dirapproval1' || renewal.status == 're_geninvoice'}">
						    <c:if test="${renewal.paymentinfo.is_special_fee==true }">
						   	<div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="special_fee">Special Fee</label>   
						    <div class="col-sm-5 col-xs-10">
						    <form:input type="text" class="form-control" id="special_fee" value="${specialfee}"  path="paymentinfo.special_fee" /> 
						    </div>
						    <div class="col-sm-2 col-xs-2">
					        <form:checkbox path="paymentinfo.is_special_fee" id="is_special_fee"/>
					        </div>
						    </div>
						   </c:if>
						    </c:if>
								
								<!-- now -->
									
									
									
									
									
									
									
									 
									
<%-- 							<c:if test="${renewal.visainfo.fee_waiver == 0}">
 --%>							
 				         <c:if test="${renewal.visainfo.fee_waiver==0 && renewal.paymentinfo.is_invoiced==1}">
 
 		 
								  <c:if test="${renewal.status == 're_dirapproval2'  || renewal.status == 'need_dtl_final' || renewal.status == 'need_dtl_initial'
									     || renewal.status == 're_geninvoice' || renewal.status == 're_invoiced' || renewal.status == 're_renew_visa' || renewal.status == 'renewed'    }">
									  
									 
									  <%-- <div class="form-group">  
									   <label class="col-sm-4 col-xs-12" for="director-approval">Initial Director Approval</label>  
									   <div class="col-sm-5 col-xs-10"><form:select class="form-control" path="dir_approval" id="director-approval">
										    <form:option value="0">Approve</form:option>
										    <form:option value="1"> Reject </form:option>		
										    <form:option value="2">Need Further Details</form:option>					  
										 </form:select> </div>
									  </div> 
									  
									  
 									<c:set value="${renewal.dir_approval }" var="approv"></c:set>
                                          <c:if test="${approv ==1 || approv == 2}">
                                        <div class="form-group lg-inp" id="reason" style="color: red;">
                                            <label class="col-sm-4 col-xs-12" for="resn">Reason</label>
                                        <div class="col-sm-5 col-xs-10"><form:textarea class="form-control lg-inp" id="resn" path="visainfo.reason"></form:textarea>
                                      </div></div>

                                      </c:if> --%>
                                      
                                      
                          <c:set value="${renewal.dir_approval}" var="approv"></c:set>
                          <c:if test="${approv == 0 }">
                          <c:set value="Approve" var="app"></c:set>
                          </c:if>
                           <c:if test="${approv == 1 }">
                          <c:set value="Reject" var="app"></c:set>
                          </c:if>
                           <c:if test="${approv == 2 }">
                          <c:set value="Need Further Details" var="app"></c:set>
                          </c:if>


                           <div class="form-group">
                           <label class="col-sm-4 col-xs-12" for="director-approval">Initial Director Approval</label>
                            <div class="col-sm-5 col-xs-10"><form:input type="text" class="form-control"  path="" value="${app}" id="director_approval1" readonly="true"/>
                          </div> </div>

                         <form:hidden path="dir_approval" />

                            <div class="form-group lg-inp" id="reason1">
                            <label class="col-sm-4 col-xs-12" for="resn">Reason</label>
                            <div class="col-sm-5 col-xs-10"><form:textarea class="form-control lg-inp" path="visainfo.reason"  id="resn" readonly="true"/>
                          </div></div>
									  
									</c:if>									
							<%--  </c:if> --%>
							
						 <%--  <c:set var="billableTime"><fmt:formatNumber type="number" minFractionDigits="2" maxFractionDigits="2" value="${renewal.paymentinfo.total_amount + renewal.paymentinfo.processing_fee}" /></c:set> --%>
						  <c:choose>
								<c:when test="${renewal.paymentinfo.is_special_fee == true }">
								<c:set var="billableTime"><fmt:formatNumber type="number" minFractionDigits="2" maxFractionDigits="2" value="${renewal.paymentinfo.special_fee}" /></c:set>
								</c:when>
								<c:otherwise>
								<c:set var="billableTime"><fmt:formatNumber type="number" minFractionDigits="2" maxFractionDigits="2" value="${renewal.paymentinfo.total_amount + renewal.paymentinfo.processing_fee}" /></c:set>
								</c:otherwise>
							</c:choose>
							
							 
							  <c:set value="${renewal.paymentinfo.total_amount + renewal.paymentinfo.processing_fee}" var="fee">
									  </c:set>
									  <form:hidden path="paymentinfo.total_amount"/>
									  
									  <%--  <c:if test="${ renewal.visainfo.fee_waiver == 0 } "> --%>
									  	 <c:if test="${renewal.status == 're_dirapproval2' || renewal.status ==  'need_dtl_final'
									     || renewal.status == 're_invoiced'  
									     || renewal.status == 're_renew_visa' || renewal.status == 'renewed'  }">
									  
									 
									  
									  <div class="form-group">  
										   <label class="col-sm-4 col-xs-12" for="invoice">Total Amount</label>  
										    <div class="col-sm-5 col-xs-10"><form:input type="text" path="" value="${billableTime}" class="form-control" id="invoice"/>  
										 </div> <!-- </div> -->
										 
<%-- 										 <c:if test="${renewal.paymentinfo.total_amount != 0 }">
 --%>										 
										 	  <c:if test="${renewal.paymentinfo.total_amount != 0 || renewal.paymentinfo.special_fee!=0 && renewal.paymentinfo.is_invoiced !=0 }">
								
										 
										 	  <div class="col-sm-2 col-xs-2">
					               <a href="#" class="show_invoice_template_renewal" id="popmodal_${id }" data-toggle="modal" data-target="#myModal123"> 
					          			 <img src="<c:url value="/resources/images/view.png"></c:url>" class="img-thumbnail"  alt="" width="30" height="30" style="max-width: inherit;" >
					       		   </a>
					       </div>
					       </c:if>
						  <!--  </div> -->

						  
	 <div id="myModal123" class="modal fade">
    <div class="modal-dialog" style="width:1000px;">
    
      <!-- Modal content-->
      <div class="modal-content">
        <div class="modal-header">
          <button type="button" class="close" data-dismiss="modal">&times;</button>
          <h4 class="modal-title"> </h4>
        </div>
        <div class="modal-body">


	    <div class="maindiv-preview" style="width:900px;">
	      
	      	    <div class="invoice_template_append"></div>
	      	    <div class="form-group text-center">
						        <button type="button" class="btn btn-primary rectborder" id="inv_print"> Print </button>
						    	<button type="button" class="btn btn-primary rectborder" id="inv_rev_email" data-id="new_${id }" > Send Email</button>
	      </div>
	      
         
		  	
	     </div>      
            </div>
        </div>
        </div>
        </div>
        <!-- <div class="modal-footer">
          <button type="button" class="btn btn-default" data-dismiss="modal">Close</button>
        </div> -->
      </div>
										 
										 </c:if>
										<%--  </c:if> --%>
										 

										 
										 <%--  <c:if test="${ renewal.visainfo.fee_waiver==0  } "> --%>
										 <c:if test="${renewal.status == 're_dirapproval2'  || renewal.status == 'renewed' || renewal.status == 're_renew_visa'    }">
										 
										
										 
									  <div class="form-group">  
									   <label class="col-sm-4 col-xs-12" for="payment-receiptno">Payment Receipt Number</label>  
									    <div class="col-sm-5 col-xs-10"><form:input type="text" path="paymentinfo.receipt_no"  class="form-control" id="payment-receiptno"/>   
									  </div> </div>
									  
			
									  <div class="form-group">  
									   <label class="col-sm-4 col-xs-12" for="pay-receipt">Payment Receipt</label>  
									    <div class="col-sm-5 col-xs-10"><form:input type="text" path="paymentinfo.receipt" class="form-control" id="pay-receipt"/>  
									  </div> <!-- </div> -->
									  
									  
									  
									  
									  
						
                           
                           
						   <c:set var="name" value="${renewal.paymentinfo.receipt}"></c:set>
						  		<c:set value="${fn:substringAfter(name, '.')}" var="final5"></c:set>
						  		
						  <c:if test="${!empty renewal.paymentinfo.receipt }">
						  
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
						  </c:if>


                                            <!-- NOW -->
						  
						  				  <div class="modal fade" id="imagemodal_vr" tabindex="-1" role="dialog" aria-labelledby="myModalLabel" aria-hidden="true">
						         <div class="modal-dialog" style="width:75%;height:90%;">
						           <div class="modal-content" style="width:100%;height:100%">
						             <div class="modal-header">
						               <button type="button" class="close" data-dismiss="modal"><span aria-hidden="true">&times;</span><span class="sr-only">Close</span></button>              
						             </div>
						             <div class="modal-body" style="height:100%">
						             
						            
<%-- 						             	<object style="width:100%;height:300px;"  id="imagepreview" data="${pageContext.request.contextPath}/resources/images/${uploadReceipts}" >
 --%>										 <a href="" id="" target="_blank">
                                      
                                          <object style="width:100%;height:75%;"  id="imagepreview1" data="">                                         </object> 
                                             </a>
                                        <%--  
 						            	  <c:set var="name" value="${applicantinfo.paymentinfo.receipt}"></c:set>
						  		<c:set value="${fn:substringAfter(name, '.')}" var="final5"></c:set>
						  		
						  		 --%>
                                   
                                   <c:if test="${! empty renewal.paymentinfo.receipt }">
                                <%--    <c:out value="inside not empty"></c:out> --%>
                                    <c:choose>
					            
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
                                   
                                    
                                   
                                   
                                  <%--  <a href="" id="" target="_blank">
                                   <object style="width:100%;height:300px;"  id="imagepreview11" data="/visa/resources/images/${renewal.paymentinfo.receipt}">
 
 
                                         </object> 
                                   </a> --%>
                                   </c:if>
                                         
										<a href="${pageContext.request.contextPath}/resources/images/${renewal.paymentinfo.receipt}"  id="hh" target="_blank">Download</a>
						             
						             
						             
<!-- 						               <img src="" id="imagepreview1" style="width:100%;height:300px;  ">
 -->						             </div>
 
                                          
						           
						           </div>
						         </div>
                             </div>
						  


						  <div class="modal fade" id="imagemodal_docur" tabindex="-1" role="dialog" aria-labelledby="myModalLabel" aria-hidden="true">
						         <div class="modal-dialog" style="width:75%;height:90%;">
						           <div class="modal-content" style="width:100%;height:100%">
						             <div class="modal-header">
						               <button type="button" class="close" data-dismiss="modal"><span aria-hidden="true">&times;</span><span class="sr-only">Close</span></button>              
						             </div>
						          <div class="modal-body_doc" style="height:100%">
                                         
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
                                            
                                            
                                            
                                            <a href="${pageContext.request.contextPath}/resources/images/${renewal.paymentinfo.receipt}"  id="hhhh" target="_blank">Download</a>
                                            </div>
 
						           
						           </div>
						         </div>
                             </div>
						  
						  </div>
						  <!-- NOW  -->
									  
								        </c:if>
								
										</c:if>
										
										<c:if test="${renewal.status == 'renewed' || renewal.status == 're_renew_visa'  || renewal.status == 'need_dtl_final'  }">
										  <%-- <div class="form-group">  
										   <label class="col-sm-4 col-xs-12" for="director-approval">Final Director Approval</label>  
										   <div class="col-sm-5 col-xs-10"><form:select class="form-control" path="fin_director_approval" id="director-approval">
											    <form:option value="0">Approve</form:option>
											    <form:option value="1">Rejected </form:option>		
											    <form:option value="2">Need Further Detail</form:option>							  
											 </form:select> </div>
										  </div> 
										  
										  
 										<c:set value="${renewal.fin_director_approval }" var="approv"></c:set>
                                          <c:if test="${approv ==1 || approv == 2}">
                                        <div class="form-group lg-inp" id="reason" style="color: red;">
                                            <label class="col-sm-4 col-xs-12" for="resn">Reason</label>
                                        <div class="col-sm-5 col-xs-10"><form:textarea class="form-control lg-inp" id="resn" path="visainfo.reason"></form:textarea>
                                      </div></div>

                                      </c:if> --%>
                                      
                                      <c:set value="${renewal.fin_director_approval}" var="approve"></c:set>
                          <c:if test="${approve == 0 }">
                          <c:set value="Approve" var="app"></c:set>
                          </c:if>
                           <c:if test="${approve == 1 }">
                          <c:set value="Reject" var="app"></c:set>
                          </c:if>
                           <c:if test="${approve == 2 }">
                          <c:set value="Need Further Details" var="app"></c:set>
                          </c:if>

                          <div class="form-group">
                           <label class="col-sm-4 col-xs-12" for="director-approval">Final Director Approval</label>
                            <div class="col-sm-5 col-xs-10"><form:input type="text" class="form-control"  path="" value="${app}" id="director_approval1" readonly="true"/>
                          </div> </div>

                              <form:hidden path="fin_director_approval"/>


                            <div class="form-group lg-inp" id="reason1">
                            <label class="col-sm-4 col-xs-12" for="resn">Reason</label>
                            <div class="col-sm-5 col-xs-10"><form:textarea class="form-control lg-inp" path="visainfo.reason"  id="resn" readonly="true"/>
                          </div></div>
										  
										  </c:if>
						   
						  <%--  </c:if> --%>
						
						 <%--   <c:if test="${renewal.status != 'check_eligibility'}">

						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="eligible-waiver">Eligible For Fee Waiver</label>  
						    <div class="col-sm-5 col-xs-10"><form:select class="form-control"  path="visainfo.fee_waiver" id="eligible-waiver">
							    <form:option value="1">No</form:option>
							    <form:option value="0">Yes</form:option>							  
							 </form:select>  </div> 
						  </div> 
						  
						  
						
						
						  
						  

                       <div class="form-group">  
						   <label class="col-sm-4 col-xs-12" for="invoice">Invoice</label>  
						    <div class="col-sm-5 col-xs-10"><form:input type="text" path="paymentinfo.total_amount" class="form-control" id="invoice"/>  
						  </div> </div>
						  
                           
                           <div class="form-group">  
						   <label class="col-sm-4 col-xs-12" for="payment-receiptno">Payment Receipt Number</label>  
						    <div class="col-sm-5 col-xs-10"><form:input type="text" path="paymentinfo.receipt_no"  class="form-control" id="payment-receiptno"/>   
						  </div> </div>
						  

						  <div class="form-group">  
						   <label class="col-sm-4 col-xs-12" for="pay-receipt">Payment Receipt</label>  
						    <div class="col-sm-5 col-xs-10"><form:input type="text" path="paymentinfo.receipt" class="form-control" id="pay-receipt"/>  
						  </div> </div>
						  
                           
                           <div class="form-group">  
						   <label class="col-sm-4 col-xs-12" for="director-approval">Director Approval</label>  
						   <div class="col-sm-5 col-xs-10"><form:select class="form-control" path="visainfo.fin_director_approval" id="director-approval">
							    <form:option value="1">Approve</form:option>
							    <form:option value="0"> Disapprove </form:option>							  
							 </form:select> </div>
						  </div>  
						  		</c:if>	 --%>
						 
						 
						<%-- <c:out value="${visainfo.id }"></c:out> --%>
						
						
						<%-- <c:if test="${!empty renewal.visainfo.reason}">
                      <div class="form-group lg-inp">  
						    <label class="col-sm-4 col-xs-12" for="resn">Reason From Director</label>  
						    <div class="col-sm-5 col-xs-10"><textarea class="form-control lg-inp" id="resn" readonly="true">${renewal.visainfo.reason}</textarea>  
						  </div></div> 
						  <br/>
						   <form:hidden path="visainfo.reason" value="${renewal.visainfo.reason}"/> 
				</c:if>	 --%>
						
						
						  <c:choose>
						  <c:when test="${visainfo.is_cancelled==1}">

						   <fmt:formatDate value="${cancel.cancel_requestdate}" var="formattedDate" 
                                type="date" pattern="dd-MMM-yyyy" />
                                <fmt:formatDate value="${cancel.cancelled_date}" var="formattedDate1" 
                                type="date" pattern="dd-MMM-yyyy" />
						  
						  
						   <div class="form-group">  
							<label class="col-sm-4 col-xs-12" for="status">Status</label>  
								<div class="col-sm-5 col-xs-10"><input type="text" value="Cancelled" class="form-control" id="invoice1"/>  
								</div> 
							</div>
						  
						   <div class="form-group">  
							<label class="col-sm-4 col-xs-12" for="status">Cancel Request Date</label>  
								<div class="col-sm-5 col-xs-10"><input type="text" value="${formattedDate}" class="form-control" id="invoice1"/>  
								</div> 
							</div>
							
							
							<div class="form-group lg-inp">  
						    <label class="col-sm-4 col-xs-12" for="">Cancelled Reason</label>  
						   <div class="col-sm-5 col-xs-10"> <textarea class="form-control lg-inp" path="remarks" id="remarks">${cancel.reason}</textarea> 
						  </div> </div>
						  
							
							 <div class="form-group">  
							<label class="col-sm-4 col-xs-12" for="status">Cancelled Date</label>  
								<div class="col-sm-5 col-xs-10"><input type="text" value="${formattedDate1}" class="form-control" id="invoice1"/>  
								</div> 
							</div>
						  
						  
						  
						  </c:when>
						  <c:otherwise>
						   <div class="form-group">  
							<label class="col-sm-4 col-xs-12" for="status">Status</label>  
								<div class="col-sm-5 col-xs-10"><input type="text" value="${yourNewMap[renewal.status]}" class="form-control" id="invoice12"/>  
								</div> 
							</div>
						  
						  </c:otherwise>
						  </c:choose>
						   
						  
								
								
								  
						      <!-- UPLOAD POP UP STARTS -->
                           
                    <%--           <c:if test="${!empty documents }">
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
								 
								 
								 
								     
                          <%--     <c:if test="${!empty documents }">
                              
                             
                              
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
						
															 <div class="form-group" align="center" ><label class="form-control preview-style"  style="color: #263c75"   >Previous Documents</label> </div>
						
						
						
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
						  
						  <hr>
						
						
						

					 <div class="form-group" align="center" ><label class="form-control preview-style"  style="color: #263c75"   >Renewal Documents</label> </div>
						   
						  		
									   <c:if test="${!empty documents }">
									   <c:set var="totalDoc" value="${fn:length(documents)}" />
						  	<c:forEach items="${documents}" var="document1" varStatus="loop">
						  		<%-- ${document.doc_type }  ${document.file_name }  --%>
						  		
						  		
						  		<c:set var="name" value="${document1.file_name}"></c:set>
						  		<c:set value="${fn:substringAfter(name, '.')}" var="final3"></c:set>
						  		
						  		
							<div class="form-group">  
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
<%-- 					     			 <img src="<c:url value="/resources/images/delete_icon.png" ></c:url>" class="img-thumbnail dialog_delete"  id="${document1.id}"  alt="" width="30" height="30" style="max-width: inherit;">
 --%>					       		      <%-- <c:out value="${document.id }"></c:out> --%>    <!-- doc_delete -->
					       		 
					       		  <c:if test="${loop.count == totalDoc &&  (sessionScope.ROLEID == 5||sessionScope.ROLEID == 6)}">
					          	  <a id="fileButtonaa">
					               <img src="<c:url value="/resources/images/sve.png"></c:url>" class="img-thumbnail" alt="" width="30" height="30" style="max-width: inherit;">
					          	
					              </a> </c:if>  
					       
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
								
					 <c:if test="${empty documents && (sessionScope.ROLEID == 5||sessionScope.ROLEID == 6)}">
					              
					               <div class="form-group">  
							<label class="col-sm-4 col-xs-12" for="status">Document</label>  
								<div class="col-sm-5 col-xs-10"><input type="text" value="Nill" class="form-control" />  
								
								</div> 
								 <a id="fileButtonaa">
					               <img src="<c:url value="/resources/images/sve.png"></c:url>" class="img-thumbnail" alt="" width="30" height="30" style="max-width: inherit;">
					              </a> 
							</div>
					              </c:if>		 
										 
						   <div class="form-group lg-inp">  
						    <label class="col-sm-4 col-xs-12" for="">Remarks</label>  
						   <div class="col-sm-5 col-xs-10"> <form:textarea class="form-control lg-inp" path="remarks" id="remarks"/>
						  </div> </div>
						  
						  
						      
						   <div class="form-group lg-inp">  
						<label class="col-sm-4 col-xs-12" for="">Last Updated Details</label> 
						    <div class="col-sm-5 col-xs-10"><form:textarea class="form-control lg-inp" id="remarks" path="remark_details"></form:textarea>  
						  </div></div> 
						  
		 
						<div class="form-group text-center">
						<c:if test="${renewal.status == 'renewed'}">
						 <button type="button" class="btn btn-primary rectborder final_renew_button" data-target="#letter_append_15" data-toggle="modal"  id="pop_${renewal.id}" >Print</button>    
						 <button type="button" class="btn btn-primary rectborder final_renew_button" data-target="#letter_append_15" data-toggle="modal"  id="pop_${renewal.id}">Send Via Email</button>    
							
							
							</c:if>
							<c:choose>
								<c:when test="${!empty type_search }">
									<form:hidden path="" value="${search_value}" id="in"/>
				       				  <form:hidden path="" value="${visaid}" id="search_visaid"/>
                        			 <form:hidden path="" value="${passid}" id="search_passid"/>
									<button type="button" class="btn btn-primary rectborder final_issue_button" id="search_back">Cancel</button>    
								</c:when>
								<c:otherwise>
									<a href="${pageContext.request.contextPath}/visa/renewal/listapplications" class="btn btn-primary rectborder" role="button"> Cancel </a>
								</c:otherwise>
							</c:choose>
							
							  
							 <!--  <button type="button" class="btn btn-primary" data-toggle="modal" data-target="#myModal">Open Modal</button> -->    			    
						    </div>
						   </div>
						   
						   </form:form>
							
						</div>		
			    </div> 
			    
			    </div> 
			    

   
            </div>
        </div>
      
      
       <div class="modal fade" id="imagemodal_Upload" tabindex="-1" role="dialog" aria-labelledby="myModalLabel" aria-hidden="true">
						         <div class="modal-dialog">
						           <div class="modal-content">
						             <div class="modal-header">
						             
						               <button type="button" class="close" data-dismiss="modal"><span aria-hidden="true">&times;</span><span class="sr-only">Close</span></button>              
						             </div>
						            
						             <div class="modal-body" style="width:100%;height:auto">
						             
						         
					

                            <form:form action="${pageContext.request.contextPath}/renewal/renewalAddmore1/${id}" method="post"  enctype="multipart/form-data"  id="form"  > <!-- form -->
 					   <div class="form-group" id="upload-cat1">  
						   <label class="col-sm-4 col-xs-12" for="upld-doc1">Upload Documents</label>  
						     <div class="col-sm-5 col-xs-10"><select class="form-control" onchange="show_choosefile1()" id="upld-doc1" name="doc_type">
							    <option disabled="disabled" selected="selected" value="select">select</option> 
							    <option value="Passport"> Passport </option>
							    <option value="Document-I"> Document-I </option>	
							    <option value="Document-II">Document-II</option>					  
							 </select></div> 
						   </div>
						  
						   <%-- <input type="hidden" value="/visa/checkavailability/directorapproval/${id}/check" name="page_path">
  --%>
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
				             
				             <input type="hidden"  value="${id}" id="idd"/>
				                 
				              <button type="submit"  id="renewalFileUP" class="btn btn-primary rectborder" >Submit</button>
				               </div>
						          </form:form>
						            
						            
						            <!-- ADD MORE POP-UP PAGE ENDS--> 
						            
						             </div>
						           
						           </div>
						         </div>
                             </div>
      
    </tiles:putAttribute>
    </tiles:insertDefinition>