<%@ taglib uri="http://tiles.apache.org/tags-tiles" prefix="tiles" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://www.springframework.org/tags/form" prefix="form" %>
<%@ taglib uri="http://www.springframework.org/tags" prefix="spring" %> 
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>

<tiles:insertDefinition name="innerTemplate">
    <tiles:putAttribute name="body">
    	 <!--main body part starts-->
    	<div class="container">  	 
        	<div class="maindiv">
        		<div class="panel panel-default panel-style">  
		      		<div class="panel-body">
		      			<div class="tbll">
		      				<h1> VIEW BLACKLISTED VISITOR</h1>  
							<br/><br/>
								<form:form action="" method="get" commandName="blacklistInfo" enctype="multipart/form-data">
									<div class="form-class-nw" >
										
										<!-- Field Passport Number -->
                         				<div class="form-group"> 
                         					<div id="passport_num_error" class="error_cus" style="color: red;" align="center">Invalid Passport Number.</div> 
						    				 <label class="col-sm-4 col-xs-12" for="passport_num"> Passport Number </label>  
						   					 <div class="col-sm-5 col-xs-10">
						   					 	<form:input type="text" class="form-control" id="bk_passport_num"  path="passport_num" readonly="true"/>
						   					 </div> 
						   				</div><!--  Field Passport Number Ends -->
						   				
						   				<!-- Field Nationality  -->
						  				<div class="form-group">
						  					<div id="nation_name_error" class="error_cus" style="color: red;" align="center">Enter Nationality </div>  
						   					 <label class="col-sm-4 col-xs-12" for="nationality">Nationality</label>   
						   					 <%-- <div class="col-sm-5 col-xs-10">
						   					 	<form:input type="text" class="form-control " id="nationality" path="nationality"/>
						    			 	</div>  --%>
						    			 	<div class="col-sm-5 col-xs-10">
						    					<div class="col-sm-8 col-xs-8 nation_name">
   									 				<form:input type="text"  class="form-control ui-autocomplete-input" path="countryName" id="countryname" autocomplete="off" readonly="true"/>  <!--countryname nationality autocomplete="off" -->
						    					</div>
						    					<div class="col-sm-4 col-xs-4 nation_code">
						             				<form:input type="text"   class="form-control" path="nationality" id="nationality" readonly="true"/>
						    					</div>
						    				</div>
						 				 </div><!-- Field Nationality Ends  --> 
						 				 
						 				 <!-- SurName  -->
						 				 <div class="form-group">
						  					<div id="name_error" class="error_cus" style="color: red;" align="center">Enter Sur Name </div>  
						   					 <label class="col-sm-4 col-xs-12" for="surname">Surname</label>   
						   					 <div class="col-sm-5 col-xs-10">
						   					 	<form:input type="text" class="form-control " id="surname" path="surname" readonly="true"/>
						    			 	</div> 
						 				 </div><!-- SurName Ends -->
						 				 
						 				  <!-- First name  -->
						 				 <div class="form-group">
						  					<div id="first_name_error" class="error_cus" style="color: red;" align="center">Enter First Name </div>  
						   					 <label class="col-sm-4 col-xs-12" for="firstName">First Name</label>   
						   					 <div class="col-sm-5 col-xs-10">
						   					 	<form:input type="text" class="form-control " id="firstName" path="firstName" readonly="true"/>
						    			 	</div> 
						 				 </div><!-- First name Ends -->
						 				 
						 				 <!-- Middle name  -->
						 				 <div class="form-group">
						 				 	<div id="middle_name_error" class="error_cus" style="color: red;" align="center">Enter Middle Name </div>  
						 				 
						   					 <label class="col-sm-4 col-xs-12" for="middleName">Middle Name</label>   
						   					 <div class="col-sm-5 col-xs-10">
						   					 	<form:input type="text" class="form-control " id="middleName" path="middleName" readonly="true"/>
						    			 	</div> 
						 				 </div><!-- Middle name Ends -->
						 				 
						 				  <!-- Gender  -->
						 				 <div class="form-group">
						 				 	<div id="middle_name_error" class="error_cus" style="color: red;" align="center">select Gender </div>  
						 				 
						   					 <label class="col-sm-4 col-xs-12" for="gender">Gender</label>   
						   					  <div class="col-sm-5 col-xs-10"><form:select class="form-control"  id="gendr" path="gender" readonly="true">
						   <form:option value="no" >select</form:option> 
							    <form:option value="Male">Male</form:option>
							    <form:option value="Female">Female</form:option>
							     <form:option value="Others">Others</form:option>	 				  
							 </form:select></div>
						 				 </div>
						 				 <!-- DBO  -->
						 				 <div class="form-group">
						 				 	<div id="dob_error" class="error_cus" style="color: red;" align="center">Enter Date Of Birth</div>  
						 				 
						   					 <label class="col-sm-4 col-xs-12" for="dob">Date Of Birth</label>   
						   					 <div class="col-sm-5 col-xs-10">
						   					 	<form:input type="text" class="form-control " id="dob" path="dob" readonly="true"/>
						    			 	</div> 
						 				 </div><!-- DBO Ends -->
						 				 
						 				 <!-- BlackListed Date  -->
						 				 <div id="date_error" class="error_cus" style="color: red;" align="center">Enter Date</div> 
										  	<div class="form-group">  
										    	<label class="col-sm-4 col-xs-12" for="Black_listed_date">BlackListed Date </label>   
										    	<div class="col-sm-5 col-xs-10">
										    		<form:input type="text"  class="form-control datepicker"  id="quantity11" path="blacklisted_date" readonly="true"/>
										     	</div> 
										  </div><!-- BlackListed Date Ends  -->
										  
										  <!-- Remarks  -->
										  <div id="reason_error" class="error_cus" style="color: red;" align="center">Enter Reason</div> 
						  				  <div class="form-group">  
						    					<label class="col-sm-4 col-xs-12" for="Black_listed_reason">BlackListed Reason </label>   
						    					<div class="col-sm-5 col-xs-10">
						    						<form:textarea class="form-control lg-inp" id="reason" path="blacklisted_reason" readonly="true"></form:textarea>
						     					</div> 
						  				  </div><!-- Remarks Ends  --> 
						  				  <br>
						  					<br>
						  					
						  					<c:if test="${!empty blacklistInfo.file_name  }">
						  					 <div id="reason_error" class="error_cus" style="color: red;" align="center">Enter Reason</div> 
						  				  <div class="form-group">  
						    					<label class="col-sm-4 col-xs-12" for="Black_listed_reason">Document </label>   
						    					<div class="col-sm-5 col-xs-10">
						    						<form:input class="form-control" id="blacklist_view_doc" path="file_name" readonly="true"></form:input>
						     					</div> 
<%-- 						     			 <img src="<c:url value="/resources/images/view.png"></c:url>" class="img-thumbnail" alt="" width="30" height="30" style="max-width: inherit;">
 --%>						     			<%-- <a href="#"  data-toggle="modal" data-target="#myModal_${blacklistInfo.id }"> <!-- View Image --> <img src="<c:url value="/resources/images/view.png"></c:url>" class="img-thumbnail" alt="" width="30" height="30" style="max-width: inherit;"></a></td>
						     		 --%>
						     		 <div class="col-sm-2 col-xs-2">
												<a class="passenger_doc" id="blacklist_view_document" href="#"> 
													<img width="30" height="30" style="max-width: inherit;" alt="" data-toggle="modal" data-target="#myModal_${blacklistInfo.id }" class="img-thumbnail" src="/visa/resources/images/view.png">
												</a>
												</div>
						  				  </div>
						  					
						  					
						  		</c:if>
						  					
						  					<!-- Document view starts -->
						  	
						  	<div class="modal fade" id="myModal_${blacklistInfo.id }" tabindex="-1" role="dialog" aria-labelledby="myModalLabel" aria-hidden="true">
						         <div class="modal-dialog" style="width:70%; height:90%">
						           <div class="modal-content"  >
						             <div class="modal-header">
						               <button type="button" class="close" data-dismiss="modal"><span aria-hidden="true">&times;</span><span class="sr-only">Close</span></button>              
						             </div>
						             <div class="modal-body" id="blacklist_view_document_append" ><!-- style="width:100%; height:75%" -->
<%-- 						               <img src="${pageContext.request.contextPath}/resources/images/${blacklistInfo.file_name }" id="imagepreview_${blacklistInfo.id}" style="width:100%;height:300px;">
 --%>						             </div>
						           
						           </div>
						         </div>
                             </div>
						   				<!-- Document view ends	  -->
						   					 
						   					<!--  if blacklisted removed -->
						   					
						   					 <c:if test="${blacklistInfo.status==1 }">
						   					 
						   					 <hr>
						   <div class="form-group" align="center" ><label class="form-control preview-style"  style="color: #263c75" >Removal Details</label> </div>
						   					 
						   					 
						   					 	 <!-- BlackListed Date  -->
						 				 <div id="date_error" class="error_cus" style="color: red;" align="center">Enter Date</div> 
										  	<div class="form-group">  
										    	<label class="col-sm-4 col-xs-12" for="Black_listed_date">BlackList Removed Date </label>   
										    	<div class="col-sm-5 col-xs-10">
										    		<form:input type="text"  class="form-control"  id="quantity11" path="removal_date" readonly="true"/>
										     	</div> 
										  </div><!-- BlackListed Date Ends  -->
										  
										  <!-- Remarks  -->
										  <div id="reason_error" class="error_cus" style="color: red;" align="center">Enter Reason</div> 
						  				  <div class="form-group">  
						    					<label class="col-sm-4 col-xs-12" for="Black_listed_reason">BlackList Removed Reason </label>   
						    					<div class="col-sm-5 col-xs-10">
						    						<form:textarea class="form-control lg-inp" id="reason" path="removal_reason" readonly="true"></form:textarea>
						     					</div> 
						  				  </div><!-- Remarks Ends  --> 
						  				  <br>
						  					<br>
						  					
						  					<c:if test="${!empty blacklistInfo.removal_filename  }">
						  					 <div id="reason_error" class="error_cus" style="color: red;" align="center">Enter Reason</div> 
						  				  <div class="form-group">  
						    					<label class="col-sm-4 col-xs-12" for="Black_listed_reason"> Document of Removal </label>   
						    					<div class="col-sm-5 col-xs-10">
						    						<form:input class="form-control" id="blacklist_doc" path="removal_filename" readonly="true"></form:input>
						     					</div> 
<%-- 						     			<a href="#"  data-toggle="modal" data-target="#myModal_removal_${blacklistInfo.id }"> 
 --%> 						<!-- View Image --> <%-- <img src="<c:url value="/resources/images/view.png"></c:url>" class="img-thumbnail" alt="" width="30" height="30" style="max-width: inherit;"> --%></a>
						     		
						     		<div class="col-sm-2 col-xs-2">
												<a class="passenger_doc" id="blacklist_document" href="#"> 
													<img width="30" height="30" style="max-width: inherit;" alt="" data-toggle="modal" data-target="#myModal_removal_${blacklistInfo.id }" class="img-thumbnail" src="/visa/resources/images/view.png">
												</a>
												</div>
						     		
						  				  </div>
						  					
						  					
						  		</c:if>
						   					<!-- Removal document view starts-->
						   					 
						   	<div class="modal fade" id="myModal_removal_${blacklistInfo.id }" tabindex="-1" role="dialog" aria-labelledby="myModalLabel" aria-hidden="true">
						         <div class="modal-dialog" style="width:70%; height:90%">
						           <div class="modal-content">
						             <div class="modal-header">
						               <button type="button" class="close" data-dismiss="modal"><span aria-hidden="true">&times;</span><span class="sr-only">Close</span></button>              
						             </div>
<!-- 						             <div class="modal-body">
 -->						 <div class="modal-body" id="blacklist_document_append">            
<%--     <img src="${pageContext.request.contextPath}/resources/images/${blacklistInfo.removal_filename }" id="imagepreview_${blacklistInfo.id}" style="width:100%;height:300px;">
 --%>						             </div>
						           
						           </div>
						         </div>
                             </div>
						   						<!-- Removal document view ends--> 
						   					 </c:if>
						   					 
						   					 
						   					<div class="form-group text-center">
												<a href="/visa/admin/list/blacklisted"><button type="button" class="btn btn-primary rectborder">Cancel</button>     </a>  			    
						    				</div>
						   				
									</div><!-- form-class-nw Ends -->
								</form:form><!-- form Ends -->
		      			</div><!-- tbll Ends -->
		      		</div><!-- panel-body Ends -->
		      	</div><!-- panel Ends -->  
        	</div><!-- maindiv Ends -->
        </div><!-- container Ends -->  
        
    
      
	</tiles:putAttribute>
</tiles:insertDefinition>
    