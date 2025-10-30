<%@ taglib uri="http://www.springframework.org/tags/form" prefix="form" %>
<%@ taglib uri="http://www.springframework.org/tags" prefix="spring" %> 
<%@ taglib uri="http://tiles.apache.org/tags-tiles" prefix="tiles" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri = "http://java.sun.com/jsp/jstl/functions" prefix = "fn" %>
 <%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
 

<tiles:insertDefinition name="innerTemplate">
    <tiles:putAttribute name="body">
    
    
 <!--main body part starts-->
      <div class="container">  	
        <div class="maindiv">    
		    <div class="panel panel-default panel-style">  
		      
		      <div class="panel-body">
		    
			    <div class="tbll">
					<h1>VISA  - VISA ISSUE</h1>  
					<br/><br/>
					
					    <form:form action="${pageContext.request.contextPath}/visa/checkavailability/directorapproval/${id}/${status}/preview" commandName="applicantinfo">  
					    <div class="form-class-nw" >
						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="passportno">Passport Number</label> 
						   
						    <div class="col-sm-5 col-xs-10"><form:input type="text" class="form-control" path="passport_info.passport_num" id="passportno" readonly="true"/>  
						  </div> </div>
						  
						  
						  <form:hidden path="passport_info.rev_id"  id="revid"/>
				          <form:hidden path="passport_info.app_id"/>
				          <form:hidden path="passport_info.country_name"/>
				          <form:hidden path="passport_info.id"/>
						  <form:hidden path="visainfo.id"/>
						  <form:hidden path="passport_info.previous_passid"/>
						  <form:hidden path="paymentinfo.id"/>
					      <form:hidden path="paymentinfo.is_invoiced"/>
					      <form:hidden path="paymentinfo.invoice_no"/>
					      
						  
						      <div class="form-group text-center">
							  <button type="button" class="btn btn-link" id="view-hist" data-toggle="collapse" data-target="#demo1">View History</button>							
							  <button type="button" class="btn btn-link" data-toggle="collapse"  id="pass-details" data-target="#demo2">Passport Details</button>   
						    </div>
                          
                           <div class="collapse" id="demo1" >
						    <fieldset class="fieldsetstyle field-custom" >
								<legend class="lagendstyle leg-custom">Previous History</legend>
			                   
			                    <table class="table table-bordered table-responsive table-condensed" id="results">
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
                            </div>
							
								
				
							<div class="collapse" id="demo2">
                             <fieldset class="fieldsetstyle field-custom">
								<legend class="lagendstyle leg-custom">Passports</legend>
			                    <table class="table table-bordered table-responsive table-condensed" id="results1">
			                   
								  <thead>
								    <tr>      
								      <th class="c-black">Passport No.</th>
                                      <th class="c-black ndisplay">Nationality</th>
								      <th class="c-black">Sur Name.</th>
								      <th class="c-black">First Name.</th>
								    	     
								    </tr>
								  </thead>
								
								</table>
                            </fieldset>
                            </div>
						  
						  

						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="sname">Surname</label>  
						    <div class="col-sm-5 col-xs-10"><form:input type="text" path="passport_info.sur_name" class="form-control" id="sname" readonly="true"/>  
						  </div></div> 
						  
						  
                          
						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="fname">First Name</label>  
						    <div class="col-sm-5 col-xs-10"><form:input type="text" path="passport_info.first_name" class="form-control" id="fname" readonly="true"/></div></div>  
						    

						    <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="mname">Middle Name</label>  
						    <div class="col-sm-5 col-xs-10"><form:input type="text" path="passport_info.middle_name" class="form-control" id="mname" readonly="true"/></div>
						  </div> 
						  						 

						  <div class="form-group lg-inp">  
						    <label class="col-sm-4 col-xs-12" for="addr">Address</label>  
						    <div class="col-sm-5 col-xs-10"><form:textarea class="form-control lg-inp" path="passport_info.address" id="addr" readonly="true"/> 
						  </div> </div>
						  <br/>

                          <form:hidden path="create_date"/>

						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="phno">Phone Number</label>  
						    <div class="col-sm-5 col-xs-10"><form:input type="text" path="phone" class="form-control" id="phno" readonly="true"/>   
						  </div> </div>
						  

						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="emailid">Email ID</label>   
						   <div class="col-sm-5 col-xs-10"> <form:input type="email" path="email" class="form-control" id="email_id" readonly="true"/> 
						  </div> </div>
						  

						 <%--  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="gendr">Gender</label>  
						     <div class="col-sm-5 col-xs-10"><form:select class="form-control" path="passport_info.gender" id="gendr">
							     <form:option value="Male">Male</form:option>
							    <form:option value="Female">Female</form:option>
							     <form:option value="Others">Others</form:option>								  
							 </form:select></div>
						  </div> 
						   --%>
						   
						      
						   <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="phno">Gender</label>  
						    <div class="col-sm-5 col-xs-10"><form:input type="text" class="form-control" id="gendr" path="passport_info.gender" readonly="true"/>  
						  </div></div> 
						  
						  <div class="form-group">
                            <label class="col-sm-4 col-xs-12" for="dob">Date of Birth</label>
                            <div class="col-sm-5 col-xs-10"><div class='date' id='datetimepicker1'>
                               <form:input type='text' class="form-control " path="passport_info.dob" id="" readonly="true" />

                            </div></div>
                          </div>   
						   

						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="nationality">Nationality</label>  
						    <div class="col-sm-5 col-xs-10"><form:input type="text" path="passport_info.nationality" class="form-control" id="nationality" readonly="true"/>  
						  </div> </div>
						  

                             <div class="form-group">
                            <label class="col-sm-4 col-xs-12" for="dob">Passport Issued Date</label>
                            <div class="col-sm-5 col-xs-10"><div class='date' id='datetimepicker1'>
                               <form:input type='text' class="form-control" path="passport_info.passport_issueddate" id="pass_issue" readonly="true" />

                            </div></div>
                          </div>
					
					
					   <div class="form-group">
                            <label class="col-sm-4 col-xs-12" for="dob">Passport Expiry Date</label>
                            <div class="col-sm-5 col-xs-10"><div class='date' id='datetimepicker1'>
                               <form:input type='text' class="form-control" path="passport_info.passport_expirydate" id="pass_expiry" readonly="true" />

                            </div></div>
                          </div>
						  

							
							<div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="visa-type">Visa Type</label>   
						     <div class="col-sm-5 col-xs-10"><form:input type="text" path="visainfo.visa_type"  value="" class="form-control " id="visa-type" readonly="true" /></div>  
						  </div> 
						  
<%-- 						  <form:hidden path="visainfo.visa_type"/>
 --%>						  
						  
						  

						   
						     <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="categry">Category</label>  
						    <div class="col-sm-5 col-xs-10"><form:input type="text" path="" value="${category}" class="form-control" id="categry" readonly="true"/>  
						  </div> </div>
						  
						   <form:hidden path="visainfo.category"/>
						   
						   

						  

						 	<div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="visa-type">Classification</label>   
						     <div class="col-sm-5 col-xs-10"><form:input type="text" path="visainfo.classification"  value="" class="form-control" id="visa-type" readonly="true" /></div>  
						  </div> 
						  
 
						  
						   
				

						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="arrival-calnd-date">Arrival</label>  
						   <!--  <input type="text" class="form-control" id="arrival-calnd-date">   -->
						    <div class="col-sm-5 col-xs-10"><div class='date' id='datetimepicker1'>
			                   <form:input type='text' path="arrival_date" class="form-control" readonly="true" id="arr_date"/>
			                   <!--  <span class="input-group-addon"><span class="glyphicon glyphicon-calendar"></span>
			                    </span> -->
		                    </div></div>
						  </div> 
						  
						     
						     			 <c:set value="${applicantinfo.visainfo.duration}" var="dur"></c:set>
						 <c:choose>
						 <c:when test="${dur == 1}">
							
							
						 <div class="form-group" id="dur_one">  
						 <label class="col-sm-4 col-xs-12" for="duratn1">Duration</label>  
						 <div class="col-sm-5 col-xs-10">
						 <form:input type="text" class="form-control " id="duratn_one" path="" value="${dur} Month" readonly="true"/>  
						 </div>
						 </div> 
							
						</c:when>
							
						<c:when test="${dur>12  && type == 0}">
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
						
						<c:when test="${dur>12 && type == 1}">
					
							
						 <div class="form-group" id="dur_one">  
						 <label class="col-sm-4 col-xs-12" for="duratn1">Duration</label>  
						 <div class="col-sm-5 col-xs-10">
						 <form:input type="text" class="form-control" readonly="true" id="" path="" value="${dur} Months" />  
						 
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
						
						
				
						  
						 <form:hidden path="visainfo.duration" id="du"/>
						  <form:hidden path="visainfo.duration_type"/>
						  <form:hidden path="visainfo.months"/>
						  <form:hidden path="visainfo.director_id"/>
						  
						  <c:if test="${! empty applicantinfo.arrival_date}">

						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="Departure-calnd-date">Visa Expiry Date</label>  
						    <!-- <input type="text" class="form-control" id="Departure-calnd-date"> --> 
						    <div class="col-sm-5 col-xs-10"><div class='date' id='datetimepicker1'>
			                     <form:input type='text' path="departure_date" class="form-control datepicker_exp expiry_date_class" readonly="true" id="dep-exp-date"/>
			                   <!--  <span class="input-group-addon"><span class="glyphicon glyphicon-calendar"></span>
			                    </span> -->
		                    </div> </div>
						  </div> 
						   <form:hidden path="" id="visa-exp-date"/>
						  
						  </c:if>

						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="visa-rq-received">Visa Request Received</label>  
						    <!-- <input type="text" class="form-control" id="visa-rq-received"> -->  
						    <div class="col-sm-5 col-xs-10"><div class='date' id='datetimepicker1'>
			                   <form:input type='text' path="visainfo.request_date" class="form-control" readonly="true"  />
			                    <!-- <span class="input-group-addon"><span class="glyphicon glyphicon-calendar"></span>
			                    </span> -->
		                    </div></div>
						  </div> 
						  

						  <div class="form-group">  
						   <label class="col-sm-4 col-xs-12" for="visa-no">Visa Number</label>   <%-- value="NRU320531" --%>
						    <div class="col-sm-5 col-xs-10"><form:input type='text' path="visainfo.visa_number" class="form-control" id="visa_number_id" readonly="true"/> 
						  </div> </div>
						  
                            <%--  <div id="date_issue">
                             <form:hidden path="visainfo.issued_date" id="date_issue"/>
                             </div>
 --%>


                              <div class="form-group">  
                              <label class="col-sm-4 col-xs-12" for="date-visa-issued">Date Visa Issued</label>  						   
						    <div class="col-sm-5 col-xs-10"><div class='date' id='datetimepicker6'>
			                    <form:input type='text' class="form-control datepicker_exp " path="visainfo.issued_date" id="date-visa-issued"  readonly="true"/>
			                    <!-- <span class="input-group-addon"><span class="glyphicon glyphicon-calendar"></span>
			                    </span> -->
		                    </div> </div>
						  </div>
						 
						  <c:if test="${empty applicantinfo.arrival_date && empty applicantinfo.departure_date}">
						 <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="visa-exp-date">Visa Expiry Date</label>  					
						    <div class="col-sm-5 col-xs-10"><div class='date' id='datetimepicker7'>
			                    <form:input type='text' path="" class="form-control datepicker_exp expiry_date_class" id="visa-exp-date" readonly="true"/>
			                    <!-- <span class="input-group-addon"><span class="glyphicon glyphicon-calendar"></span>
			                    </span> -->
		                    </div> </div>
						  </div> 
						  <form:hidden path="departure_date" id="dep-exp-date"/>
						  </c:if>
						  
						  <c:if test="${empty applicantinfo.arrival_date && !empty applicantinfo.departure_date}">
						 						  
						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="visa-exp-date">Visa Expiry Date</label>  					
						    <div class="col-sm-5 col-xs-10"><div class='date' id='datetimepicker7'>
			                    <form:input type='text' path="departure_date" class="form-control datepicker_exp expiry_date_class" id="visa-expiry-date" readonly="true"/>
			                    <!-- <span class="input-group-addon"><span class="glyphicon glyphicon-calendar"></span>
			                    </span> -->
		                    </div> </div>
						  </div>
						   <%-- <form:hidden path="" id="visa-expiry-date"/> --%>
						  </c:if>
						  
						  
 							
						 <%--  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="visa-rq-received">Visa Request Received</label>  
						    <!-- <input type="text" class="form-control" id="visa-rq-received"> -->  
						    <div class="col-sm-5 col-xs-10"><div class='date' id='datetimepicker1'>
			                   <form:input type='text' path="visainfo.request_date" class="form-control " readonly="true" />
			                    <!-- <span class="input-group-addon"><span class="glyphicon glyphicon-calendar"></span>
			                    </span> -->
		                    </div></div>
						  </div> 
						  
                       
						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="visa-rq-received">Visa Request Received</label>  
						    <!-- <input type="text" class="form-control" id="visa-rq-received"> -->  
						    <div class="col-sm-5 col-xs-10"><div class='date' id='datetimepicker1'>
			                   <form:input type='text' path="visainfo.request_date" class="form-control " readonly="true" />
			                    <!-- <span class="input-group-addon"><span class="glyphicon glyphicon-calendar"></span>
			                    </span> -->
		                    </div></div>
						  </div>  --%>
						  
                        <%--    <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="nationality">Client/Dept./Sponsor Name</label>  
						    <div class="col-sm-5 col-xs-10">
						    	<div class="col-sm-6 col-xs-8 nation_name">
   									 <form:input type="text" class="form-control" id="sponsor_name" path="sponsor_name" readonly="true" />
                                  </div>
						    </div>    --%>
 
 
						  
						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="nationality">Client/Dept./Sponsor Name</label>  
						    <div class="col-sm-5 col-xs-10">
						    	<!-- <div class="col-sm-6 col-xs-8 nation_name"> -->
   									 <form:input type="text" class="form-control" id="client-dept-sponsr" path="sponsor_name" readonly="true" />
                                 <!--  </div> -->
						    </div>   
						   	
						  </div>
						  <c:if test="${applicantinfo.sponsor_name=='Other' }">
						  <div class="form-group " id="" style="" >  
						    <label class="col-sm-4 col-xs-12" for=""></label>  
						    <div class="col-sm-5 col-xs-10"><form:input type="text" class="form-control" id="sponsor_other" path="sponsor_other" readonly="true"  />
						  </div></div> 
 						</c:if>
						   
 
						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="officer-name">Issued Officer Name</label>  
						    <div class="col-sm-5 col-xs-10"><form:input type="text" id="issued_officer"  value="${username}" path="officer_name" class="form-control" readonly="true" />  
						  </div> </div>  
						
						
						   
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
						   <div class="col-sm-5 col-xs-10"> <form:input type="text" path="" value="${y}" class="form-control " readonly="true"  id="eligible-visa"/>  
						  </div> </div>
						
						
						 <form:hidden path="is_eligible"/>
						 <form:hidden path="paymentinfo.is_special_fee"/>
						  <form:hidden path="paymentinfo.special_fee"/>
						   
						  <c:choose>
							<c:when test="${applicantinfo.paymentinfo.is_special_fee == true }">
								<c:set var="billableTime"><fmt:formatNumber type="number" minFractionDigits="2" maxFractionDigits="2" value="${applicantinfo.paymentinfo.special_fee}" /></c:set>
							</c:when>
							<c:otherwise>
								<c:set var="billableTime"><fmt:formatNumber type="number" minFractionDigits="2" maxFractionDigits="2" value="${applicantinfo.paymentinfo.total_amount + applicantinfo.paymentinfo.processing_fee}" /></c:set>
							</c:otherwise>
						</c:choose>
					 <%-- <c:set var="billableTime"><fmt:formatNumber type="number" minFractionDigits="2" maxFractionDigits="2" value="${applicantinfo.paymentinfo.total_amount + applicantinfo.paymentinfo.processing_fee}" /></c:set> --%>
						   
						  <c:set value="${applicantinfo.paymentinfo.total_amount + applicantinfo.paymentinfo.processing_fee}" var="fee">
						  </c:set>
						  <form:hidden path="paymentinfo.total_amount"/>
						  
						  
						  
<%-- 		                   <c:if test="${applicantinfo.visainfo.fee_waiver==0}">
 --%>		               	   
		               	   <c:if test="${applicantinfo.visainfo.fee_waiver==0 && applicantinfo.paymentinfo.is_invoiced==1}">
		                   
                           <div class="form-group">  
						   <label class="col-sm-4 col-xs-12" for="invoice">Total Amount</label>  
						    <div class="col-sm-5 col-xs-10"><form:input type="text" path="" value="${billableTime}" class="form-control" id="invoice" readonly="true"/>  
						  </div> <!-- </div> -->
						  
<%--                        <c:if test="${applicantinfo.paymentinfo.total_amount != 0 }">    
 --%>                       
                        <c:if test="${applicantinfo.paymentinfo.total_amount != 0 || applicantinfo.paymentinfo.special_fee!=0 && applicantinfo.paymentinfo.is_invoiced !=0 }">
                       
                             <!-- Icon -->
						  <div class="col-sm-2 col-xs-2">
					             <a href="#" class="show_invoice_template" id="popmodal_${id }" data-toggle="modal" data-target="#myModal123"> 
					          			 <img src="<c:url value="/resources/images/view.png"></c:url>" class="img-thumbnail"  alt="" width="30" height="30" style="max-width: inherit;" >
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
                           
                           
                           <div class="form-group">  
						   <label class="col-sm-4 col-xs-12" for="payment-receiptno">Payment Receipt Number</label>  
						    <div class="col-sm-5 col-xs-10"><form:input type="text" path="paymentinfo.receipt_no"  class="form-control" id="payment-receiptno" readonly="true"/>   
						  </div> </div>
						  

						<%--   <div class="form-group">  
						   <label class="col-sm-4 col-xs-12" for="pay-receipt">Payment Receipt</label>  
						    <div class="col-sm-5 col-xs-10"><form:input type="text" path="paymentinfo.receipt" class="form-control" id="pay-receipt" readonly="true"/>  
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
                             </div> --%>
                             
                                 <div class="form-group">  
						   <label class="col-sm-4 col-xs-12" for="pay-receipt">Payment Receipt</label>  
						    <div class="col-sm-5 col-xs-10"><form:input type="text" path="paymentinfo.receipt" class="form-control" id="pay-receipt" readonly="true"/>  
						  </div> 
						  
						  <c:set var="name" value="${applicantinfo.paymentinfo.receipt}"></c:set>
						  		<c:set value="${fn:substringAfter(name, '.')}" var="final4"></c:set>
						  		
						  <c:if test="${!empty applicantinfo.paymentinfo.receipt }">		
						  
						  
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
 --%>						             </div>
						           
						           </div>
						         </div>
                            </div>
                            
                             
                             
						  
				</c:if>
				
				
				       <c:if test="${applicantinfo.visainfo.director_approval==0}">
				       <c:set value="Approve" var="Idir"></c:set>
				       </c:if>
				                
				       <c:if test="${applicantinfo.visainfo.director_approval==1}">
				       <c:set value="Reject" var="Idir"></c:set>
				       </c:if>
				     <c:if test="${applicantinfo.visainfo.fee_waiver == 0}">             
				        <div class="form-group">  
						   <label class="col-sm-4 col-xs-12" for="director-approval">Initial Director Approval</label>  
						    <div class="col-sm-5 col-xs-10"><form:input type="text" path="" value="${Idir}"  class="form-control" id="director-approval" readonly="true"/>   
						  </div> </div>
				</c:if>
                            
                         <%--   <div class="form-group">  
						   <label class="col-sm-4 col-xs-12" for="director-approval">Initial Director Approval</label>  
						   <div class="col-sm-5 col-xs-10"><form:select class="form-control" path="visainfo.director_approval" id="director-approval" >
							    <form:option value="0">Approve</form:option>
							    <form:option value="1"> Reject</form:option>							  
							 </form:select> </div>
						  </div> 
						   </c:if> --%>
						   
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
					              <a href="#" id="pop_${loop.index }" class="pop_class"> 
					               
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
						   
						  
						<%--    <div class="form-group ">  
						   <label class="col-sm-4 col-xs-12" for="director-approval">Final Director Approval</label>  
						   <div class="col-sm-5 col-xs-10"><form:select class="form-control" path="visainfo.fin_director_approval" id="director-approval">
							    <form:option value="1">Reject</form:option>
							    <form:option value="0">Approve</form:option>							  
							 </form:select> </div>
						  </div> 
						  			 --%>
						  			 
						  			 
						<c:if test="${applicantinfo.visainfo.fin_director_approval==0}">
				       <c:set value="Approve" var="Idir"></c:set>
				       </c:if>
				                
				        <c:if test="${applicantinfo.visainfo.fin_director_approval==1}">
				       <c:set value="Reject" var="Idir"></c:set>
				       </c:if>
				                  
				                    <div class="form-group">  
						   <label class="col-sm-4 col-xs-12" for="director-approval">Final Director Approval</label>  
						    <div class="col-sm-5 col-xs-10"><form:input type="text" path="" value="${Idir}"  class="form-control" id="director-approval" readonly="true"/>   
						  </div> </div>
                            
						  		<form:hidden path="visainfo.fin_director_approval"/>	 
						  		
					<c:if test="${!empty applicantinfo.visainfo.reason}">
                      <div class="form-group lg-inp">  
						    <label class="col-sm-4 col-xs-12" for="resn">Reason From Director</label>  
						    <div class="col-sm-5 col-xs-10"><textarea class="form-control lg-inp" id="resn" readonly="true">${applicantinfo.visainfo.reason}</textarea>  
						  </div></div> 
						  <br/>
						 <%--  <form:hidden path="visainfo.reason" value="${applicantinfo.visainfo.reason}"/> --%>
					</c:if>	
						  		
						  		
						 
						   <div class="form-group lg-inp">  
						    <label class="col-sm-4 col-xs-12" for="">Remarks</label>  
						   <div class="col-sm-5 col-xs-10"> <form:textarea class="form-control lg-inp" path="remarks" id="remarks" readonly="true"/>
						  </div> </div>
						  
						  
						  	  
						   <div class="form-group lg-inp">  
						<label class="col-sm-4 col-xs-12" for="">Last Updated Details</label> 
						    <div class="col-sm-5 col-xs-10"><form:textarea class="form-control lg-inp" id="remarks" path="remark_details" readonly="true"></form:textarea>  
						  </div></div> 
						  
<%-- 			        <form:hidden path="remark_details" value="Officer:${username1} Date:${date}"/>
 --%>						
						
						  </div>
						  
						  			      <!-- Modal -->
  <div class="modal fade letter_append_final" id="myModal" role="dialog">
    <div class="modal-dialog" style="width:1000px;">
    
      <!-- Modal content-->
      <div class="modal-content" >
        <div class="modal-header">
          <button type="button" class="close" data-dismiss="modal">&times;</button>
          <h4 class="modal-title"> </h4>
        </div>
        <div class="modal-body">

             <div class="panel panel-default " style="margin-top: 0px;">  
		      
		      <div class="panel-body visa_letter_append">  
		    
			<%--     <div >
					<h1>VISA DETAILS</h1>  
					<br/><br/>
					
					    <form:form commandName="applicantinfo">  
					    <div class="form-class-nw" >
					    
					     <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="passportno">Visa Number</label>  
						    <div class="col-sm-5 col-xs-10"><form:input type="text" path=""   class="form-control preview-style" id="pop_visa_number_id" disabled="disabled" style="width:280px" /> </div> 
						  </div> 

					     <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="emailid">Email ID<span class="required"> </span></label>   
						    <div class="col-sm-5 col-xs-10"><form:input type="email"  path="" class="form-control preview-style" id="pop_email_id" disabled="disabled" style="width:280px"/> </div> 
						  </div> 
						  
						  
						  
						  
						
						 
						  <div class="form-group">  
						 
						    <label class="col-sm-4 col-xs-12" for="issued-date">Issued Date</label>  
						   
						    <div class='form-group' id=''>
			                    <div class="col-sm-5 col-xs-10"><form:input type='text' path="visainfo.issued_date" value="" class="form-control  preview-style" id="pop_issued-officer" /></div>
			                   
		                    </div>  
		                    </div>
		                    
		                    <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="issued-date">Issued Officer</label>  
		                    
		                    <div class='form-group' id=''>
			                    <div class="col-sm-5 col-xs-10"><form:input type='text'  path="visainfo.issued_officer" value="${username}" class="form-control  preview-style"  readonly="true" style="width:280px"/></div>
			                 <!--   id="issued_officer_p" -->
		                    </div> 
						  </div> 
						  
						  
						 						  
						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="issued-date">Expiry Date </label>  
		                    
		                    <div class='form-group' id=''>
			                    <div class="col-sm-5 col-xs-10"><form:input type='text' path="visainfo.expiry_date" value="" class="form-control  preview-style" id="visa-exp-date_p" /></div>
			                   
		                    </div> 
						  </div> 
						 
						  
						  <!-- <div id="div1"></div> -->

					
						    <div class="form-group text-center">
								<button type="submit" id="print" class="btn btn-primary rectborder">  Save & Print  </button> <!-- Print -->
								<button type="submit" id="email" class="btn btn-primary rectborder"> Send Via Email </button><!--  Email -->
								<button type="submit" class="btn btn-primary rectborder"> Submit </button> <!-- Issued -->
								<button  class="btn btn-primary rectborder" id="cancelp"> Cancel </button> 
							</div>  								 							
						    </div>
						  
						</form:form>
						</div>
						
								 --%>
								 
								 
								 
						
						
							</div>
							<div id="editor"></div>
							
							  <div class="form-group text-center">
								<button type="submit" id="print_pdf"  class="btn btn-primary rectborder print_class_issue">  Print  </button> <!-- Print -->
								<button type="button" id="email" data-id=${id }  class="btn btn-primary rectborder send_email email_class_issue"> Send Via Email </button><!--  Email -->
								<button type="submit" id="submit_visaLetter_pop" data-id="${id}" class="btn btn-primary rectborder"> Submit </button> <!-- Issued -->
								<button  class="btn btn-primary rectborder" id="cancelp"> Close </button> 
						
							  		
			    </div>
			    
			     
            </div>
        </div>
        <div class="modal-footer">
          <!-- <button type="button" class="btn btn-default" data-dismiss="modal">Close</button> -->
        </div>
      </div>
      
    </div>
  </div>
						  
						  						 
						<div class="form-group text-center">
							 <button type="button" id="issue_${id}" class="btn btn-primary rectborder final_issue_button" data-toggle="modal" data-target="#myModal"> Issue </button>
							  <button  class="btn btn-primary rectborder" id="cancel">Cancel</button>   
							 <!--  <button type="button" class="btn btn-primary" data-toggle="modal" data-target="#myModal">Open Modal</button> -->    			    
						    </div>
						  
						   
						   </form:form>
							
						</div>		
			    </div> 
			    
			    </div> 
			    

   
            </div>
        </div>
      
    </tiles:putAttribute>
    </tiles:insertDefinition>