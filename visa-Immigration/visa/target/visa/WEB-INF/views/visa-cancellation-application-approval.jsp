<%@ taglib uri="http://www.springframework.org/tags/form" prefix="form" %>
<%@ taglib uri="http://www.springframework.org/tags" prefix="spring" %> 
<%@ taglib uri="http://tiles.apache.org/tags-tiles" prefix="tiles" %>
 <%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
 <%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
 <%@ taglib uri = "http://java.sun.com/jsp/jstl/functions" prefix = "fn" %>
 

<tiles:insertDefinition name="innerTemplate">
    <tiles:putAttribute name="body"> 
 
 
 <!--main body part starts-->
    <div class="container">  	
    <div class="maindiv">    
		    <div class="panel panel-default panel-style">  
		      
		      <div class="panel-body">  
		    
			    <div class="tbll">
					<h1>VISA CANCELLATION - DIRECTOR APPROVAL</h1>  
					<br/><br/>
					
					    <form:form action="${pageContext.request.contextPath}/cancel/application/${id}/${status}/${rid}/preview?visaid=${visaid}&passid=${passid}" method="post" commandName="cancellinfo">
					    <div class="form-class-nw" >

					    <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="visa-no">Visa Number</label>  
						    <div class="col-sm-5 col-xs-10"><form:input type="text" class="form-control" id="visa-no" value="${visainfo.visa_number}"  path="" readonly="true"/>  
						  </div> </div>

						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="passportno">Passport Number</label>  
						    <div class="col-sm-5 col-xs-10"><form:input type="text" class="form-control" id="passportno" value="${passport_info.passport_num}" path="" readonly="true"/>  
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
						    <div class="col-sm-5 col-xs-10"><form:input type="text" class="form-control" id="sname" value="${passport_info.sur_name}" path="" readonly="true"/>  
						  </div></div> 
						  
                          
						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="fname">First Name</label>  
						    <div class="col-sm-5 col-xs-10"><form:input type="text" class="form-control" id="fname" value="${passport_info.first_name}" path="" readonly="true"/></div></div>  
						    

						    <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="mname">Middle Name</label>  
						    <div class="col-sm-5 col-xs-10"><form:input type="text" class="form-control" id="mname" value="${passport_info.middle_name}" path="" readonly="true"/>  
						  </div> </div>
						  

						<%--   <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="">Date of Birth</label>  
						   
						    <div class="col-sm-5 col-xs-10"><div class='date' id='datetimepicker1'>
			                    <form:input type='text' class="form-control datepicker" path="" value="${applicant.passport_info.dob}" readonly="true"/>
			                  
		                    </div></div>
						  </div>  --%>
						  
						  <div class="form-group lg-inp">  
						    <label class="col-sm-4 col-xs-12" for="addr">Address</label>  
						   <div class="col-sm-5 col-xs-10"> <textarea class="form-control lg-inp" id="addr" readonly="true">${passport_info.address}</textarea>
						  </div></div> 
						  <br/>

						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="phno">Phone Number</label>  
						    <div class="col-sm-5 col-xs-10"><form:input type="text" class="form-control" id="phno" value="${applicant.phone}" path="" readonly="true"/>   
						  </div></div> 
						  

						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="emailid">Email ID</label>   
						    <div class="col-sm-5 col-xs-10"><form:input type="email" class="form-control" id="emailid" value="${applicant.email}" path="" readonly="true"/>  
						  </div></div> 
						  

						 <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="phno">Gender</label>  
						    <div class="col-sm-5 col-xs-10"><form:input type="text" class="form-control" id="gendr" path="" value="${passport_info.gender}" readonly="true"/>  
						  </div></div>
						  
						  <fmt:formatDate value="${applicant.passport_info.dob}" pattern="dd-MMM-yyyy" var="dob" />
										 
						<div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="dob">Date of Birth</label>  
						 	    <div class="col-sm-5 col-xs-10"><div class='date' id='datetimepicker1'>
			                    <form:input value="${dob}" path=""  type="text"  class="form-control" id="" readonly="true" />
			                 
		                    </div></div>
						  </div>  
						  

						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="nationality">Nationality</label>  
						    <div class="col-sm-5 col-xs-10"><form:input type="text" class="form-control" id="nationality" value="${passport_info.nationality}" path="" readonly="true"/>  
						  </div> </div>
						  

					
							<div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="visa-type">Visa Type</label>   
						     <div class="col-sm-5 col-xs-10"><form:input type="text" path=""  value="${visainfo.visa_type}" class="form-control " id="visa-type" readonly="true" /></div>  
						  </div> 
						  
						  <%-- <form:hidden path="visainfo.visa_type"/> --%>
						  

<div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="visa-type">Classification</label>   
						     <div class="col-sm-5 col-xs-10"><form:input type="text" path=""  value="${visainfo.classification}" class="form-control" id="visa-type" readonly="true" /></div>  
						  </div> 
						  
<%-- 						<form:hidden path="visainfo.visa_type" value="${applicant.visainfo.classification}"/>
 --%>			


						   <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="categry">Category</label>  
						     <div class="col-sm-5 col-xs-10"><form:input type="text" path="" value="${category }" class="form-control" id="categry" readonly="true"/></div>  
						  </div>
						  
                          <form:hidden path="visa_id" value="${cancellinfo.visa_id }"/>
                          <form:hidden path="passport_id" value="${cancellinfo.passport_id }"/>
					      <form:hidden path="applicant_id" value="${cancellinfo.applicant_id }"/>
										
						  
						  
						    <fmt:formatDate value="${applicant.arrival_date}" pattern="dd-MMM-yyyy" var="arivaldate" />
						     <fmt:formatDate value="${applicant.departure_date}" pattern="dd-MMM-yyyy" var="departuredate" />
						     
						    <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="arrival-calnd-date">Arrival</label>  
						 
						    <div class="col-sm-5 col-xs-10"><div class='date' id='datetimepicker1'>
			                    <%-- <form:input type='text' class="form-control datepicker" value="${applicant.arrival_date}" path=""/> --%>
			                 
			                    <form:input type='text' value="${arivaldate}" path=""  class="form-control " readonly="true" />
		                    </div></div>
						  </div> 
						  
						<c:if test="${! empty visainfo.duration}">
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
							
						<c:when test="${dur>12 }">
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
						
						<%--   <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="Departure-calnd-date">Departure</label>  
						
						    <div class="col-sm-5 col-xs-10"><div class='date' id='datetimepicker1'>
			                    <form:input type='text' class="form-control datepicker" value="${applicant.departure_date}" path=""/>
			                   <form:input type='text' value="${departuredate}" path=""  class="form-control " readonly="true"/>
		                    </div></div> 
						  </div>  --%>
						  
						  
						  <fmt:formatDate value="${visainfo.issued_date }" pattern="dd-MMM-yyyy" var="parivaldate" />
						     <fmt:formatDate value="${visainfo.expiry_date }" pattern="dd-MMM-yyyy" var="pdeparturedate" />
						     
						  
						  	   <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="date-visa-issued"> Visa Issued Date</label>  
						   
						    <div class="col-sm-5 col-xs-10"><div class='date' id='datetimepicker1'><!-- <div class='date' id='datetimepicker1'>  -->
			                    <form:input value="${parivaldate }" path="" type='text' class="form-control "  readonly="true"/>  <!-- id="date-visa-issued"  -->
			                </div></div>
						  </div> 
                             
						   <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="visa-exp-date">Visa Expiry Date</label>  
						   
						    <div class="col-sm-5 col-xs-10"><div class='date' id='datetimepicker1'>
			                    <form:input type='text' value="${pdeparturedate}"  path=""  class="form-control" readonly="true" /> <!-- id="visa-exp-date" -->
			                </div></div>
						  </div> 
						  
						  

						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="">Visa Cancellation Request Date</label>  
						   
						    <div class="col-sm-5 col-xs-10"><div class='date' id='datetimepicker1'>
			                    <form:input type='text' class="form-control" path="cancel_requestdate" readonly="true"/>
			                   <!--  <span class="input-group-addon"><span class="glyphicon glyphicon-calendar"></span>
			                    </span> -->
		                    </div></div>
						  </div> 



						   <div class="form-group lg-inp">  
						    <label class="col-sm-4 col-xs-12" for="">Reason For Visa Cancellation</label>  
						    <div class="col-sm-5 col-xs-10"><form:textarea class="form-control lg-inp" id="" path="reason" readonly="true"/>  
						  </div></div> 


						   <%-- <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="client-dept-sponsr">Client/Dept./Sponsor Name</label>  
						    <div class="col-sm-5 col-xs-10"><form:input type="text" class="form-control" id="client-dept-sponsr"  value="${applicant.sponsor_name}" path="" readonly="true"/>  
						  </div> </div> --%>

						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="officer-name">Officer Name</label>  <!-- value="${username}" -->
						   <div class="col-sm-5 col-xs-10"> <form:input type="text" class="form-control" id="officer-name"  readonly="true" path="officer_name"/>  
						  </div> </div>  
						<%--   
						   <!--  CHANGING OFFICER-NAME -->
						  
			 			  	<c:if test="${!empty username }">
				 
		                    <c:forEach items="${username}" var="username" varStatus="loop">	
						  
                             </c:forEach>
                             </c:if>


						   <div class="form-group">  
						   <label class="col-sm-4 col-xs-12" for="officer-name">Officer Name</label>  
						   <div class="col-sm-5 col-xs-10"> <form:select value="${username}" path="officer_name" class="form-control">
						   
						     <form:option style="color:red"  value="${username1}" /> 
						    <c:if test="${!empty username }">
				 
				            <c:forEach items="${username}" var="username" varStatus="loop">	
				 	      
				 	 
				 	     
                           <form:option value="${username.name}" id="${loop.index }" />
                           
                           </c:forEach>
                            </c:if>
                            </form:select>						  

						  </div> </div> 
						  
						   --%>


						   <div class="form-group" id="divDOB">  
						    <label class="col-sm-4 col-xs-12" for="cancel_date">Date of Cancellation</label>  
						   
						    <div class="col-sm-5 col-xs-10"><div class='date' id='datetimepicker1'>
			                 <form:input type='text' id="cancel_date" class="form-control datepicker_exp" path="cancelled_date" readonly="true"/>
			                    <!-- <span class="input-group-addon"><span class="glyphicon glyphicon-calendar"></span>
			                    </span> -->
		                    </div></div>
						  </div> 
<%-- 
						  <div class="form-group bg-backgrnd">  
						   <label class="col-sm-4 col-xs-12" for="">Blacklist Visa</label>  
						   <div class="col-sm-5 col-xs-10"><form:select class="form-control " path="" value="${applicant.passport_info.is_blacklisted}" id="" >
							    <form:option value="1">Yes</form:option>
							    <form:option value="0">No</form:option>							  
							 </form:select> </div>
						  </div>  --%>
						  
						  <div class="form-group bg-backgrnd">  
						   <label class="col-sm-4 col-xs-12" for="director_approval">Director Approval</label>  
						   <div class="col-sm-5 col-xs-10"><form:select class="form-control"  path="director_approve" id="director_approval" >
							    <form:option value="0">Approve</form:option>
							    <form:option value="1">Reject</form:option>	
							    <%-- <form:option value="2">Need Further Details</form:option> --%>						  
							 </form:select> </div>
						  </div> 
						  
						   <%--  <div class="form-group lg-inp" id="reason" style="color: red;">  
						    <label class="col-sm-4 col-xs-12" for="resn">Reason<span class="required">*</span></label>  
						    <div class="col-sm-5 col-xs-10"><form:textarea class="form-control lg-inp" id="resn" path="dir_reason"></form:textarea>  
						  </div></div> --%>
						  
						   <div id="err" style="color: red;" align="center"></div>
						   <div class="form-group lg-inp" id="reason"  style="color: red;" >  
						    <label class="col-sm-4 col-xs-12" for="resn">Reason<span class="required"> *</span></label>  
						    <div class="col-sm-5 col-xs-10"><form:textarea class="form-control lg-inp" id="resn" path="dir_reason"></form:textarea>  
						  </div></div> 

						  
						   <div class="form-group lg-inp">  
						    <label class="col-sm-4 col-xs-12" for="">Remarks</label>  
						    <div class="col-sm-5 col-xs-10"><form:textarea class="form-control lg-inp" id="remarks"  path="remarks"/>
						  </div></div> 
						  
						  
						<div class="form-group lg-inp">  
						<label class="col-sm-4 col-xs-12" for="">Last Updated Details</label> 
						    <div class="col-sm-5 col-xs-10"><form:textarea class="form-control lg-inp" path="remark_details" readonly="true"></form:textarea>  
						  </div></div> 
						  
						 	    
						 	      <form:hidden path="Id"/>
						 	    		
						 <!-- PREVIOUS DOCUMENTS VIEW -->
						 
						 <div class="form-group" align="center" ><label class="form-control preview-style"  style="color: #263c75"    for="">Previous Documents</label> </div>
						 
						 
							<%--   <c:if test="${!empty pdocuments }">
						  	<c:forEach items="${pdocuments}" var="document" varStatus="loop">
						  		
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
						             
						              
						             </div>
						           
						           </div>
						         </div>
                             </div>
						  	
						  	</c:forEach>
						  
						  </c:if> 
						  
						 --%>
		
						 
						  	<c:if test="${!empty pdocuments }">
						  	<c:forEach items="${pdocuments}" var="document" varStatus="loop">
						  		<%-- ${document.doc_type }  ${document.file_name }  --%>
						  		
						  		
						  	<c:set var="name" value="${document.file_name}"></c:set>
						  	<c:set value="${fn:substringAfter(name, '.')}" var="final2"></c:set>
						  		
						  		
							<div class="form-group">  
						   <label class="col-sm-4 col-xs-12" for="pay-receipt"> ${document.doc_type }</label>  
						    <div class="col-sm-5 col-xs-10"><form:input type="text" path="" value="${ document.file_name}" class="form-control " id="pay-receipt" readonly="true"/>  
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


					 <div class="form-group" align="center" ><label class="form-control preview-style"  style="color: #263c75"    for="">Cancel Documents</label> </div>


                               
						       <!-- UPLOAD POP UP STARTS-->
                          
                           
                        <%--       <c:if test="${!empty documents }">
                              
                             
                              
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
						  
						  
						 	  <c:if test="${!empty documents }">
						  	<c:forEach items="${documents}" var="document" varStatus="loop">
						  		<%-- ${document.doc_type }  ${document.file_name }  --%>
						  		
						  		<c:set var="name" value="${document.file_name}"></c:set>
						  		<c:set value="${fn:substringAfter(name, '.')}" var="final2"></c:set>
						  		
						  		
						  		<div class="form-group">  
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
						  
					              <%-- <a href="#" id="pop_${loop.index }"> 
					          			 <img src="<c:url value="/resources/images/view.png"></c:url>" class="img-thumbnail" alt="" width="30" height="30" style="max-width: inherit;">
					       		   </a>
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
						  
						  
						<br/>
						    <div class="form-group text-center">
							  <button type="submit" class="btn btn-primary rectborder" id="pre">Preview</button>
							
							<button type="button" class="btn btn-primary rectborder" id="cancelcan2">Cancel</button>    			    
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