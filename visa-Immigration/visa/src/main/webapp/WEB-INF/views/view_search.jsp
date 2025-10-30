<%@ taglib uri="http://www.springframework.org/tags/form" prefix="form" %>
<%@ taglib uri="http://www.springframework.org/tags" prefix="spring" %> 
<%@ taglib uri="http://tiles.apache.org/tags-tiles" prefix="tiles" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
 <%@ taglib uri = "http://java.sun.com/jsp/jstl/functions" prefix = "fn" %>
 <%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
 

<tiles:insertDefinition name="innerTemplate">
    <tiles:putAttribute name="body">
    
    
    								<jsp:useBean id="yourNewMap" class="java.util.HashMap" scope="request"/>
									<c:set target="${yourNewMap}" property="check" value="Check Eligibility"/>
									<c:set target="${yourNewMap}" property="pending_approval1" value="Pending Initial Approval"/>
									<c:set target="${yourNewMap}" property="geninvoice" value="Generate Invoice"/>
									<c:set target="${yourNewMap}" property="invoiced" value="Invoiced"/>
									<c:set target="${yourNewMap}" property="cancelled" value="Cancelled"/>
									<c:set target="${yourNewMap}" property="blacklisted" value="Blacklisted"/>
								    <c:set target="${yourNewMap}" property="pending_approval2" value="Pending Final Approval"/>
								    <c:set target="${yourNewMap}" property="issue_visa" value="Issue visa"/> 
									<c:set target="${yourNewMap}" property="issued" value="Issued"/> 
									
									<c:set target="${yourNewMap}" property="blcklisted" value="Black Listed"/>
									<c:set target="${yourNewMap}" property="not_eligible" value="Not Eligible"/>
									<c:set target="${yourNewMap}" property="renewal" value="Renewal Pending Initial Approval"/>
									<c:set target="${yourNewMap}" property="Disapproved" value=" Disapproved"/>
									<c:set target="${yourNewMap}" property="need_dtl_initial" value="Need Further Details"/>
									<c:set target="${yourNewMap}" property="need_dtl_final" value="Need Further Details"/>
				         	    	
    
    
 <!--main body part starts-->
      <div class="container">  	
        <div class="maindiv">    
		    <div class="panel panel-default panel-style">  
		      
		      <div class="panel-body">
		    
			    <div class="tbll preview_disable">
					<h1>VISA  - VISA APPLICATION</h1>  
					<br/><br/>
					
					
					    <form:form action=" " commandName="applicantinfo">  
					    <div class="form-class-nw" >
						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="passportno">Passport Number</label> 
						   
						    <div class="col-sm-5 col-xs-10"><form:input type="text" class="form-control" path="" value="${passport_info.passport_num }" id="passportno" /> <!--passportno_old passportno --> 
						  </div> </div>
						  
						<%--      <div class="form-group text-center">
							  <button type="button" class="btn btn-link" id="view-hist" data-toggle="collapse" data-target="#demo1">View History</button>							
							  <button type="button" class="btn btn-link" data-toggle="collapse"  id="pass-details" data-target="#demo2">Passport Details</button>   
						    </div>

                               

                              

						    <div class="collapse" id="demo1" >
						    <fieldset class="fieldsetstyle field-custom" >
								<legend class="lagendstyle leg-custom">Previous History</legend>
			                   
			                    <table class="table table-bordered table-responsive table-condensed" id="results">
								  <thead>
								    <tr>      
								      <th class="c-black">Passport No.</th>
								      <th class="c-black">Visa No.</th>
								      <th class="c-black">Name</th>
								      <!-- <th class="c-black ndisplay">DOB</th> -->
								      <th class="c-black ndisplay">Nationality</th>
								      <th class="c-black ndisplay">Gender</th>
								      <th class="c-black ndisplay">Duration Of Stay</th>
								      <th class="c-black ndisplay">Visa Type</th>
								      <!-- <th class="c-black ndisplay">Overstayed</th> -->
								      <th class="c-black">Status</th>
								    </tr>
								  </thead>
								
								</table>
                            </fieldset>	
                            </div>
							
								
				
							<div class="collapse" id="demo2">
                             <fieldset class="fieldsetstyle field-custom">
								<legend class="lagendstyle leg-custom">Passports</legend>
			                    <table class="table table-bordered table-responsive table-condensed" id="results1">
			                   
								  <thead>
								    <tr>      
								      <th class="c-black">Passport No.</th>
								      <th class="c-black">Sur Name.</th>
								      <th class="c-black">First Name.</th>
								    	     
								    </tr>
								  </thead>
								
								</table>
                            </fieldset>
                            </div>
						   --%>
						   
						   <!-- view-hist1 -->
						     <div class="form-group text-center">
							  <button type="button" class="btn btn-link" id="view-rev-hist" data-toggle="collapse" data-target="#demo1">View History</button>							
							  <button type="button" class="btn btn-link" id="pass-details2" data-toggle="collapse" data-target="#demo2">Passport Details</button>       			    
						    </div>

						    <div class="collapse" id="demo1">
						    <fieldset class="fieldsetstyle field-custom">
								<legend class="lagendstyle leg-custom">Previous History</legend><!-- renewal_his -->
			                    
			                    <table class="table table-bordered table-responsive table-condensed" id="results_reevidence">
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
								    <th class="c-black">Active/Inactive</th>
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
						    <div class="col-sm-5 col-xs-10"><form:input type="text" path="" value="${ passport_info.sur_name}" class="form-control" id="sname" />  
						  </div></div> 
						  
						  
                          
						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="fname">First Name</label>  
						    <div class="col-sm-5 col-xs-10"><form:input type="text" path="" value="${passport_info.first_name }" class="form-control" id="fname"/></div></div>  
						    

						    <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="mname">Middle Name</label>  
						    <div class="col-sm-5 col-xs-10"><form:input type="text" path="" value="${passport_info.middle_name }" class="form-control" id="mname"/></div>
						  </div> 
						  						 

						  <div class="form-group lg-inp">  
						    <label class="col-sm-4 col-xs-12" for="addr">Address</label>  
						    <div class="col-sm-5 col-xs-10"><textarea class="form-control lg-inp"  id="addr">${passport_info.address}</textarea> 
						  </div> </div>
						  <br/>

						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="phno">Phone Number</label>  
						    <div class="col-sm-5 col-xs-10"><form:input type="text" path="phone" class="form-control" id="phno"/>   
						  </div> </div>
						  

						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="emailid">Email ID</label>   
						   <div class="col-sm-5 col-xs-10"> <form:input type="email" path="email" class="form-control" id="email_id"/> 
						  </div> </div>
						  

						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="gendr">Gender</label>  
						     <div class="col-sm-5 col-xs-10"><form:input class="form-control" path="passport_info.gender" id="gendr"/>
							    <%--  <form:option value="Male">Male</form:option>
							    <form:option value="Female">Female</form:option>
							     <form:option value="Others">Others</form:option> --%>								  
							 </div>
						  </div> 
						  
						   <fmt:formatDate value="${passport_info.dob}" var="dob" 
                                type="date" pattern="dd-MMM-yyyy" />
						    <fmt:formatDate value="${passport_info.passport_issueddate}" var="pass_issude" 
                                type="date" pattern="dd-MMM-yyyy" />
						    <fmt:formatDate value="${passport_info.passport_expirydate}" var="pass_expiry" 
                                type="date" pattern="dd-MMM-yyyy" />
						  
						  <div class="form-group">
                            <label class="col-sm-4 col-xs-12" for="dob">Date of Birth</label>
                            <div class="col-sm-5 col-xs-10"><div class='date' id='datetimepicker1'>
                               <form:input type='text' class="form-control " path="" value="${dob}" id="" readonly="true" />

                            </div></div>
                          </div>
						  

						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="nationality">Nationality</label>  
						    <div class="col-sm-5 col-xs-10"><form:input type="text" path="" value="${passport_info.nationality}" class="form-control" id="nationality"/>  
						  </div> </div>
						  
						  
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
						    <div class="col-sm-5 col-xs-10"><form:input type="text" path="" value="${visainfo.visa_type}" class="form-control" id="visa-type"/>  
							    <%--   <form:option value="1">Business</form:option>
							    <form:option value="2">Education</form:option>	
							    <form:option value="3">Residence</form:option>	
							    <form:option value="4">Visit</form:option>	
							    <form:option value="5">Others</form:option>					  
							 </form:select> --%>	 </div> 
						  </div> 
						  

						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="categry">Category</label>  
						    <div class="col-sm-5 col-xs-10"><form:input class="form-control" path="" value="${category}" id="categry"/>
							   </div> 
						  </div> 
						  
						  
						  
						 	<div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="visa-type">Classification</label>   
						     <div class="col-sm-5 col-xs-10"><form:input type="text" path=""  value="${visainfo.classification }" class="form-control" id="visa-type" readonly="true" /></div>  
						  </div> 
						  
						  
 
						  
						   <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="arrival-calnd-date">Arrival</label>  
						   <!--  <input type="text" class="form-control" id="arrival-calnd-date">   -->
						    <div class="col-sm-5 col-xs-10"><div class='date' id='datetimepicker1'>
			                   <form:input type='text' path="arrival_date" class="form-control datepicker" />
			                   <!--  <span class="input-group-addon"><span class="glyphicon glyphicon-calendar"></span>
			                    </span> -->
		                    </div></div>
						  </div> 
						  
						  
						  <c:if test="${!empty visainfo.duration }">
						     
						 <c:set value="${visainfo.duration}" var="dur"></c:set>
						 <c:choose>
						 <c:when test="${dur == 1}">
							
							
						 <div class="form-group" id="dur_one">  
						 <label class="col-sm-4 col-xs-12" for="duratn1">Duration</label>  
						 <div class="col-sm-5 col-xs-10">
						 <form:input type="text" class="form-control " id="duratn_one" path="" value="${dur} Month" readonly="true"/>  
						 </div>
						 </div> 
							
						</c:when>
							
						<c:when test="${dur>12 && type == 0 }">
						<c:set value="${dur/12 }" var="year"></c:set>
							
						<c:set value="${fn:substringBefore(year, '.')}" var="final1"></c:set>
							<%-- <c:out value="${final1 }"></c:out> --%>
							
						 <div class="form-group" id="dur_one">  
						 <label class="col-sm-4 col-xs-12" for="duratn1">Duration</label>  
						 <div class="col-sm-5 col-xs-10">
						 <form:input type="text" class="form-control" id="duratn_one" path="" value="${final1} Years" readonly="true"/>  
						 
					     </div>
							 <!-- <div class="col-sm-5 col-xs-10"><input  type="text" class="form-control preview-style" style="display:none" id="duratn2"/></div> -->
						  </div> 
						</c:when>
						
						
								
						<c:when test="${dur>12 && type == 1 }">
						
							
						 <div class="form-group" id="dur_one">  
						 <label class="col-sm-4 col-xs-12" for="duratn1">Duration</label>  
						 <div class="col-sm-5 col-xs-10">
						 <form:input type="text" class="form-control" id="duratn_one" path="" value="${dur} Months" readonly="true"/>  
						 
					     </div>
							 <!-- <div class="col-sm-5 col-xs-10"><input  type="text" class="form-control preview-style" style="display:none" id="duratn2"/></div> -->
						  </div> 
						</c:when>
						
						
						<c:otherwise>
					    <div class="form-group">  
					    <label class="col-sm-4 col-xs-12" for="duratn1">Duration</label>  
					    <div class="col-sm-5 col-xs-10">
						<form:input type="text" class="form-control " id="duratn1" path="" value="${dur} Months" readonly="true"/>  
						  
						</div>
							 <!-- <div class="col-sm-5 col-xs-10"><input  type="text" class="form-control preview-style" style="display:none" id="duratn2"/></div> -->
						</div> 
						</c:otherwise>
						</c:choose>
						
						</c:if>
				
						  
						 <form:hidden path="visainfo.duration" id="du"/>
						  <form:hidden path="visainfo.duration_type"/>
						  <form:hidden path="visainfo.months"/>
						  
			   
 
 
						 
						  

						 <%--  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="Departure-calnd-date">Departure</label>  
						    <!-- <input type="text" class="form-control" id="Departure-calnd-date"> --> 
						    <div class="col-sm-5 col-xs-10"><div class='date' id='datetimepicker1'>
			                     <form:input type='text' path="departure_date" class="form-control datepicker" />
			                   <!--  <span class="input-group-addon"><span class="glyphicon glyphicon-calendar"></span>
			                    </span> -->
		                    </div> </div>
						  </div>  --%>
						  
						    <fmt:formatDate value="${visainfo.request_date}" var="visa_reqdate" 
                                type="date" pattern="dd-MMM-yyyy" />
						  

						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="visa-rq-received">Visa Request Received</label>  
						    <!-- <input type="text" class="form-control" id="visa-rq-received"> -->  
						    <div class="col-sm-5 col-xs-10"><div class='date' id='datetimepicker1'>
			                   <form:input type='text' path="" value="${visa_reqdate}" class="form-control datepicker" />
			                    <!-- <span class="input-group-addon"><span class="glyphicon glyphicon-calendar"></span>
			                    </span> -->
		                    </div></div>
						  </div> 
						  
						  <div id="letter_append_15" class="modal fade ">
    <div class="modal-dialog" style="width:1000px;">
    
      <!-- Modal content-->
      <div class="modal-content">
        <div class="modal-header">
          <button type="button" class="close" data-dismiss="modal">&times;</button>
          <h4 class="modal-title"> </h4>
        </div>
        <div class="modal-body">


	    <div class="maindiv-preview"   style="margin-top: 0px; ">  <!-- style="width:900px; -->
	      
	      <div class="visa_letter_append"></div>
       
		    <c:if test="${visainfo.is_cancelled ==0}">
			<button type="button" id="print_pdf" class="btn btn-primary rectborder">   Print  </button> <!-- Print -->
			<button type="button" id="email" data-id=${applicantinfo.id } class="btn btn-primary rectborder send_email"> Send Via Email </button><!--  Email -->					
		  	</c:if>
	     </div>      
            </div>
        </div>
        </div>
        </div>
						 
						  
						<c:if test="${applicantinfo.status == 'issued' }">
						  <div class="form-group">  
						   <label class="col-sm-4 col-xs-12" for="visa-no">Visa Number</label>   <%-- value="NRU320531" --%>
						    <div class="col-sm-5 col-xs-10"><form:input type='text' path="visainfo.visa_number" class="form-control" id="visa_number_id" /> 
						  </div> 
						  
						  <div class="col-sm-2 col-xs-2">
					               <a data-target="#letter_append_15" data-toggle="modal" id="popmodal_${applicantinfo.id }" class="final_issue_button" href="#"> 
<!-- 					          			 <img width="30" height="30" style="max-width: inherit;" data-toggle="tooltip" data-placement="top" title="View Visa"   alt="" class="img-thumbnail" src="/visa/resources/images/view.png">
 -->		
  <img style="max-width: inherit;" data-toggle="tooltip" data-placement="top" title="View Visa" alt="" class="img-thumbnail" src="/visa/resources/images/view.png" width="30" height="30">
 			       		   </a>
					       </div>
						  
						  
						  </div>
						  
						 <%--  <c:out value="${visainfo.issued_date}"></c:out> --%>
						   <fmt:formatDate value="${visainfo.issued_date}" var="issued_date" 
                                type="date" pattern="dd-MMM-yyyy" />
						  
<%-- <c:out value="${applicantinfo.visainfo.issued_date}"></c:out> --%>
						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="date-visa-issued">Date Visa Issued</label>  						   
						    <div class="col-sm-5 col-xs-10"><div class='' id='datetimepicker6'>
			                    <form:input type='text' class="form-control datepicker" path="" value="${issued_date}" id="" /><!-- date-visa-issued -->
			                    <!-- <span class="input-group-addon"><span class="glyphicon glyphicon-calendar"></span>
			                    </span> -->
		                    </div> </div>
						  </div> 
				  <%-- <form:hidden  path="" id="date-visa-issued" /> --%>
						  
<%-- <c:out value="${applicantinfo.visainfo.expiry_date}"></c:out>
 --%>						  
                             <fmt:formatDate value="${visainfo.expiry_date}" var="expiry_date" 
                                type="date" pattern="dd-MMM-yyyy" />
                           <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="visa-exp-date">Visa Expiry Date</label>  					
						    <div class="col-sm-5 col-xs-10"><div class='date' id='datetimepicker7'>
			                    <form:input type='text' path="" value="${expiry_date }" class="form-control datepicker" id="" /><!-- visa-exp-date -->
			                    <!-- <span class="input-group-addon"><span class="glyphicon glyphicon-calendar"></span>
			                    </span> -->
		                    </div> </div>
						  </div> 
		<%--  <form:hidden path="" id="visa-exp-date" /> --%>
						  
						  </c:if>
						  
						 <%--  <c:if test="${!empty visainfo.new_expiry_date }">
						  
						  	<div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="visa-exp-date">New Visa Expiry Date</label>  					
						    <div class="col-sm-5 col-xs-10"><div class='date' id='datetimepicker7'>
			                    <form:input type='text' path="visainfo.new_expiry_date" class="form-control datepicker" id="quantity3" />
			                    <!-- <span class="input-group-addon"><span class="glyphicon glyphicon-calendar"></span>
			                    </span> -->
		                    </div> </div>
						  </div> 
						  
						  </c:if> --%>
						  
						  
						  
						 <%--  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="client-dept-sponsr">Client/Dept./Sponsor Name</label>  
						   <div class="col-sm-5 col-xs-10"> <form:input type="text" path="sponsor_name" class="form-control" id="client-dept-sponsr"/>    
						  </div></div> 
						   --%>
						   
						   
						     <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="nationality">Client/Dept./Sponsor Name</label>  
						    <div class="col-sm-5 col-xs-10">
						    	<!-- <div class="col-sm-6 col-xs-8 nation_name"> -->
   									 <form:input type="text" class="form-control" id="client-dept-sponsr" value="${applicantinfo.sponsor_name}" path="" readonly="true" />
                                 <!--  </div> -->
						    </div>   
						   	
						  </div>
						  <c:if test="${applicantinfo.sponsor_name=='Other' }">
						  <div class="form-group " id="" style="" >  
						    <label class="col-sm-4 col-xs-12" for=""></label>  
						    <div class="col-sm-5 col-xs-10"><form:input type="text" class="form-control" id="sponsor_other" value="${applicantinfo.sponsor_other}" path="" readonly="true"  />
						  </div></div> 
 						</c:if>
						   
						   
						   <%--  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="nationality">Client/Dept./Sponsor Name</label>  
						    <div class="col-sm-5 col-xs-10">
						    	<div class="col-sm-6 col-xs-8 nation_name">
   									 <form:input type="text" class="form-control" id="client-dept-sponsr" value="${applicantinfo.sponsor_name}" path="" readonly="true" />
						    	
                                             
                                  </div>
                                  
                                  <c:if test="${applicantinfo.sponsor_name=='Other' }">
						    	<div class="col-sm-6 col-xs-4" id="spp">
						             <form:input type="text" class="form-control" id="sponsor_other" value="${applicantinfo.sponsor_other}" path="" readonly="true"  />
						    	</div>
						    	</c:if>
						    </div>    <!-- onblur="this.value=removeSpaces(this.value)" -->
						   	
						  </div>
						    --%>
						 
						  <c:if test="${applicantinfo.status == 'issued'}">

						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="officer-name">Officer Name</label>  
						    <div class="col-sm-5 col-xs-10"><form:input type="text" id="issued_officer_p"   path="officer_name" class="form-control" />  
						  </div> </div>  
						  </c:if>
						  
						  
						  
						   <c:if test="${applicantinfo.status == 'pending_approval2' || applicantinfo.status == 'pending_approval1' 
									     || applicantinfo.status == 'geninvoice' || applicantinfo.status == 'invoiced' 
									     || applicantinfo.status == 'need_dtl_initial' || applicantinfo.status == 'need_dtl_final'  
									     || applicantinfo.status == 'issue_visa' || applicantinfo.status == 'Rejected' || applicantinfo.status == 'check'  }">

						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="officer-name">Officer Name</label>  
						    <div class="col-sm-5 col-xs-10"><form:input type="text" id=""  path="officer_name" class="form-control" />  
						  </div> </div>  
						  </c:if>
						
						
						<!-- now -->
						   <c:if test="${applicantinfo.status == 'check' || applicantinfo.status == 'pending_approval1' || applicantinfo.status == 'geninvoice' }">
						    <c:if test="${applicantinfo.paymentinfo.is_special_fee== false }">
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
						   
						      
						    <c:if test="${applicantinfo.status == 'pending_approval1' || applicantinfo.status == 'geninvoice'}">
						    <c:if test="${applicantinfo.paymentinfo.is_special_fee==true }">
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
						 <c:set value="${applicantinfo.visainfo.fee_waiver}" var="fee"></c:set>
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
						
						    <%--  <!-- Final Pending Approval  -->
						   <c:if test="${applicantinfo.status != 'pending_approval2'}">
						    --%>
						    
						    <c:if test="${applicantinfo.status == 'pending_approval2' || applicantinfo.status == 'pending_approval1' 
									     || applicantinfo.status == 'geninvoice' || applicantinfo.status == 'invoiced' 
									     || applicantinfo.status == 'need_dtl_initial' || applicantinfo.status == 'issued'  || applicantinfo.status == 'need_dtl_final'  || applicantinfo.status == 'issue_visa' || applicantinfo.status == 'Rejected'  }">
						   				<div class="form-group">  
									   <label class="col-sm-4 col-xs-12" for="eligible-visa">Eligible For Visa</label>  
									  <div class="col-sm-5 col-xs-10"><form:select class="form-control" path="is_eligible" id="eligible-visa">
										    <form:option value="1">No</form:option>
										    <form:option value="0">Yes</form:option>							  
										 </form:select></div>
									  </div> 
									  
									 </c:if>
									 <c:if test="${visainfo.fee_waiver ==0 }">
								 <c:if test="${applicantinfo.status == 'pending_approval2' 
									     || applicantinfo.status == 'geninvoice' || applicantinfo.status == 'invoiced' 
									     || applicantinfo.status == 'need_dtl_final' || applicantinfo.status == 'issued'  || applicantinfo.status == 'issue_visa' || applicantinfo.status == 'Rejected'    }">
									    
									  
									     <c:set value="${visainfo.director_approval}" var="approv"></c:set>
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
									   <div class="col-sm-5 col-xs-10"><form:input class="form-control" path="" value="${app}" id="director-approval"/>
										    <%-- <form:option value="0">Approve</form:option>
										    <form:option value="1"> Reject </form:option>
										    <form:option value="2">Need Further Details</form:option>							  
										    							  
										 </form:select> --%> </div>
									  </div> 
									  
									  </c:if>
									  </c:if>
									  
									  
									  
									  
									  
	                     <c:choose>
							<c:when test="${applicantinfo.paymentinfo.is_special_fee == true }">
								<c:set var="billableTime"><fmt:formatNumber type="number" minFractionDigits="2" maxFractionDigits="2" value="${applicantinfo.paymentinfo.special_fee}" /></c:set>
							</c:when>
							<c:otherwise>
								<c:set var="billableTime"><fmt:formatNumber type="number" minFractionDigits="2" maxFractionDigits="2" value="${applicantinfo.paymentinfo.total_amount + applicantinfo.paymentinfo.processing_fee}" /></c:set>
							</c:otherwise>
						</c:choose>									  
									  <c:set value="${applicantinfo.paymentinfo.total_amount + applicantinfo.paymentinfo.processing_fee}" var="fee">
						  </c:set>
						  <form:hidden path="paymentinfo.total_amount"/>
						  
						  
						                 <c:if test="${visainfo.fee_waiver==0 }">
									  
									  	 <c:if test="${applicantinfo.status == 'pending_approval2' 
									     || applicantinfo.status == 'invoiced' 
									     || applicantinfo.status == 'need_dtl_final' || applicantinfo.status == 'issued'  || applicantinfo.status == 'issue_visa'  }">
									  
									  <div class="form-group">  
										   <label class="col-sm-4 col-xs-12" for="invoice">Total Amount</label>  
										    <div class="col-sm-5 col-xs-10"><form:input type="text" path="" value="${billableTime}" class="form-control" id="invoice"/>  
										 </div> <!-- </div> -->
										 
										 
					  <c:if test="${! empty applicantinfo.paymentinfo.id}">
						  	   <!-- Icon -->
						  <div class="col-sm-2 col-xs-2">
					               <a href="#" class="show_invoice_template" id="popmodal_${id }" data-toggle="modal" data-target="#myModal123"> 
					          			 <img src="<c:url value="/resources/images/view.png"></c:url>" class="img-thumbnail" alt="" width="30" height="30" style="max-width: inherit;">
					       		   </a>
					       </div>
						  <!--  </div> -->
						  
						  </c:if>
	 

						  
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
	   <button type="button" class="btn btn-primary rectborder inv_email" id="" data-id="new1_${id }"> Send Email</button>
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
						  <form:hidden path="paymentinfo.processing_fee"/>
						  
										 
										
										 
										 <c:if test="${applicantinfo.status == 'pending_approval2' || applicantinfo.status == 'need_dtl_final'  || applicantinfo.status == 'issue_visa' 
										 || applicantinfo.status == 'issued'   }">
										 
									  <div class="form-group">  
									   <label class="col-sm-4 col-xs-12" for="payment-receiptno">Payment Receipt Number</label>  
									    <div class="col-sm-5 col-xs-10"><form:input type="text" path="paymentinfo.receipt_no"  class="form-control" id="payment-receiptno"/>   
									  </div> </div>
									  
			
							<%-- 		  <div class="form-group">  
									   <label class="col-sm-4 col-xs-12" for="pay-receipt">Payment Receipt</label>  
									    <div class="col-sm-5 col-xs-10"><form:input type="text" path="paymentinfo.receipt" class="form-control" id="pay-receipt"/>  
									  </div> 
									  
									  
									   	<!-- Icon -->
						  <div class="col-sm-2 col-xs-2">
					              <a href="#" id="pop"> 
					          			 <img src="<c:url value="/resources/images/view.png"></c:url>" class="img-thumbnail" alt="" width="30" height="30" style="max-width: inherit;">
					       		   </a>
					       </div>
						  
						  </div>
						  
						  <div class="modal fade" id="imagemodal" tabindex="-1" role="dialog" aria-labelledby="myModalLabel" aria-hidden="true">
						         <div class="modal-dialog">
						           <div class="modal-content">
						             <div class="modal-header">
						               <button type="button" class="close" data-dismiss="modal"><span aria-hidden="true">&times;</span><span class="sr-only">Close</span></button>              
						             </div>
						             <div class="modal-body">
						               <img src="${pageContext.request.contextPath}/resources/images/${ applicantinfo.paymentinfo.receipt }" id="imagepreview" style="width:100%;height:300px;">
						             </div>
						           
						           </div>
						         </div>
                             </div>
									   --%>
									   
									       <div class="form-group">  
						   <label class="col-sm-4 col-xs-12" for="pay-receipt">Payment Receipt</label>  
						    <div class="col-sm-5 col-xs-10"><form:input type="text" path="paymentinfo.receipt" class="form-control" id="pay-receipt" readonly="true"/>  
						  </div> 
						  
						  <c:set var="name" value="${applicantinfo.paymentinfo.receipt}"></c:set>
						  		<c:set value="${fn:substringAfter(name, '.')}" var="final4"></c:set>
						  		
						  		
					  <c:if test="${! empty applicantinfo.paymentinfo.receipt}">
						  
						  
						  <!-- Icon -->
						  <div class="col-sm-2 col-xs-2">
					             
					              
					                <c:choose>
					            
					                  <c:when test="${final4 == 'doc' || final4 == 'docx'}">
					                     <a href="#" id="pop_docu"> 
					                    
					          	   <img src="<c:url value="/resources/images/download.png"></c:url>" class="img-thumbnail" alt="" width="30" height="30" style="max-width: inherit;">
					                    </a>
					                    </c:when>
					              
					              <c:otherwise>
					               <a href="#" id="pop_v"> 
					              
					          			 <img src="<c:url value="/resources/images/view.png"></c:url>" class="img-thumbnail" alt="" width="30" height="30" style="max-width: inherit;">
					          	  </a>
					          	  </c:otherwise>
					          			  
					          	  </c:choose>
					              
					              
<%-- 					          			 <img src="<c:url value="/resources/images/view.png"></c:url>" class="img-thumbnail" alt="" width="30" height="30" style="max-width: inherit;">
 --%>					       		   
					       </div>
						  </c:if>
						  
						  </div>
						
						  	
					       
					       <div class="modal fade" id="imagemodal_v" tabindex="-1" role="dialog" aria-labelledby="myModalLabel" aria-hidden="true">
						         <div class="modal-dialog" style="width:75%;height:90%;">
						           <div class="modal-content" style="width:100%;height:100%">
						             <div class="modal-header">
						               <button type="button" class="close" data-dismiss="modal"><span aria-hidden="true">&times;</span><span class="sr-only">Close</span></button>              
						             </div>
						             <div class="modal-body" style="height:100%">
<%-- 						               <img src="${pageContext.request.contextPath}/resources/images/${ applicantinfo.paymentinfo.receipt }" id="imagepreview" style="width:100%;height:300px;">
 --%>
                                    <a href="${pageContext.request.contextPath}/resources/images/${applicantinfo.paymentinfo.receipt}" target="_blank">
                                      
                                    <object style="width:100%;height:75%;"  id="imagepreview1" data="/visa/resources/images/${applicantinfo.paymentinfo.receipt}">
                                         </object> 
                                         </a>
                           		<a href="${pageContext.request.contextPath}/resources/images/${applicantinfo.paymentinfo.receipt}"  id="hh" target="_blank">Download</a>
                                         
 						             </div>
						           
						           </div>
						         </div>
                            </div>
                            
                             <div class="modal fade" id="imagemodal_docu" tabindex="-1" role="dialog" aria-labelledby="myModalLabel" aria-hidden="true">
						       
						          <div class="modal-dialog" style="width:75%;height:90%;">
						           <div class="modal-content" style="width:100%;height:100%">
						             <div class="modal-header">
						               <button type="button" class="close" data-dismiss="modal"><span aria-hidden="true">&times;</span><span class="sr-only">Close</span></button>              
						             </div>
						             <div class="modal-body" style="height:100%">
						             
						        <a href="${pageContext.request.contextPath}/resources/images/${applicantinfo.paymentinfo.receipt}" target="_blank">
						             
						          <object style="width:100%;height:75%;"  id="imagepreview1" data="/visa/resources/images/download3.png">
						             </object>
						             </a>
<%-- 						               <img src="${pageContext.request.contextPath}/resources/images/${ applicantinfo.paymentinfo.receipt }" id="imagepreview" style="width:100%;height:300px;">
 --%>						             
 						<a href="${pageContext.request.contextPath}/resources/images/${applicantinfo.paymentinfo.receipt}"  id="hh" target="_blank">Download</a>
 										
 										</div>
						           
						           </div>
						         </div>
                            </div>
                            
                            
								
										</c:if>
										
										</c:if>
										
										
										</c:if>
										
										
						<c:if test="${! empty applicantinfo.visainfo.reason }">
						
                      <div class="form-group lg-inp">  
						    <label class="col-sm-4 col-xs-12" for="resn">Reason From Director</label>  
						    <div class="col-sm-5 col-xs-10"><textarea class="form-control lg-inp" id="resn"  readonly="true">${applicantinfo.visainfo.reason}</textarea>  
						  </div></div> 
						  <br/>
						  <form:hidden path="visainfo.reason" value="${applicantinfo.visainfo.reason }"/>
						
							  </c:if> 
										
										
										
										
										<c:if test="${applicantinfo.status == 'issued' || applicantinfo.status == 'issue_visa'  || 
										applicantinfo.status == 'need_dtl_final'  }">
										
												  
									     <c:set value="${visainfo.fin_director_approval}" var="fapprov"></c:set>
						  <c:if test="${fapprov == 0 }">
						  <c:set value="Approve" var="fapp"></c:set>
						  </c:if>
						   <c:if test="${fapprov == 1 }">
						  <c:set value="Reject" var="fapp"></c:set>
						  </c:if>
						   <c:if test="${fapprov == 2 }">
						  <c:set value="Need Further Details" var="fapp"></c:set>
						  </c:if>
						  
										
										  <div class="form-group">  
										   <label class="col-sm-4 col-xs-12" for="director-approval">Final Director Approval</label>  
										   <div class="col-sm-5 col-xs-10"><form:input class="form-control" path="" value="${fapp}" id="director-approval"/>
											   <%--  <form:option value="0">Approve</form:option>
											    <form:option value="1">Rejected </form:option>
											    <form:option value="2">Need Further Details</form:option>							  
											 </form:select> --%> </div>
										  </div> 
										  
										  </c:if>
					<%-- <c:out value="app${applicantinfo.visainfo.id }"></c:out>
					<c:out value="visa${visainfo.id}"></c:out>
				    <c:out value="app renew${applicantinfo.visainfo.is_renewed }"></c:out>
				  	<c:out value="visa renew${visainfo.is_renewed}"></c:out>
				     --%>
					
					
						  <c:choose>
						  <c:when test="${passport_info.rev_id==1 }">
						    <div class="form-group">  
							<label class="col-sm-4 col-xs-12" for="status">Status</label>  
								<div class="col-sm-5 col-xs-10"><input type="text" value="Re-evidenced" class="form-control" id="invoice1"/>  
								</div> 
							</div>
						  
						  </c:when>
						  
						  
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
						  <c:when test="${visainfo.is_renewed==1}">
						   <div class="form-group">  
							<label class="col-sm-4 col-xs-12" for="status">Status</label>  
								<div class="col-sm-5 col-xs-10"><input type="text" value="Inactive" class="form-control" id="invoice"/>  
								</div> 
							</div>
						  </c:when>
						  <c:otherwise>
						   <div class="form-group">  
							<label class="col-sm-4 col-xs-12" for="status">Status</label>  
								<div class="col-sm-5 col-xs-10"><input type="text" value="${yourNewMap[applicantinfo.status]}" class="form-control" id="invoice"/>  
								</div> 
							</div>
						  
						  </c:otherwise>
						  </c:choose>
						   
						  
						 
									
									
									       
                           <!-- UPLOAD POP UP STARTS-->
                           
                              
                               <c:if test="${!empty documents }">
						  	<c:forEach items="${documents}" var="document" varStatus="loop">
						  		<%-- ${document.doc_type }  ${document.file_name }  --%>
						  		
						  		
						  		<c:set var="name" value="${document.file_name}"></c:set>
						  		<c:set value="${fn:substringAfter(name, '.')}" var="final2"></c:set>
						  		
						  		
						  		<div class="form-group" id="hide_${document.id}">  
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
<%-- 					     			 <img src="<c:url value="/resources/images/delete_icon.png" ></c:url>" class="img-thumbnail dialog_delete"  id="${document.id}"  alt="" width="30" height="30" style="max-width: inherit;">
 --%>					       		      <%-- <c:out value="${document.id }"></c:out> --%>    <!-- doc_delete -->
					       		   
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
						  
						  
						<!--   UPLOAD POP UP ENDS -->

									
										 
										 
						   <div class="form-group lg-inp">  
						    <label class="col-sm-4 col-xs-12" for="">Remarks</label>  
						   <div class="col-sm-5 col-xs-10"> <form:textarea class="form-control lg-inp"  path="remarks" id="remarks"/>
						  </div> </div>
						  
						    
						   <div class="form-group lg-inp">  
						<label class="col-sm-4 col-xs-12" for="">Last Updated Details</label> 
						    <div class="col-sm-5 col-xs-10"><form:textarea class="form-control lg-inp" id="remarks"  path="remark_details"></form:textarea>  
						  </div></div> 
						  
		 
		                  <form:hidden path="" value="${search_value}" id="in"/> <%-- ${applicantinfo.passport_info.passport_num} --%>
				         <form:hidden path="" value="${visaid}" id="search_visaid"/>
                         <form:hidden path="" value="${passid}" id="search_passid"/>
		                
		                
		 
						<div class="form-group text-center">
						
						<c:if test="${applicantinfo.status=='issued' }">
						 <button type="button" data-target="#letter_append_15" data-toggle="modal"  class="btn btn-primary rectborder  final_issue_button" id="popmodal_${applicantinfo.id }">Print</button>    
						 <button type="button" data-target="#letter_append_15" data-toggle="modal"  class="btn btn-primary rectborder final_issue_button" id="popmodal_${applicantinfo.id }">Send Via Email</button>    
							</c:if>
<%-- 							<a href="${pageContext.request.contextPath}/visa/listapplications" class="btn btn-primary rectborder" role="button"> Cancel </a>
 --%>							  
 						 <button type="button" class="btn btn-primary rectborder final_issue_button" id="search_back">Cancel</button>    
 
                                         
							 <!--  <button type="button" class="btn btn-primary" data-toggle="modal" data-target="#myModal">Open Modal</button> -->    			    
						    </div>
						   </div>
						   
						   </form:form>
							
						</div>		
			    </div> 
			    
			    </div> 
			    

   
            </div>
        </div>
      
    </tiles:putAttribute>
    </tiles:insertDefinition>