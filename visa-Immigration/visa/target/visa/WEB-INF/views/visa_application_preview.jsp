<%@ taglib uri="http://tiles.apache.org/tags-tiles" prefix="tiles" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://www.springframework.org/tags/form" prefix="form" %>
<%@ taglib uri="http://www.springframework.org/tags" prefix="spring" %> 
<%@ taglib uri = "http://java.sun.com/jsp/jstl/functions" prefix = "fn" %>

<tiles:insertDefinition name="innerTemplate">
    <tiles:putAttribute name="body">
    
  
    <!--main body part starts-->
    <div class="container">  	   
    <div class="maindiv"> 
		    <div class="panel panel-default panel-style">  
		      
		      <div class="panel-body panel-border-black"> 
		    
			    <div class="tbll">
					<h1>VISA APPLICATION</h1>  
					<br/>
					<br/>
					
				
						  
					    <form:form action="${pageContext.request.contextPath}/visa/applynew/preview/submit" method="post" commandName="applicantbean">  
					    <div class="form-class-nw" >
					    
					     <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="visa-rq-received">Visa Request Received</label>  
						     <div class="col-sm-5 col-xs-10"><div class='' id=''>
			                    <form:input type='text' path="visainfo.request_date" class="form-control preview-style" readonly="true" />
			                    
		                    </div></div>
						  </div> 
						  
						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="passportno">Passport Number</label>  
						     <div class="col-sm-5 col-xs-10"><form:input type="text"  path="passport_info.passport_num" class="form-control preview-style" id="passportno" readonly="true"/></div>  
						  </div> 
						  
                          
                          <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="sname">Surname</label>  
						     <div class="col-sm-5 col-xs-10"><form:input type="text" path="passport_info.sur_name" class="form-control preview-style" id="sname" readonly="true"/> </div> 
						  </div> 
						  

						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="fname">First Name</label>  
						     <div class="col-sm-5 col-xs-10"><form:input type="text" path="passport_info.first_name" class="form-control preview-style" id="fname" readonly="true"/></div> </div> 
						    

						    <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="mname">Middle Name</label>  
						     <div class="col-sm-5 col-xs-10"><form:input type="text" path="passport_info.middle_name" class="form-control preview-style" id="mname" readonly="true"/></div>  
						  </div> 
						  
						 
						  <div class="form-group lg-inp">  
						    <label class="col-sm-4 col-xs-12" for="addr">Address</label>  
						     <div class="col-sm-5 col-xs-10"><form:textarea path="passport_info.address" class="form-control lg-inp preview-style" id="addr" readonly="true"></form:textarea></div>  
						  </div> 
						  <br/>

						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="phno">Phone Number</label>  
						     <div class="col-sm-5 col-xs-10"><form:input type="text" path="phone" class="form-control preview-style" id="phno" readonly="true"/></div>  
						  </div> 
						  

						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="emailid">Email ID</label>   
						     <div class="col-sm-5 col-xs-10"><form:input type="email" path="email" class="form-control preview-style" id="emailid" readonly="true"/></div>  
						  </div> 
						  
						  
				<form:hidden path="passport_info.rev_id"/>
				<form:hidden path="passport_info.app_id"/>
				<form:hidden path="passport_info.id"/>
				<form:hidden path="visainfo.id"/>
				<form:hidden path="passport_info.previous_passid"/>
				<form:hidden path="paymentinfo.id"/>
				<form:hidden path="paymentinfo.total_amount"/>
			    <form:hidden path="paymentinfo.processing_fee"/>
				<form:hidden path="visainfo.director_id"/>
				
				
				

						 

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
						     <div class="col-sm-5 col-xs-10"><form:input type="text" path="passport_info.nationality" class="form-control preview-style" id="nationality" readonly="true"/></div>  
						  </div> 
						  
                        
                        <div class="form-group">
                            <label class="col-sm-4 col-xs-12" for="dob">Passport Issued Date</label>
                            <div class="col-sm-5 col-xs-10"><div class='date' id='datetimepicker1'>
                               <form:input type='text' class="form-control preview-style" path="passport_info.passport_issueddate" id="pass_issue" readonly="true" />

                            </div></div>
                          </div>
					
					
					   <div class="form-group">
                            <label class="col-sm-4 col-xs-12" for="dob">Passport Expiry Date</label>
                            <div class="col-sm-5 col-xs-10"><div class='date' id='datetimepicker1'>
                               <form:input type='text' class="form-control preview-style" path="passport_info.passport_expirydate" id="pass_expiry" readonly="true" />

                            </div></div>
                          </div>
					
							
							<div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="visa-type">Visa Type</label>   
						     <div class="col-sm-5 col-xs-10"><form:input type="text" path="visainfo.visa_type"  value="" class="form-control preview-style" id="visa-type" readonly="true" /></div>  
						  </div> 
						  
						 <%--  <form:hidden path="visainfo.visa_type"/> --%>
						  <form:hidden path="Id"/>



						
						  
						  
						   <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="categry">Category</label>  
						     <div class="col-sm-5 col-xs-10"><form:input type="text" path="" value="${category}" class="form-control preview-style" id="categry" readonly="true"/></div>  
						  </div> 
						  <form:hidden path="passport_info.country_name"/>
						  <form:hidden path="visainfo.category"/>

				


							<div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="visa-type">Classification</label>   
						     <div class="col-sm-5 col-xs-10"><form:input type="text" path="visainfo.classification"  value="" class="form-control preview-style" id="visa-type" readonly="true" /></div>  
						  </div> 
						  

                                          


						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="arrival-calnd-date">Arrival</label>  
						     <div class="col-sm-5 col-xs-10"><div class='' id=''>
			                    <form:input type='text' path="arrival_date" class="form-control preview-style" readonly="true"/>
			                   
		                    </div></div>
						  </div> 
						  
	                      
	                      
	                      
	                      
							<!-- Duration -->
						    <%-- 	<c:out value="${applicantbean.visainfo.duration_type}"></c:out>
							<c:out value="${applicantbean.visainfo.duration}"></c:out> --%>
							
							<form:hidden path="visainfo.duration" value="${applicantbean.visainfo.duration}"/>
							
							<form:hidden path="visainfo.duration_type" value="${applicantbean.visainfo.duration_type}"/>
							<c:set value="${applicantbean.visainfo.duration}" var="dur"></c:set>
								
								
								
								<c:choose>
							<c:when test="${dur == 1}">
							
							
							 <div class="form-group" id="dur_one">  
						    <label class="col-sm-4 col-xs-12" for="duratn1">Duration</label>  
						   <div class="col-sm-5 col-xs-10">
						   <form:input type="text" class="form-control preview-style" id="duratn_one" path="" value="${dur} Month" readonly="true"/>  
						 
							  </div>
							 <!-- <div class="col-sm-5 col-xs-10"><input  type="text" class="form-control preview-style" style="display:none" id="duratn2"/></div> -->
						  </div> 
							
							</c:when>
							
							
							<c:when test="${dur==12 }">
							<%-- 	<c:set value="${dur/12 }" var="year"></c:set>
							
							<c:set value="${fn:substringBefore(year, '.')}" var="final1"></c:set>
							 --%>
							
							 <div class="form-group" id="dur_one">  
						    <label class="col-sm-4 col-xs-12" for="duratn1">Duration</label>  
						   <div class="col-sm-5 col-xs-10">
						   <form:input type="text" class="form-control preview-style" id="duratn_one" path="" value="${dur} Months" readonly="true"/>  
						 
							  </div>
							 <!-- <div class="col-sm-5 col-xs-10"><input  type="text" class="form-control preview-style" style="display:none" id="duratn2"/></div> -->
						  </div> 
							
							
							
							</c:when>
							
							<c:when test="${dur>12 && type == 0}">
							<c:set value="${dur/12 }" var="year"></c:set>
							<%-- <c:out value="${year }"></c:out> --%>
							<c:set value="${fn:substringBefore(year, '.')}" var="final1"></c:set>
							<%-- <c:out value="${final1 }"></c:out> --%>
							
							
							
							 <div class="form-group" id="dur_one">  
						    <label class="col-sm-4 col-xs-12" for="duratn1">Duration</label>  
						   <div class="col-sm-5 col-xs-10">
						   <form:input type="text" class="form-control preview-style" id="duratn_one" path="" value="${final1} Years" readonly="true"/>  
						 
							  </div>
							 <!-- <div class="col-sm-5 col-xs-10"><input  type="text" class="form-control preview-style" style="display:none" id="duratn2"/></div> -->
						  </div> 
							
							
							
							</c:when>
							
							<c:when test="${dur>12 && type == 1 }">
							<%-- <c:set value="${dur/12 }" var="year"></c:set>
							
							<c:set value="${fn:substringBefore(year, '.')}" var="final1"></c:set> --%>
							
							
							
							
							 <div class="form-group" id="dur_one">  
						    <label class="col-sm-4 col-xs-12" for="duratn1">Duration</label>  
						   <div class="col-sm-5 col-xs-10">
						   <form:input type="text" class="form-control preview-style" id="duratn_one" path="" value="${dur} Months" readonly="true"/>  
						 
							  </div>
							 <!-- <div class="col-sm-5 col-xs-10"><input  type="text" class="form-control preview-style" style="display:none" id="duratn2"/></div> -->
						  </div> 
							
							
							
							</c:when>
							
							
							
							<c:otherwise>
							  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="duratn1">Duration</label>  
						   <div class="col-sm-5 col-xs-10">
						   <form:input type="text" class="form-control preview-style" id="" path="" value="${dur} Months" readonly="true"/>  
						  
							  </div>
							 <!-- <div class="col-sm-5 col-xs-10"><input  type="text" class="form-control preview-style" style="display:none" id="duratn2"/></div> -->
						  </div> 
							</c:otherwise>
							</c:choose>
							
	 							<form:hidden path="create_date"/>
	 
							 <form:hidden path="visainfo.duration"/>
							 <form:hidden path="visainfo.duration_type"/>
							 <form:hidden path="visainfo.months"/>
							 
							 
							 
						<%--   <div style="" class="form-group sel-icon-hide" id="durp">  	
							 <label class="col-sm-4 col-xs-12" ></label>
							 <div style="" class="col-sm-2 col-xs-10 splitt" ><form:input class="form-control  preview-style" id="duratn2" type="text" path="" readonly="true" /></div>
						     <div style="" class="col-sm-2 col-xs-10 splitt" ><form:select class="form-control preview-style" path="">
						     <form:option value="">Years</form:option>	
							 <form:option value="">Months</form:option>						    					  				    					  
							</form:select>
						  </div> </div>  --%>
							 

						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="Departure-calnd-date">Expiry Date</label>  
						     <div class="col-sm-5 col-xs-10"><div class='' id=''>
			                    <form:input type='text' path="departure_date" class="form-control preview-style" readonly="true" />
			                    
		                    </div> </div>
						  </div> 
						  

						 <%--  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="visa-rq-received">Visa Request Received</label>  
						     <div class="col-sm-5 col-xs-10"><div class='' id=''>
			                    <form:input type='text' path="visainfo.request_date" class="form-control preview-style" readonly="true" />
			                    
		                    </div></div>
						  </div>  --%>
						  
						   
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
						  
						  
						  
						  
                            <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="nationality">Client/Dept./Sponsor Name</label>  
						    <div class="col-sm-5 col-xs-10">
						    	<div class="col-sm-6 col-xs-8 nation_name">
   									 <form:input type="text" class="form-control preview-style" id="sponsor_name" path="sponsor_name" readonly="true" />
                                  </div>
						    </div>   
						   	
						  </div>
						  <c:if test="${applicantbean.sponsor_name=='Other' }">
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
                                  
                                  <c:if test="${applicantbean.sponsor_name=='Other' }">
						    	<div class="col-sm-6 col-xs-4" id="spp">
						             <form:input type="text" class="form-control preview-style" id="sponsor_other" path="sponsor_other" readonly="true"  />
						    	</div>
						    	</c:if>
						    </div>    <!-- onblur="this.value=removeSpaces(this.value)" -->
						   	
						  </div> --%>
 

                           <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="client-dept-sponsr">Officer Name</label>  
						     <div class="col-sm-5 col-xs-10"><form:input type="text" path="officer_name" class="form-control preview-style" id="client-dept-sponsr" readonly="true"/>  
						  </div> </div>
						  


						  <div class="form-group lg-inp">  
						    <label class="col-sm-4 col-xs-12" for="remarks">Remarks</label>  
						     <div class="col-sm-5 col-xs-10"><form:textarea path="remarks" class="form-control lg-inp preview-style" id="remarks" readonly="true"></form:textarea> </div> 
						  </div> 
						
						
						
						  <div class="form-group lg-inp">  
						    <label class="col-sm-4 col-xs-12" for="remarks">Last Updated Details</label>  
						     <div class="col-sm-5 col-xs-10"><form:textarea path="remark_details" class="form-control lg-inp preview-style" id="remarks" readonly="true"></form:textarea> </div> 
						  </div> 
						
						
						
						<c:set value="${sav_id }" var="sid"></c:set>
						<%-- <form:hidden path="" value="${sav_id}" id="sav"/> --%>
						<input type="hidden" value="${sav_id }" id="sav">
					<%-- 	 <c:out value="${sav_id}"></c:out>
 --%>						
						    <div class="form-group text-center">
							  <button type="submit" class="btn btn-primary rectborder">Submit</button>
 				   			  <button type="button" id="edit_preview22" onclick="window.location.href='/visa/visa/applynew/${sav_id}'"  class="btn btn-primary rectborder"> Edit </button>     <%-- 	onclick="window.location.href='/visa/visa/applynew/${sav_id}'"		    
 --%>
 
 
 
 
 
                    <!--    <a href="javascript:history.go(-1)">
                   
                          
                          <button type="button" class="btn btn-primary rectborder">Edit</button>
                          </a> 
                           -->
                          
                          
                          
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