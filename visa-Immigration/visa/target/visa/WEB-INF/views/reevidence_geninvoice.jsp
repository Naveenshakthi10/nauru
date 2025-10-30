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
					<h1>VISA RE-EVIDENCE - INVOICE</h1>  
					<br/><br/>
					
					    <form:form action="${pageContext.request.contextPath}/reevidence/checkavailability/directorapproval/${id }/${rstatus}/${pid}/preview/submit" method="post" commandName="reevidence" id="main">  
					    <div class="form-class-nw" >
						 
						 
						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="visa-rq-received">Re-Evidence Request Received</label>  
						    <div class="col-sm-5 col-xs-10"><div class='date' id='datetimepicker1'>
			                    <form:input type='text' class="form-control datepicker" path="reevidence_requestdate" id="quanti" readonly="true"/>
			                    
			                   <!--  <span class="input-group-addon"><span class="glyphicon glyphicon-calendar"></span>
			                    </span> -->
		                    </div></div>
		                   
		                  <form:hidden  path="" class="form-control" id="visa-type"/>  
		                  <form:hidden path="passport_info.id"/>
						  <form:hidden path="visainfo.id"/>
						  <form:hidden path="re_visaid"/>
				          <form:hidden path="re_passid"/>
				   		  <form:hidden path="paymentinfo.invoice_no"/>
				          
						  
						  
					      
					      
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
						  
						  <div class="col-sm-5 col-xs-10"><form:input type="text" path="passport_info.passport_num" id="passportno" class="form-control" readonly="true" />  
						  </div>
						 </div>
						 
						  <form:hidden path="passport_info.rev_id"  id="revid"/>
				          <form:hidden path="passport_info.app_id"/>

						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="sname">Surname</label>  
						    <div class="col-sm-5 col-xs-10"><form:input type="text" path="passport_info.sur_name" class="form-control " readonly="true"  id="sname"/>  
						  </div></div> 
						  
                            <%--  <form:hidden path="create_date"/> --%>
                          
                          
						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="fname">First Name</label>  
						    <div class="col-sm-5 col-xs-10"><form:input type="text" path="passport_info.first_name" class="form-control " readonly="true"  id="fname"/>
						    </div></div>

						    <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="mname">Middle Name</label>  
						    <div class="col-sm-5 col-xs-10"><form:input type="text" path="passport_info.middle_name" class="form-control " readonly="true"  id="mname"/>  
						  </div> </div>
						  

						  <div class="form-group lg-inp">  
						    <label class="col-sm-4 col-xs-12" for="addr">Address</label>  
						   <div class="col-sm-5 col-xs-10"><form:textarea  class="form-control lg-inp "   id="addr" path="passport_info.address" readonly="true"></form:textarea>  
						  </div></div> 
						  <br/>

						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="phno">Phone Number</label>  
						    <div class="col-sm-5 col-xs-10"><form:input type="text" path="" value="${applicant.phone }" class="form-control " readonly="true"  id="phno"/>  
						  </div></div> 
						  

						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="emailid">Email ID</label>   
						    <div class="col-sm-5 col-xs-10"><form:input type="email" path="" value="${applicant.email}" class="form-control " readonly="true"  id="emailid"/>  
						  </div></div> 
						  
						  
						    
						   <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="phno">Gender</label>  
						    <div class="col-sm-5 col-xs-10"><form:input type="text" class="form-control" id="gendr" path="passport_info.gender" readonly="true"/>  
						  </div></div> 
						
						
						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="dob">Date of Birth</label>  
						    <div class="col-sm-5 col-xs-10"> <form:input type="text" class="form-control" value="" path="passport_info.dob" id="dob"  readonly="true"/>  
						  </div> </div>
						  
						
						
						  <form:hidden path="applicant_id"/>
						<form:hidden path="passport_info.nationality"/>


						<%--   <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="gendr">Gender</label>  
						    <div class="col-sm-5 col-xs-10"><form:select path="passport_info.gender" class="form-control "  id="gendr">
							    <form:option value="Male">Male</form:option>
							    <form:option value="Female">Female</form:option>
							     <form:option value="Others">Others</form:option>								  
							 </form:select>
						  </div> </div>
						   --%>

						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="nationality">Nationality</label>  
						    <div class="col-sm-5 col-xs-10"><form:input type="text" path="passport_info.country_name" class="form-control " readonly="true"  id="nationality"/>    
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
                               <form:input type='text' class="form-control" path="passport_info.passport_expirydate" id="pass_expiry" readonly="true"/>

                            </div></div>
                          </div>
					
						  
						   <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="visa-no">Visa Number</label>  
						    <div class="col-sm-5 col-xs-10"><form:input type="text" value="${visainfo.visa_number}" path="" class="form-control" id="visa-no" readonly="true"/>  
						  </div> </div>  
						  <form:hidden path="visainfo.visa_number"/> 

						


						    <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="officer-name">Officer Name</label>  
						   <div class="col-sm-5 col-xs-10"><form:input type="text" value="" path="officer_name" class="form-control " readonly="true"  id="officer-name" /> <%-- <form:input type="text" value="${username}" path="officer_name" class="form-control " readonly="true"  id="officer-name" />   --%>
						  </div> </div><%-- ${username1} --%>
						  
				
						
							
							<%-- <div id="err" style="color: red;" align="center"></div>
							 <div class="form-group bg-backgrnd" id="inv" >  
						   <label class="col-sm-4 col-xs-12" for="invoice">Re-evidence Fee</label>  
						    <div class="col-sm-5 col-xs-10">
						    <form:input path="paymentinfo.total_amount" value="20" type="text" class="form-control" id="quantity" readonly="true"/>   
						  </div> </div> --%>
						  
						 <%--  <form:hidden path="paymentinfo.total_amount"/> --%>
						  
						  <c:set var="billableTime"><fmt:formatNumber type="number" minFractionDigits="2" maxFractionDigits="2" value="${reevidence.paymentinfo.total_amount}" /></c:set>
						   
						   
<%-- 						   <c:out value="${applicantinfo.paymentinfo.total_amount + applicantinfo.paymentinfo.processing_fee}"></c:out>
 --%>						  <c:set value="${applicantinfo.paymentinfo.total_amount + applicantinfo.paymentinfo.processing_fee}" var="fee">
						  </c:set>
						  <form:hidden path="paymentinfo.total_amount"/>
						  
						  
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
						    <div class="col-sm-5 col-xs-10"><form:input class="form-control " id="fee-waiver1" value="${y}" path="" readonly="true" />
							    </div>  
						  </div> 
 
 						    <form:hidden path="visainfo.fee_waiver"/>
 							
						  

                           <div class="form-group">  
						   <label class="col-sm-4 col-xs-12" for="invoice">Reevidence Fee</label>  
						    <div class="col-sm-5 col-xs-10"><form:input type="text" path="" value="${billableTime}" class="form-control" id="invoice" readonly="true"/>
						  </div>  </div> 
				
						
							
							  <form:hidden path="Id"/>
						  
						      <!-- UPLOAD POP UP STARTS-->
                           
                          <%--     <c:if test="${!empty docs }">
						  	<c:forEach items="${docs}" var="document" varStatus="loop">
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
						             </div>
						           
						           </div>
						         </div>
                             </div>
						  	
						  	</c:forEach>
						  
						  </c:if>  
						   --%>
						   
						        	  
						  <c:if test="${!empty docs }">
						  	<c:forEach items="${docs}" var="document" varStatus="loop">
						  		<%-- ${document.doc_type }  ${document.file_name }  --%>
						  		
						  		<c:set var="name" value="${document.file_name}"></c:set>
						  		<c:set value="${fn:substringAfter(name, '.')}" var="final2"></c:set>
						  		
						  		
						  		
						   <div class="form-group" id="hide_${document.id}"> 
						  		<!-- <div class="form-group" >   -->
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
					               </a>
			       		   <img src="<c:url value="/resources/images/delete_icon.png" ></c:url>" class="img-thumbnail dialog_delete"  id="${document.id}"  alt="" width="30" height="30" style="max-width: inherit;">
					              
<%-- 					          			 <img src="<c:url value="/resources/images/view.png"></c:url>" class="img-thumbnail" alt="" width="30" height="30" style="max-width: inherit;">
 --%>					       		  
					       		   
					       		   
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
						  
						  
						  
						   
						 <!--   ADD-MORE POP-UP LINK STARTS-->
						 
						  <div class="form-group text-center"> 
						
				 	  <!-- Icon -->
						
					              <a href="#" id="pop"  id="addmore"> 
					                       
					                  <!--    <button id="addmore" type="button">ADD MORE</button>  -->
					                 						    Add More Documents
 				       		   </a>
					   
						  </div>
					
					
					
				
					
					
					    <!--   ADD-MORE POP-UP LINK ENDS-->
						
							
						   <div class="form-group lg-inp">  
						    <label class="col-sm-4 col-xs-12" for="">Remarks</label>  
						    <div class="col-sm-5 col-xs-10"><form:textarea path="remarks" class="form-control lg-inp " id="remarks"></form:textarea>  
						  </div></div> 
					
						
						 
					
						  
						   <div class="form-group lg-inp">  
						<label class="col-sm-4 col-xs-12" for="">Last Updated Details</label> 
						    <div class="col-sm-5 col-xs-10"><form:textarea class="form-control lg-inp" id="remarks" path="remark_details" readonly="true"></form:textarea>  
						  </div></div> 
					
					
			<%-- 			  
						   <div class="form-group lg-inp">  
						<label class="col-sm-4 col-xs-12" for="">Last Updated Details</label> 
						    <div class="col-sm-5 col-xs-10"><form:textarea class="form-control lg-inp" id="remarks" path="remark_details" readonly="true"></form:textarea>  
						  </div></div> 
						   --%>
						  
						  
						  
<%-- 					    <form:hidden path="remark_details" value="Officer:${username} Date:${date}"/>
						
 --%>						
					
						  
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
	     <form:form commandName="applicantinfo">  
	     
	     
	   <!--   APPENDING -->
	     	<div class="invoice_template_append"></div>
	     
	     						    <div class="form-group text-center">
	     						<button type="button" class="btn btn-primary rectborder inv_print_pop" id="inv_print"> Print </button>
						    	<button type="button" class="btn btn-primary rectborder inv_revi_email" id="rev_email" data-id="new_${id }" > Send Email</button>
								<button type="submit" class="btn btn-primary rectborder" id="submit_reev_inv_pop" data-id="${id}">Submit</button>
								<button type="button" class="btn btn-primary rectborder" id="cancel_reevidence" >Close</button>							</div>  		
		    </form:form>  	
	     </div>      
            </div>
        </div>
        </div>
        </div>
        <!-- <div class="modal-footer">
          <button type="button" class="btn btn-default" data-dismiss="modal">Close</button>
        </div> -->
      </div>
      
      
      
      <form:hidden path="" id="visa-type"/>
                               
                             
						
						    <%--  <form:hidden path="paymentinfo.processing_fee"/> --%>
						
						    <div class="form-group text-center">
							  <!-- <button type="submit" class="btn btn-primary rectborder">Preview</button> -->
<!-- 							  <button type="submit" class="btn btn-primary rectborder show_invoice_template" id="showmodal">Generate Invoice</button> 
 -->
  <button type="submit" class="btn btn-primary rectborder show_revevedence_invoice_template" id="showmodal_${id }" data-toggle="modal" data-target="#myModal123"> Generate Invoice</button> 
							 												 							 
 <a href="javascript:history.go(-1)">
                          
                          <button type="button" class="btn btn-primary rectborder" id="">Cancel</button>
                          </a>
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
						             
						         
					

                            <form:form action="${pageContext.request.contextPath}/reevidence/checkavailability/reevidence/addmore/${id}" method="post"  enctype="multipart/form-data"   >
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
				
<div id="editor"></div>		 
				             <div class="form-group text-center">
				                 
				              <button type="submit" class="btn btn-primary rectborder"   >Submit</button>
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
