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
					<h1>VISA RE-EVIDENCE RECIEPT UPLOAD</h1>  
					<br/><br/>
					
					    <form:form action="${pageContext.request.contextPath}/reevidence/checkavailability/directorapproval/${id }/${rstatus}/${pid}/preview/submit" method="post"  commandName="reevidence"  enctype="multipart/form-data">  <%-- id="fileForm" --%> 
					    <div class="form-class-nw" >
						  
						  
						   <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="visa-rq-received">Re-Evidence Request Received</label>  
						    <div class="col-sm-5 col-xs-10"><div class='date' id='datetimepicker1'>
			                    <form:input type='text' class="form-control datepicker" path="reevidence_requestdate" id="quanti" readonly="true"/>
			                    
			                   <!--  <span class="input-group-addon"><span class="glyphicon glyphicon-calendar"></span>
			                    </span> -->
		                    </div></div>
		                   
		                       
						  </div> 
						  
						   <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="passportno">Old Passport Number</label>  
						    <div class="col-sm-5 col-xs-10"><form:input type="text" class="form-control" value="${passport_info.passport_num}"  id="passportno" path="" readonly="true" />  <!-- passportno_old -->
						  </div> </div>
								 			
						  
						  	<div class="form-group text-center">
							  <button type="button" class="btn btn-link" id="view-rev-hist" data-toggle="collapse" data-target="#demo1_rev">View History</button>							
							  <button type="button" class="btn btn-link" data-toggle="collapse"  id="rev-pass-details" data-target="#demo2_rev">Passport Details</button>   
						    </div>
								
								
								
								  <div class="collapse" id="demo1_rev" >
						    <fieldset class="fieldsetstyle field-custom" >
								<legend class="lagendstyle leg-custom">Previous History</legend>
			                   
			                    <table class="table table-bordered table-responsive table-condensed" id="results_reevidence">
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
							
								
				
							<div class="collapse" id="demo2_rev">
                             <fieldset class="fieldsetstyle field-custom">
								<legend class="lagendstyle leg-custom">Passports</legend>
			                    <table class="table table-bordered table-responsive table-condensed" id="results1_reevidence">
			                   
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
						    <label class="col-sm-4 col-xs-12" for="passportno">New Passport Number</label>  
						    <div class="col-sm-5 col-xs-10"><form:input type="text" path="passport_info.passport_num" class="form-control" id="passportno" readonly="true"/>  
						  </div> </div>
						  
						  <form:hidden path="passport_info.rev_id"  id="revid"/>
				          <form:hidden path="passport_info.app_id"/>
						  

						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="sname">Surname</label>  
						    <div class="col-sm-5 col-xs-10"><form:input type="text" path="passport_info.sur_name" class="form-control" id="sname" readonly="true"/>  
						  </div></div> 
						  
                          
                              <%--  <form:hidden path="create_date"/> --%>
                                 <form:hidden path="" id="visa-type"/>
                                 <form:hidden path="applicant_id"/>
                                 <form:hidden path="passport_info.id"/>
						         <form:hidden path="visainfo.id"/>
						         <form:hidden path="re_visaid"/>
					             <form:hidden path="re_passid"/>
					             <form:hidden path="paymentinfo.invoice_no"/>
					             
						         
						         
					      
                          
                          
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
						    <div class="col-sm-5 col-xs-10"><form:input type="text" path="" value="${applicant.phone }" class="form-control" id="phno" readonly="true"/>  
						  </div> </div>
						  

						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="emailid">Email ID</label>   
						    <div class="col-sm-5 col-xs-10"><form:input type="email" path="" value="${applicant.email}" class="form-control" id="emailid" readonly="true"/>  
						  </div> </div>
						  

						
						   
						   
						     
						   <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="phno">Gender</label>  
						    <div class="col-sm-5 col-xs-10"><form:input type="text" class="form-control" id="gendr" path="passport_info.gender" readonly="true"/>  
						  </div></div> 
						 
						   <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="dob">Date of Birth</label>  
						    <div class="col-sm-5 col-xs-10"> <form:input type="text" class="form-control " value="" path="passport_info.dob" id="dob"  readonly="true"/>  
						  </div> </div>
						   
						   

						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="nationality">Nationality</label>  
						    <div class="col-sm-5 col-xs-10"><form:input type="text" path="passport_info.country_name" class="form-control" id="nationality" readonly="true"/>  
						  </div> </div>
						  
						  <form:hidden path="passport_info.nationality"/>
						  
						  
						    <div class="form-group">
                            <label class="col-sm-4 col-xs-12" for="dob">Passport Issued Date</label>
                            <div class="col-sm-5 col-xs-10"><div class='date' id='datetimepicker1'>
                               <form:input type='text' class="form-control" path="passport_info.passport_issueddate" id="pass_issue" readonly="true" />

                            </div></div>
                          </div>
                          
                          	<div class="form-group">
                            <label class="col-sm-4 col-xs-12" for="dob">Passport Expiry Date</label>
                            <div class="col-sm-5 col-xs-10"><div class='date' id='datetimepicker1'>
                               <form:input type='text' class="form-control" path="passport_info.passport_expirydate" id="pass_expiry" readonly="true"/>

                            </div></div>
                          </div>
						  
						  
						   <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="visa-no">Visa Number</label>  
						    <div class="col-sm-5 col-xs-10"><form:input type="text" value="${visainfo.visa_number}" path="" class="form-control" id="visa-no" readonly="true"/>  
						  </div> </div>  
						  <form:hidden path="visainfo.visa_number"/> 

			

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
						  
						  </c:if>
						   --%>
						 
						  
						    <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="officer-name">Officer Name</label>  
						   <div class="col-sm-5 col-xs-10"><form:input type="text" value="" path="officer_name" class="form-control " readonly="true"  id="officer-name" /> <%-- <form:input type="text" value="${username}" path="officer_name" class="form-control " readonly="true"  id="officer-name" />   --%>
						  </div> </div> <%-- ${username1} --%>
						  
						  	<c:set value="${reevidence.visainfo.fee_waiver}" var="fee"></c:set>
						   <%--  <c:out value="${applicantinfo.visainfo.fee_waiver}"></c:out> --%>
						    
						  <c:if test="${fee == 0}">
						  <c:set value="No" var="y"></c:set>
						  </c:if>
						   <c:if test="${fee == 1}">
						  <c:set value="Yes" var="y"></c:set>
						  </c:if>
						    
						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="fee-waiver">Fee Waiver</label>  
						    <div class="col-sm-5 col-xs-10"><form:input class="form-control " id="fee-waiver" value="${y}" path="" readonly="true" />
							    </div>  
						  </div> 
 
 						    <form:hidden path="visainfo.fee_waiver"/>
 							
						 
						  
						  
					
						  
						<%--   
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
						  

						  --%>
						  
					
					 <c:set var="billableTime"><fmt:formatNumber type="number" minFractionDigits="2" maxFractionDigits="2" value="${reevidence.paymentinfo.total_amount}" /></c:set>
						   
						   
<%-- 						   <c:out value="${applicantinfo.paymentinfo.total_amount + applicantinfo.paymentinfo.processing_fee}"></c:out>
 --%>						  <c:set value="${applicantinfo.paymentinfo.total_amount + applicantinfo.paymentinfo.processing_fee}" var="fee">
						  </c:set>
						  <form:hidden path="paymentinfo.total_amount"/>
						  
						  
						  
						  

                           <div class="form-group">  
						   <label class="col-sm-4 col-xs-12" for="invoice">Total Amount</label>  
						    <div class="col-sm-5 col-xs-10"><form:input type="text" path="" value="${billableTime}" class="form-control" id="invoice" readonly="true"/>
						  </div> <!-- </div> -->
						  
						  
						  	   <!-- Icon -->
						  <div class="col-sm-2 col-xs-2">
					               <a href="#" class="show_revevedence_invoice_template" id="popmodal_${id }" data-toggle="modal" data-target="#myModal123"> 
					          			 <img src="<c:url value="/resources/images/view.png"></c:url>" class="img-thumbnail"  alt="" width="30" height="30" style="max-width: inherit;" >
					       		   </a>
					       </div>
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
						    	<button type="button" class="btn btn-primary rectborder inv_revi_email" id="new_${id}" > Send Email</button>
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
						 
						  
                          <!--  <div id="paymnt" style="color: red;" align="center"></div> -->
                           <div class="form-group bg-backgrnd">  
						   <label class="col-sm-4 col-xs-12" for="payment-receiptno">Payment Receipt Number</label>  
						    <div class="col-sm-5 col-xs-10"><form:input type="text" path="paymentinfo.receipt_no" class="form-control" id="receiptno"/>  
						  </div> </div>
						  
						  <!-- new -->
						  <c:choose>
						   <c:when test="${! empty reevidence.paymentinfo.receipt}">
						  
						  <c:set var="name" value="${reevidence.paymentinfo.receipt}"></c:set>
						  		<c:set value="${fn:substringAfter(name, '.')}" var="final5"></c:set>
						  		
						  
						    <div class="form-group ">  
						  		 <label class="col-sm-4 col-xs-12" for="payment-receiptno">Payment Receipt</label>  
						    	<div class="col-sm-5 col-xs-10"><form:input type="text" path="" value="${reevidence.paymentinfo.receipt}" class="form-control receipt" id="receiptno"/>  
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
					         	      	 <img src="<c:url value="/resources/images/delete_icon.png" ></c:url>" class="img-thumbnail dialog_delete_issuance_reevidence"  id="${id}"  alt="" width="30" height="30" style="max-width: inherit;">
					          	 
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
						  </div>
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
						  
						  
						  <!-- NOW -->
						  
						  				  <div class="modal fade" id="imagemodal_vr" tabindex="-1" role="dialog" aria-labelledby="myModalLabel" aria-hidden="true">
   <div class="modal-dialog" style="width:75%;height:90%">						         
     <div class="modal-content" style="width:100%;height:100%">
						             <div class="modal-header">
						               <button type="button" class="close" data-dismiss="modal"><span aria-hidden="true">&times;</span><span class="sr-only">Close</span></button>              
						             </div>
						             <div class="modal-body" style="height:100%">
						             
						            
<%-- 						             	<object style="width:100%;height:300px;"  id="imagepreview" data="${pageContext.request.contextPath}/resources/images/${uploadReceipts}" >
 --%>										<!--  <a href="" id="" target="_blank"> -->
                                      
                                          <object style="width:100%;height:75%;"  id="imagepreview1" data="">                                         </object> 
                                             <!-- </a> -->
                                        <%--  
 						            	  <c:set var="name" value="${applicantinfo.paymentinfo.receipt}"></c:set>
						  		<c:set value="${fn:substringAfter(name, '.')}" var="final5"></c:set>
						  		
						  		 --%>
                                   
                                   <c:if test="${! empty reevidence.paymentinfo.receipt }">
<%--                                    <c:out value="inside not empty"></c:out>
 --%>                                    <c:choose>
					            
					                  <c:when test="${final5 == 'doc' || final5 == 'docx'}">
					                     <a href="${pageContext.request.contextPath}/resources/images/${reevidence.paymentinfo.receipt}" id=""> 
					                   
					                    <object style="width:100%;height:75%;"  id="imagepreview" data="${pageContext.request.contextPath}/resources/images/download3.png" >
										</object>
					                    </a>
					                  </c:when>
					              
					              <c:otherwise>
					              
					               <a href="${pageContext.request.contextPath}/resources/images/${reevidence.paymentinfo.receipt}" id=""> 
					                   
					                    <object style="width:100%;height:75%;"  id="imagepreview" data="${pageContext.request.contextPath}/resources/images/${reevidence.paymentinfo.receipt}" >
										</object>
					                    </a>
					          	  </c:otherwise>
					          			  
					          	  </c:choose>
                                   
                                    
                                   
                                   
                                   <a href="" id="" target="_blank">
                                   <object style="width:100%;height:75%;"  id="imagepreview11" data="/visa/resources/images/${reevidence.paymentinfo.receipt}">
 
 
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
						           <div class="modal-content">
						             <div class="modal-header">
						               <button type="button" class="close" data-dismiss="modal"><span aria-hidden="true">&times;</span><span class="sr-only">Close</span></button>              
						             </div>
						          <div class="modal-body_doc">
                                         
                                           <c:if test="${empty reevidence.paymentinfo.receipt}">
                                           <a href="" id="hhh" target="_blank">
					                    
                                            <object style="width:100%;height:75%;"  id="imagepreview" data="${pageContext.request.contextPath}/resources/images/download3.png" >
										</object>
                                            </a>
                                            
                                            </c:if>
                                            
                                            
                                      <c:if test="${! empty reevidence.paymentinfo.receipt }"> 
                                  
					             <%-- <c:out value="others"></c:out> --%>
					              <%--  <a href="${pageContext.request.contextPath}/resources/images/${applicantinfo.paymentinfo.receipt}" id=""> 
					                   
					                    <object style="width:100%;height:300px;"  id="imagepreview" data="${pageContext.request.contextPath}/resources/images/download3.png" >
										</object>
					                    </a> --%>
                                   
                                   <a href="${pageContext.request.contextPath}/resources/images/${reevidence.paymentinfo.receipt}" id="" target="_blank">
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
					  <div class="form-group text-center">
							<button id="btnUploadr" type="button" class="btn btn-primary rectborder">Upload</button>
							  <button id="btnClear" type="button" class="btn btn-primary rectborder">Cancel</button>       			         			    			    
						    </div>
						  
</c:otherwise>
						  
						  </c:choose>
						  <!-- new -->
						  
		<%-- 				  
						  

						<!--   <div id="paymnt1" style="color: red;" align="center"></div> -->
						  <div class="form-group bg-backgrnd" id="choose-file-input">  
						   <label class="col-sm-4 col-xs-12" for="upload-pay-receipt">Upload Payment Receipt</label>  
						    <div class="col-sm-5 col-xs-10"><form:input type="file" path="" name="file" id="upload-pay-receipt"/>  
						  </div> 
						  
						  
						  
						 <!--  UPLOAD RECIEPT POP-UP STARTS-->
						  
						  <!-- Icon -->
						  <div class="col-sm-2 col-xs-2">
					              <a href="#" id="pop"> 
					          			 <img src="<c:url value="/resources/images/view.png"></c:url>" class="img-thumbnail" alt="" width="30" height="30" style="max-width: inherit;">
					       		   </a>
					       </div>
						  
						  
						  </div>
						
						  	<form:input type="text" value="" path="" id="uploadReceipts" />
						  	
						  	  
						  <div class="modal fade" id="imagemodal" tabindex="-1" role="dialog" aria-labelledby="myModalLabel" aria-hidden="true">
						         <div class="modal-dialog">
						           <div class="modal-content">
						             <div class="modal-header">
						               <button type="button" class="close" data-dismiss="modal"><span aria-hidden="true">&times;</span><span class="sr-only">Close</span></button>              
						             </div>
						             <div class="modal-body">
						             
						            
						             	<object style="width:100%;height:300px;"  id="imagepreview" data="${pageContext.request.contextPath}/resources/images/${uploadReceipts}" >
										</object>
										<a href="${pageContext.request.contextPath}/resources/images/${uploadReceipts}" target="_blank">Download</a>
						             
						             
						             
						               <img src="" id="imagepreview" style="width:100%;height:300px;  ">
						             </div>
						           
						           </div>
						         </div>
                             </div>
						  
 --%>

						 <!--   <div class="form-group text-center">
							<button id="btnUploadr" type="button" class="btn btn-primary rectborder">Upload</button>
							  <button id="btnClear" type="button" class="btn btn-primary rectborder">Cancel</button>       			         			    			    
						    </div> -->
						    	 <form:input type="hidden"  path="paymentinfo.receipt" id="uploadReceiptr"/>  
						    	 <!--  UPLOAD RECIEPT POP-UP ENDS-->
						    
                          
							
							<%--  <div class="form-group lg-inp">  
						    <label class="col-sm-4 col-xs-12" for="">Reason</label>  
						    <div class="col-sm-5 col-xs-10"><form:textarea class="form-control lg-inp" path="visainfo.reason" id="remarks" />
						  </div></div> 
							 --%>
						<%--  <c:if test="${applicantinfo.status == 'need_dtl_final' }">
				         
 						  <div class="form-group lg-inp">  
						    <label class="col-sm-4 col-xs-12" for="resn">Reason</label>  
						    <div class="col-sm-5 col-xs-10"><form:textarea class="form-control lg-inp" id="resn" path="visainfo.reason"></form:textarea>  
						  </div></div> 
						  <br/>
						  
						  </c:if>
							 --%>
							   
							 
							   <form:hidden path="Id"/>
						  
						      <!-- UPLOAD POP UP STARTS -->
                           
                  <%--             <c:if test="${!empty docs }">
						  	<c:forEach items="${docs}" var="document" varStatus="loop">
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
						             
										<object style="width:100%;height:300px;"  id="imagepreview_${loop.index }" data="${pageContext.request.contextPath}/resources/images/${ document.file_name }" >
										</object>
										<a href="${pageContext.request.contextPath}/resources/images/${ document.file_name }" target="_blank">Download</a>
						             </div>
						           
						           </div>
						         </div>
                             </div>
						  	
						  	</c:forEach>
						  
						  </c:if>   --%>
						  
						  
						            	  
						  <c:if test="${!empty docs }">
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
					            
					                  <c:when test="${final2 == 'docx' || final2 == 'doc'}">
					                    
					          	   <img src="<c:url value="/resources/images/download.png"></c:url>" class="img-thumbnail" alt="" width="30" height="30" style="max-width: inherit;">
					                    
					                    </c:when>
					              
					              <c:otherwise>
					              
					          			 <img src="<c:url value="/resources/images/view.png"></c:url>" class="img-thumbnail" alt="" width="30" height="30" style="max-width: inherit;">
					          	  </c:otherwise>
					          			  
					          	  </c:choose>
					              
					              
<%-- 					          			 <img src="<c:url value="/resources/images/view.png"></c:url>" class="img-thumbnail" alt="" width="30" height="30" style="max-width: inherit;">
 --%>					       		   </a>
					       		   
					       		   
					       </div>
						  
						  </div>
						  
						  
						   <div class="modal fade" id="imagemodal_${loop.index }" tabindex="-1" role="dialog" aria-labelledby="myModalLabel" aria-hidden="true">
						           <div class="modal-dialog" style="width:75%;height:90%">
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
										</object> --%>
										<a href="${pageContext.request.contextPath}/resources/images/${ document.file_name }" target="_blank">Download</a>
						             
						              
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
						
							 
							  <c:if test="${reevidence.status == 'rev_need_dtl' }">
				         
 						  <div class="form-group lg-inp">  
						    <label class="col-sm-4 col-xs-12" for="resn">Reason From Director</label>  
						    <div class="col-sm-5 col-xs-10"><form:textarea class="form-control lg-inp" id="resn" path="visainfo.reason"></form:textarea>  
						  </div></div> 
						  <br/>
						  
						  </c:if>
							
							 
							 
						   <div class="form-group lg-inp">  
						    <label class="col-sm-4 col-xs-12" for="">Remarks</label>  
						    <div class="col-sm-5 col-xs-10"><form:textarea class="form-control lg-inp" path="remarks" id="remarks" />
						  </div></div> 
						  
						  	  
						   <div class="form-group lg-inp">  
						<label class="col-sm-4 col-xs-12" for="">Last Updated Details</label> 
						    <div class="col-sm-5 col-xs-10"><form:textarea class="form-control lg-inp" id="remarks" path="remark_details" readonly="true"></form:textarea>  
						  </div></div> 
					
					
						  
						<%--   	  
						   <div class="form-group lg-inp">  
						<label class="col-sm-4 col-xs-12" for="">Last Updated Details</label> 
						    <div class="col-sm-5 col-xs-10"><form:textarea class="form-control lg-inp" id="remarks" path="remark_details" readonly="true" ></form:textarea>  
						  </div></div>  --%>
						  
<%-- 						 <form:hidden path="remark_details" value="Officer:${username} Date:${date}"/>
 --%>						
						  
						 <!--   <div id="imgContainer" >			 
						     </div>  -->
<%-- 						  	<form:hidden value="" path="paymentinfo.receipt" id="uploadReceipt"/>
 --%>						 			 
						  						 
						<div class="form-group text-center">
							  <button type="submit" class="btn btn-primary rectborder" id="pay">Submit</button>
 <a href="javascript:history.go(-1)">
                          
                          <button type="button" class="btn btn-primary rectborder" id="">Cancel</button>
                          </a>						    </div>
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
						            
						             <div class="modal-body" style="width:100%;height:auto;">
						             
						         
					

                            <form:form action="${pageContext.request.contextPath}/reevidence/checkavailability/reevidence/addmore/${id}" method="post"  enctype="multipart/form-data" >
 					   <div class="form-group" id="upload-cat1">  
						   <label class="col-sm-4 col-xs-12" for="upld-doc1">Upload Documents</label>  
						     <div class="col-sm-5 col-xs-10"><select class="form-control" onchange="show_choosefile1()" id="upld-doc1" name="doc_type">
							    <option disabled="disabled" selected="selected" value="select">select</option> 
							    <option value="Passport"> Passport </option>
							    <option value="Document-I"> Document-I </option>	
							    <option value="Document-II">Document-II</option>						  
							 </select></div> 
						   </div>
						  
						   <input type="hidden" value="/reevidence/checkavailability/directorapproval/${id }/${rstatus}/${pid}" name="page_path">
 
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