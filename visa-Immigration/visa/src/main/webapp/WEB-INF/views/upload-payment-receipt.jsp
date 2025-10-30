<%@ taglib uri="http://www.springframework.org/tags/form" prefix="form" %>
<%@ taglib uri="http://www.springframework.org/tags" prefix="spring" %> 
<%@ taglib uri="http://tiles.apache.org/tags-tiles" prefix="tiles" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8"/> 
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
					<h1>VISA UPLOAD PAYMENT RECEIPT</h1>  
					<br/><br/>
					
					    <form:form action="${pageContext.request.contextPath}/visa/checkavailability/directorapproval/${id}/${status}" method="post"  commandName="applicantinfo" id="fileForm" enctype="multipart/form-data">  
					    <div class="form-class-nw" >
						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="passportno">Passport Number</label>  
						    <div class="col-sm-5 col-xs-10"><form:input type="text" path="passport_info.passport_num" class="form-control" id="passportno" readonly="true"/>  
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

                               

                            <%--   
 --%>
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
						  
                          
                               <form:hidden path="create_date"/>
                          
                          
						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="fname">First Name</label>  
						    <div class="col-sm-5 col-xs-10"><form:input type="text" path="passport_info.first_name" class="form-control" id="fname" readonly="true"/></div> </div> 
						     

						    <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="mname">Middle Name</label>  
						    <div class="col-sm-5 col-xs-10"><form:input type="text" path="passport_info.middle_name" class="form-control" id="mname" readonly="true"/>  
						  </div> </div>
						  

						  <div class="form-group lg-inp">  
						    <label class="col-sm-4 col-xs-12" for="addr">Address</label>  
						    <div class="col-sm-5 col-xs-10"><form:textarea class="form-control lg-inp" path="passport_info.address" id="addr" readonly="true"></form:textarea>
						  </div> </div>
						  <br/>

						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="phno">Phone Number</label>  
						    <div class="col-sm-5 col-xs-10"><form:input type="text" path="phone" class="form-control" id="phno" readonly="true"/>  
						  </div> </div>
						  

						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="emailid">Email ID</label>   
						    <div class="col-sm-5 col-xs-10"><form:input type="email" path="email" class="form-control" id="emailid" readonly="true"/>  
						  </div> </div>
						  
						   
						     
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
						  
						  
						  

						 <%--  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="categry">Category</label>  
						    <div class="col-sm-5 col-xs-10"><form:select class="form-control" path="visainfo.category" id="categry">
							    <form:option value="Single">Single</form:option>
							    <form:option value="Multiple">Multiple</form:option>
							    <form:option value="Others">Others</form:option>							  
							 </form:select> </div> 
						  </div>  --%>
						  
						   <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="categry">Category</label>  
						     <div class="col-sm-5 col-xs-10"><form:input type="text" path="" value="${category}" class="form-control" id="categry" readonly="true"/></div>  
						  </div>
						  
						  
						  <form:hidden path="visainfo.category"/>
						  
						  
						  	<div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="visa-type">Classification</label>   
						     <div class="col-sm-5 col-xs-10"><form:input type="text" path="visainfo.classification"  value="" class="form-control" id="visa-type" readonly="true" /></div>  
						  </div> 
						  
						  
						  
						  
						  
						    <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="arrival-calnd-date">Arrival</label>  
						   <!--  <input type="text" class="form-control" id="arrival-calnd-date">   -->
						    <div class="col-sm-5 col-xs-10"><div class='date' id='datetimepicker1' >
						   
			                    <form:input type='text' path="arrival_date" class="form-control" readonly="true" />
			                    <!-- <span class="input-group-addon"><span class="glyphicon glyphicon-calendar"></span>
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
							
						<c:when test="${dur>12 && type == 0}">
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
						
						
				
						  
						 <form:hidden path="visainfo.duration"/>
						  <form:hidden path="visainfo.duration_type"/>
						  <form:hidden path="visainfo.months"/>
 								<form:hidden path="visainfo.director_id"/>

						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="Departure-calnd-date">Expiry Date</label>  
						    <!-- <input type="text" class="form-control" id="Departure-calnd-date"> --> 
						   <div class="col-sm-5 col-xs-10"> <div class='date' id='datetimepicker1'>
			                    <form:input type='text' path="departure_date" class="form-control" readonly="true"/>
			                    <!-- <span class="input-group-addon"><span class="glyphicon glyphicon-calendar"></span>
			                    </span> -->
		                    </div> </div>
						  </div> 
						  

						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="visa-rq-received">Visa Request Received</label>  
						    <!-- <input type="text" class="form-control" id="visa-rq-received"> -->  
						    <div class="col-sm-5 col-xs-10"><div class='date' id='datetimepicker1'>
			                    <form:input type='text' path="visainfo.request_date" class="form-control"  readonly="true"/>
			                   <!--  <span class="input-group-addon"><span class="glyphicon glyphicon-calendar"></span>
			                    </span> -->
		                    </div></div>
						  </div> 
						  

					   <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="nationality">Client/Dept./Sponsor Name</label>  
						    <div class="col-sm-5 col-xs-10">
						    	<!-- <div class="col-sm-6 col-xs-8 nation_name"> -->
   									 <form:input type="text" class="form-control" id="sponsor_name" path="sponsor_name" readonly="true" />
                                 <!--  </div> -->
						    </div>   
						   	
						  </div>
						  <c:if test="${applicantinfo.sponsor_name=='Other' }">
						  <div class="form-group " id="" style="" >  
						    <label class="col-sm-4 col-xs-12" for=""></label>  
						    <div class="col-sm-5 col-xs-10"><form:input type="text" class="form-control" id="sponsor_other" path="sponsor_other" readonly="true"  />
						  </div></div> 
 						</c:if>
					
					
						   
						<%--     <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="nationality">Client/Dept./Sponsor Name</label>  
						    <div class="col-sm-5 col-xs-10">
						    	<div class="col-sm-6 col-xs-8 nation_name">
   									 <form:input type="text" class="form-control" id="sponsor_name" path="sponsor_name" readonly="true" />
						    	
                                             
                                  </div>
                                  
                                  <c:if test="${applicantinfo.sponsor_name=='Other' }">
						    	<div class="col-sm-6 col-xs-4" id="spp">
						             <form:input type="text" class="form-control" id="sponsor_other" path="sponsor_other" readonly="true"  />
						    	</div>
						    	</c:if>
						    </div>    <!-- onblur="this.value=removeSpaces(this.value)" -->
						   	
						  </div>
						  
						    --%>
						   
						   
						   

					<%-- 	<c:out value="${rolename}"></c:out> --%>

                    <%--     <c:if test="${rolename=='director'}">

						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="officer-name">Officer Name</label>  
						   <div class="col-sm-5 col-xs-10"><form:select path="officer_name"  class="form-control">
						   
						      <form:option style="color:red"  value="${applicantinfo.officer_name}" /> 
						    <c:if test="${!empty username }">
				 
				            <c:forEach items="${username}" var="username" varStatus="loop">	
				 	      
				 	 
				 	     
                           <form:option value="${username.name}" id="${loop.index }" />
                           
                           </c:forEach>
                            </c:if>
                            </form:select> <form:input type="text" value="${username}" path="officer_name" class="form-control " readonly="true"  id="officer-name" />  
						  </div> </div>
						  
						  </c:if> --%>
						  
						 <%--  <c:if test="${rolename!='director'}">
						   --%>
						    <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="officer-name">Officer Name</label>  
						   <div class="col-sm-5 col-xs-10"><form:input type="text" value="" path="officer_name" class="form-control " readonly="true"  id="officer-name" /> <%-- <form:input type="text" value="${username}" path="officer_name" class="form-control " readonly="true"  id="officer-name" />   --%>
						  </div> </div> <%-- ${username1} --%>
						  
						  
						<%--   </c:if> --%>
						  
						  
						  
						 <%--  
						  <div class="form-group">  
						   <label class="col-sm-4 col-xs-12" for="director_approval">Director Approval</label>  
						   <div class="col-sm-5 col-xs-10"><form:select class="form-control" id="director_approval" path="visainfo.director_approval">
							    <form:option value="0">Approve</form:option>
							    <form:option value="1">Reject</form:option>	
							    <form:option value="2">Need Further Details</form:option>						  
							 </form:select> </div>
						  </div>  --%>
						  
						    <c:if test="${applicantinfo.visainfo.director_approval== 0}" >
							<c:set value="Approve" var="approve"></c:set>
						  </c:if>
						     <c:if test="${applicantinfo.visainfo.director_approval== 1}" >
							<c:set value="Reject" var="approve"></c:set>
						  </c:if>
							
							 <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="director_approval">Director Approval</label>  
						   <div class="col-sm-5 col-xs-10"> <form:input type="text" path="" value="${approve}" class="form-control" id="director_approval" readonly="true"/>  
						  </div> </div>
						  
						  <form:hidden path="visainfo.director_approval"/>
						  

						 
						   
						        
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
					 
						   
						   
<%-- 						   <c:out value="${applicantinfo.paymentinfo.total_amount + applicantinfo.paymentinfo.processing_fee}"></c:out>
 --%>						  <c:set value="${applicantinfo.paymentinfo.total_amount + applicantinfo.paymentinfo.processing_fee}" var="fee">
						  </c:set>
						  <form:hidden path="paymentinfo.total_amount"/>
						  
						  
						  
						   <c:if test="${applicantinfo.visainfo.fee_waiver==0}">
						   
						   
						   

                           <div class="form-group">  
						   <label class="col-sm-4 col-xs-12" for="invoice">Total Amount</label>  
						    <div class="col-sm-5 col-xs-10"><form:input type="text" path="" value="${billableTime}" class="form-control" id="invoice" readonly="true"/>
						  </div> <!-- </div> -->
						  
						  
						  <c:if test="${applicantinfo.paymentinfo.total_amount != 0 }">
						  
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
						  
                          <!--  <div id="paymnt" style="color: red;" align="center"></div> -->
                           <div class="form-group bg-backgrnd">  
						   <label class="col-sm-4 col-xs-12" for="payment-receiptno">Payment Receipt Number</label>  
						    <div class="col-sm-5 col-xs-10"><form:input type="text" path="paymentinfo.receipt_no" class="form-control" id="receiptno"/>  
						  </div> </div>
						  

					<%-- 	<!--   <div id="paymnt1" style="color: red;" align="center"></div> -->
						  <div class="form-group bg-backgrnd" id="choose-file-input">  
						   <label class="col-sm-4 col-xs-12" for="upload-pay-receipt">Upload Payment Receipt</label>  
						    <div class="col-sm-5 col-xs-10"><form:input type="file" path="" name="file" id="upload-pay-receipt"/>  
						  </div> 
						  
						  
						 <!--  UPLOAD RECIEPT POP-UP STARTS-->
						  
						  <!-- Icon -->
						  <div class="col-sm-2 col-xs-2">
						  <div id="other">
					              <a href="#" id="pop"> 
					          			 <img src="<c:url value="/resources/images/view.png"></c:url>" class="img-thumbnail" alt="" width="30" height="30" style="max-width: inherit;">
					       		   </a>
					       		  </div>
					       		   <div id="doc">
					              <a href="#" id="pop"> 
					          			 <img src="<c:url value="/resources/images/download.png"></c:url>" class="img-thumbnail" alt="" width="30" height="30" style="max-width: inherit;">
					       		   </a>
					       		  </div>
					       </div>
						  
						  
						  </div>
						
						  	<form:hidden  value="" path="" id="uploadReceipts" />
						  	
						  	  <c:out value="${uploadReceipt}"></c:out>
						  <div class="modal fade" id="imagemodal" tabindex="-1" role="dialog" aria-labelledby="myModalLabel" aria-hidden="true">
						         <div class="modal-dialog">
						           <div class="modal-content">
						             <div class="modal-header">
						               <button type="button" class="close" data-dismiss="modal"><span aria-hidden="true">&times;</span><span class="sr-only">Close</span></button>              
						             </div>
						             <div class="modal-body">
						             
						            
						             	<object style="width:100%;height:300px;"  id="imagepreview" data="${pageContext.request.contextPath}/resources/images/${uploadReceipts}" >
										
 						             <!-- 	<object style="width:100%;height:300px;"  id="imagepreview1" data="">
 
 
                                         </object> -->
                                         
                                         
                                         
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
						             
                                         
										<a href="${pageContext.request.contextPath}/resources/images/" target="_blank">Download</a>
						             
						             
						             
<!-- 						               <img src="" id="imagepreview" style="width:100%;height:300px;  ">
 -->						             </div>
						           
						           </div>
						         </div>
                             </div>
						  


						   <div class="form-group text-center">
							<button id="btnUpload" type="button" class="btn btn-primary rectborder">Upload</button>
							  <button id="btnClear" type="button" class="btn btn-primary rectborder">Cancel</button>       			         			    			    
						    </div>
						     --%>
						     
						     
						      <c:choose>
						  
						
						  <c:when test="${! empty applicantinfo.paymentinfo.receipt}">
						  
						  <c:set var="name" value="${applicantinfo.paymentinfo.receipt}"></c:set>
						  		<c:set value="${fn:substringAfter(name, '.')}" var="final5"></c:set>
						  		
						  
						    <div class="form-group " ><!-- id="hide_${id}" -->  
						  		 <label class="col-sm-4 col-xs-12" for="payment-receiptno">Payment Receipt</label>  
						    	<div class="col-sm-5 col-xs-10"><form:input type="text" path="" value="${applicantinfo.paymentinfo.receipt}" class="form-control receipt" id="receiptno" readonly="true"/>  
						  </div> 
						  
						  
						  
						  <div class="col-sm-2 col-xs-2">
						  
						   <c:choose>
					            
					                  <c:when test="${final5 == 'doc' || final5 == 'docx'}">
					                     <a href="#" id="pop_docu"> 
					                   
					          	   <img src="<c:url value="/resources/images/download.png"></c:url>" class="img-thumbnail" alt="" width="30" height="30" style="max-width: inherit;">
					                    </a>
					                    </c:when>
					              
					              <c:otherwise>
					               <a href="#" id="pop_v"> 
					              
					          			 <img src="<c:url value="/resources/images/view.png"></c:url>" class="img-thumbnail" alt="" width="30" height="30" style="max-width: inherit;">
					          	  </a>
					      		 <img src="<c:url value="/resources/images/delete_icon.png" ></c:url>" class="img-thumbnail dialog_delete_issuance"  id="${id}"  alt="" width="30" height="30" style="max-width: inherit;">
					          	  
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
						  
						<%--   
						   <div class="form-group bg-backgrnd" id="choose-file-input">  
						   <label class="col-sm-4 col-xs-12" for="upload-pay-receipt">Upload Payment Receipt</label>  
						    <div class="col-sm-5 col-xs-10"><form:input type="file" path="" name="file" id="upload-pay-receipt"/>  
						  </div> 
						  <div class="col-sm-2 col-xs-2">
						  <div id="other">
					              <a href="#" id="pop_v"> 
					          			 <img src="<c:url value="/resources/images/view.png"></c:url>" class="img-thumbnail" alt="" width="30" height="30" style="max-width: inherit;">
					       		   </a>
					       		  </div>
					       		   <div id="doc">
					              <a href="#" id="pop_docu"> 
					          			 <img src="<c:url value="/resources/images/download.png"></c:url>" class="img-thumbnail" alt="" width="30" height="30" style="max-width: inherit;">
					       		   </a>
					       		  </div>
					       </div>
						  
						  
						  </div>
						    <div class="form-group text-center">
							<button id="btnUpload" type="button" class="btn btn-primary rectborder">Upload</button>
							  <button id="btnClear" type="button" class="btn btn-primary rectborder">Cancel</button>       			         			    			    
						    </div> --%>
						  
						  
						  </c:when>
						  <c:otherwise>
						  <!--   <div id="paymnt1" style="color: red;" align="center"></div> -->
						 
						     <div class="form-group bg-backgrnd" id="choose-file-input">  
						   <label class="col-sm-4 col-xs-12" for="upload-pay-receipt">Upload Payment Receipt</label>  
						    <div class="col-sm-5 col-xs-10"><form:input type="file" path="" name="file" id="upload-pay-receipt"/>  
						  </div> 
						  <div class="col-sm-2 col-xs-2">
						  <div id="other">
					              <a href="#" id="pop_v"> 
					          			 <img src="<c:url value="/resources/images/view.png"></c:url>" class="img-thumbnail" alt="" width="30" height="30" style="max-width: inherit;">
					       		   </a>
					       		  </div>
					       		   <div id="doc">
					              <a href="#" id="pop_docu"> 
					          			 <img src="<c:url value="/resources/images/download.png"></c:url>" class="img-thumbnail" alt="" width="30" height="30" style="max-width: inherit;">
					       		   </a>
					       		  </div>
					       </div>
						  
						  
						  </div>
						    <div class="form-group text-center">
							<button id="btnUpload" type="button" class="btn btn-primary rectborder">Upload</button>
							  <button id="btnClear" type="button" class="btn btn-primary rectborder">Cancel</button>       			         			    			    
						    </div>
						  
						  </c:otherwise>
						  
						  </c:choose>
						
						  
						 <!--  UPLOAD RECIEPT POP-UP STARTS-->
						  
						  <!-- Icon -->
						  
						 <!--  </div> -->
						
						  <%-- 	<form:hidden  path="" id="uploadReceipt" /> --%>
						  	
						  <div class="modal fade" id="imagemodal_v" tabindex="-1" role="dialog" aria-labelledby="myModalLabel" aria-hidden="true">
 								<div class="modal-dialog" style="width:75%;height:90%;">
						           <div class="modal-content">
						             <div class="modal-header">
						               <button type="button" class="close" data-dismiss="modal"><span aria-hidden="true">&times;</span><span class="sr-only">Close</span></button>              
						             </div>
						             <div class="modal-body">
						             
						             <c:if test="${ empty applicantinfo.paymentinfo.receipt }">
						             
<%-- 						             	<object style="width:100%;height:300px;"  id="imagepreview" data="${pageContext.request.contextPath}/resources/images/${uploadReceipts}" >
 --%>										 <a href="" id="" target="_blank">
                                      
                                          <object style="width:100%;height:75%;"  id="imagepreview1" data="">                                         </object> 
                                             </a>
                                             </c:if>
                                        <%--  
 						            	  <c:set var="name" value="${applicantinfo.paymentinfo.receipt}"></c:set>
						  		<c:set value="${fn:substringAfter(name, '.')}" var="final5"></c:set>
						  		
						  		 --%>
                                   
                                   <c:if test="${! empty applicantinfo.paymentinfo.receipt }">
                                   
                                    <c:choose>
					         
					                  <c:when test="${final5 == 'doc' || final5 == 'docx'}">
					                   
					                     <a href="${pageContext.request.contextPath}/resources/images/${applicantinfo.paymentinfo.receipt}" id=""> 
					                   
					                    <object style="width:100%;height:75%;"  id="imagepreview" data="${pageContext.request.contextPath}/resources/images/download3.png" >
										</object>
					                    </a>
					                    </c:when>
					              
					              <c:otherwise>
					               <a href="${pageContext.request.contextPath}/resources/images/${applicantinfo.paymentinfo.receipt}" id=""> 
					                    
					                    <object style="width:100%;height:75%;"  id="imagepreview" data="${pageContext.request.contextPath}/resources/images/${applicantinfo.paymentinfo.receipt}" >
										</object>
					                    </a>
					          	  </c:otherwise>
					          			  
					          	  </c:choose>
                                   
                                    
                                   
                                 <%--   
                                   <a href="" id="" target="_blank">
                                   <object style="width:100%;height:300px;"  id="imagepreview11" data="/visa/resources/images/${applicantinfo.paymentinfo.receipt}">
 
 
                                         </object> 
                                   </a> --%>
                                   </c:if>
                                         
										<a href=""  id="hh" target="_blank">Download</a>
						             
						             
						             
<!-- 						               <img src="" id="imagepreview1" style="width:100%;height:300px;  ">
 -->						             </div>
 
                                          
						           
						           </div>
						         </div>
                             </div>
						  


						  <div class="modal fade" id="imagemodal_docu" tabindex="-1" role="dialog" aria-labelledby="myModalLabel" aria-hidden="true">
						        <div class="modal-dialog" style="width:75%;height:90%;">
						           <div class="modal-content">
						             <div class="modal-header">
						               <button type="button" class="close" data-dismiss="modal"><span aria-hidden="true">&times;</span><span class="sr-only">Close</span></button>              
						             </div>
						          <div class="modal-body_doc">
                                            
                                           <c:if test="${empty applicantinfo.paymentinfo.receipt}">
                                           <%-- <c:out value="empty"></c:out> --%>
                                           <a href="" id="hhh" target="_blank">
					                    
										<object style="width:100%;height:75%;"  id="imagepreview_${loop.index}" data="${pageContext.request.contextPath}/resources/images/download3.png" >
										</object>
										
                                           
                                           <!--  <object style="width:100%;height:300px;"  id="imagepreview1" data="">
										</object> -->
                                            </a>
                                            
                                            </c:if>
                                          <!--   <a href=""  id="hhh" target="_blank">Download</a> -->
                                            
                                      <c:if test="${! empty applicantinfo.paymentinfo.receipt }">
                                  
					             
					              <%--  <a href="${pageContext.request.contextPath}/resources/images/${applicantinfo.paymentinfo.receipt}" id=""> 
					                   
					                    <object style="width:100%;height:300px;"  id="imagepreview" data="${pageContext.request.contextPath}/resources/images/download3.png" >
										</object>
					                    </a> --%>
                                   
                                   <a href="${pageContext.request.contextPath}/resources/images/${applicantinfo.paymentinfo.receipt}" id="" target="_blank">
                                   <object style="width:100%;height:75%;"  id="imagepreview11" data="/visa/resources/images/download3.png">
 
 
                                         </object> 
                                   </a>
                                   </c:if>
                                            
                                            
                                            
                                            <a href=""  id="hhhh" target="_blank">Download</a>
                                            </div>
 
						           
						           </div>
						         </div>
                             </div>
						  

<%-- 
                                   <div class="modal-body_doc">
                                            
                                           
                                            <object style="width:100%;height:300px;"  id="imagepreview1" data="${pageContext.request.contextPath}/resources/images/download3.png" >
										</object>
      
                                            <a href=""  id="hh" target="_blank">Download</a>
                                            </div>
 
 --%>
						 
						    
						    <%-- <form:hidden  path="paymentinfo.receipt" id="uploadReceipt"/> --%>
						    	 <!--  UPLOAD RECIEPT POP-UP ENDS-->
						    
                            </c:if>
						     
						     
						     
						     
						    	 <!--  UPLOAD RECIEPT POP-UP ENDS-->
						    
                          <%--   </c:if> --%>
							
							<%--  <div class="form-group lg-inp">  
						    <label class="col-sm-4 col-xs-12" for="">Reason</label>  
						    <div class="col-sm-5 col-xs-10"><form:textarea class="form-control lg-inp" path="visainfo.reason" id="remarks" />
						  </div></div> 
							 --%>
						 <c:if test="${applicantinfo.status == 'need_dtl_final' }">
				         
 						  <div class="form-group lg-inp">  
						    <label class="col-sm-4 col-xs-12" for="resn">Reason</label>  
						    <div class="col-sm-5 col-xs-10"><form:textarea class="form-control lg-inp" id="resn" path="visainfo.reason" readonly="true"></form:textarea>  
						  </div></div> 
						  <br/>
						  
						  </c:if>
							
							   
							 
							   <form:hidden path="Id"/>
						  
						      <!-- UPLOAD POP UP STARTS -->
                           		<div id="doc_append">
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
					     			 <img src="<c:url value="/resources/images/delete_icon.png" ></c:url>" class="img-thumbnail dialog_delete"  id="${document.id}"  alt="" width="30" height="30" style="max-width: inherit;">
					       		      <%-- <c:out value="${document.id }"></c:out> --%>    <!-- doc_delete -->
					       		   
					       </div>
						  
						  </div>
						  
						  
						   <div class="modal fade" id="imagemodal_${loop.index }" tabindex="-1" role="dialog" aria-labelledby="myModalLabel" aria-hidden="true">
						          <div class="modal-dialog" style="width:75%;height:90%;">
						           <div class="modal-content">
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
										<a href="${pageContext.request.contextPath}/resources/images/${ document.file_name }" target="_blank">Download</a>
						            
						             
						            
<%-- 						               <img src="${pageContext.request.contextPath}/resources/images/${ document.file_name }" id="imagepreview_${loop.index }" style="width:100%;height:300px;">
 --%>						             </div>
						           
						           </div>
						         </div>
                             </div>
						  	
						  	</c:forEach>
						  
						  </c:if> 
						  
						  </div>
						  
						<!--   UPLOAD POP UP ENDS -->
						  
						  
						 <div class="form-group text-center">
							  <button type="button" class="btn btn-link" id="pop" data-toggle="collapse" > Add More </button>							
							  <button type="button" class="btn btn-link" data-toggle="collapse" id="doc_refresh" data-id="${id}"> Refresh </button>   
						    </div>
					
					     <!--  ADD-MORE POP-UP LINK ENDS -->
						
							 
						
						<%-- <c:if test="${applicantinfo.status==invoiced }"> --%>
						<c:if test="${! empty applicantinfo.visainfo.reason }">
						<c:if test="${applicantinfo.status=='invoiced' }">
                      <div class="form-group lg-inp">  
						    <label class="col-sm-4 col-xs-12" for="resn">Reason From Director</label>  
						    <div class="col-sm-5 col-xs-10"><textarea class="form-control lg-inp" id="resn"  readonly="true">${applicantinfo.visainfo.reason}</textarea>  
						  </div></div> 
						  <br/>
						  <form:hidden path="visainfo.reason" value="${applicantinfo.visainfo.reason }"/>
						</c:if>
							  </c:if> 
							 
						   <div class="form-group lg-inp">  
						    <label class="col-sm-4 col-xs-12" for="">Remarks</label>  
						    <div class="col-sm-5 col-xs-10"><form:textarea class="form-control lg-inp" path="remarks" id="remarks" />
						  </div></div> 
						  
						  
						  	  
						   <div class="form-group lg-inp">  
						<label class="col-sm-4 col-xs-12" for="">Last Updated Details</label> 
						    <div class="col-sm-5 col-xs-10"><form:textarea class="form-control lg-inp" id="remarks" path="remark_details" readonly="true" ></form:textarea>  
						  </div></div> 
						  
<%-- 						 <form:hidden path="remark_details" value="Officer:${username} Date:${date}"/>
 --%>						
						  
						 <!--   <div id="imgContainer" >			 
						     </div>  -->
						  	<form:hidden  path="paymentinfo.receipt" id="uploadReceipt"/>
						 			 
						  						 
						<div class="form-group text-center">
							  <button type="submit" class="btn btn-primary rectborder" id="pay">Submit</button>
							  <button type="submit" class="btn btn-primary rectborder" id="cancel">Cancel</button>       			    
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
						            
						             <div class="modal-body" style="width:100%;height:auto;">
						             
						         
					

                            <form:form action="${pageContext.request.contextPath}/visa/addmore/${id}" method="post"  enctype="multipart/form-data" id="form">
 					   <div class="form-group" id="upload-cat1">  
						   <label class="col-sm-4 col-xs-12" for="upld-doc1">Upload Documents</label>  
						     <div class="col-sm-5 col-xs-10"><select class="form-control" onchange="show_choosefile1()" id="upld-doc1" name="doc_type">
							    <option disabled="disabled" selected="selected" value="select">select</option> 
							     <option value="Passport"> Passport </option>
							    <option value="Document-I"> Document-I </option>	
							    <option value="Document-II">Document-II</option>						  
							 </select></div> 
						   </div>
						  
						   <input type="hidden" value="/visa/checkavailability/directorapproval/${id}/${status}" name="page_path">
 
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
				
				 				<input type="hidden"  value="${id}" id="idd"/>
				             <div class="form-group text-center">
				                 
				              <button type="button" id="btnSubmit" class="btn btn-primary rectborder">Submit</button>
				               </div>
						          </form:form>
						            
						            
						           						            
						            
						            
						             </div>
						           
						           </div>
						         </div>
                             </div>
    
     <!-- ADD MORE POP-UP PAGE ENDS--> 
    
    
    
 </tiles:putAttribute>
 </tiles:insertDefinition>