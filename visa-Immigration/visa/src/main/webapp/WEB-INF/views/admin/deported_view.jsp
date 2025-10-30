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
		      				<h1> VIEW DEPORTED VISITOR</h1>  
							<br/><br/>
								<form:form action="" method="get" commandName="deportInfo" enctype="multipart/form-data">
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
   									 				<form:input type="text"  class="form-control ui-autocomplete-input" path="countryName" id="countryname" autocomplete="off" readonly="true"/>
						    					</div>
						    					<div class="col-sm-4 col-xs-4 nation_code">
						             				<form:input type="text"  readonly="true" class="form-control" path="nationality" id="nationality"/>
						    					</div>
						    				</div>
						 				 </div><!-- Field Nationality Ends  --> 
						 				 
						 				 <input type="hidden" value="Business" id="visa-type">
						 				 
						 				 <!-- SurName  -->
						 				 <div class="form-group">
						  					<div id="first_name_error" class="error_cus" style="color: red;" align="center">Enter SurName </div>  
						   					 <label class="col-sm-4 col-xs-12" for="surname">Surname</label>   
						   					 <div class="col-sm-5 col-xs-10">
						   					 	<form:input type="text" class="form-control " id="surname" path="surname" readonly="true"/>
						    			 	</div> 
						 				 </div><!-- SurName Ends -->
						 				 
						 				  <!-- First name  -->
						 				 <div class="form-group">
						  					<div id="name_error" class="error_cus" style="color: red;" align="center">Enter First Name </div>  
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
						 				 
						 				 <!-- Deportation letter issued date  -->
						 				 <div id="date_error" class="error_cus" style="color: red;" align="center">Enter Date</div> 
										  	<div class="form-group">  
										    	<label class="col-sm-4 col-xs-12" for="Black_listed_date">Deportation Letter Issued Date</label>   
										    	<div class="col-sm-5 col-xs-10">
										    		<form:input type="text"  class="form-control"  id="quantity11" path="deportletter_issueddate" readonly="true" />
										     	</div> 
										  </div><!-- Deportation letter issued date Ends  -->
										  
										  	 <!-- Deportation date  -->
						 				 <div id="date_error" class="error_cus" style="color: red;" align="center">Enter Date</div> 
										  	<div class="form-group">  
										    	<label class="col-sm-4 col-xs-12" for="Black_listed_date">Deportation Date </label>   
										    	<div class="col-sm-5 col-xs-10">
										    		<form:input type="text"  class="form-control"  id="quantity111" path="deportation_date" readonly="true" />
										     	</div> 
										  </div><!-- Deportation date Ends  -->
										  
										  
										  
										  <!-- Reason  -->
										  <div id="reason_error" class="error_cus" style="color: red;" align="center">Enter Reason</div> 
						  				  <div class="form-group">  
						    					<label class="col-sm-4 col-xs-12" for="Black_listed_reason">Deported Reason </label>   
						    					<div class="col-sm-5 col-xs-10">
						    						<form:textarea class="form-control lg-inp" id="reason" path="deported_reason" readonly="true"></form:textarea>
						     					</div> 
						  				  </div>
						  				  <br>
						  					<br>
						  				  <!-- Reason Ends  --> 
						  				  
						  				  	  <!-- Remarks  -->
										  <div id="remark_error" class="error_cus" style="color: red;" align="center">Enter Remark</div> 
						  				  <div class="form-group">  
						    					<label class="col-sm-4 col-xs-12" for="Black_listed_reason">Remark</label>   
						    					<div class="col-sm-5 col-xs-10">
						    						<form:textarea class="form-control lg-inp" id="remark" path="remarks" readonly="true"></form:textarea>
						     					</div> 
						  				  </div><!-- Remarks Ends  --> 
						  				  
						  				  
						  				  <br>
						  					<br>
						  						<c:if test="${!empty deportInfo.file_name  }">
						  					 <div id="reason_error" class="error_cus" style="color: red;" align="center">Enter Reason</div> 
						  				  <div class="form-group">  
						    					<label class="col-sm-4 col-xs-12" for="Black_listed_reason">Document </label>   
						    					<div class="col-sm-5 col-xs-10">
						    						<form:input class="form-control" id="deport_view_doc" path="file_name" readonly="true"></form:input>
						     					</div> 
<%-- 						     			 <img src="<c:url value="/resources/images/view.png"></c:url>" class="img-thumbnail" alt="" width="30" height="30" style="max-width: inherit;">
 --%>						     			<%-- <a href="#"  data-toggle="modal" data-target="#myModal_${deportInfo.id }"> <!-- View Image --> <img src="<c:url value="/resources/images/view.png"></c:url>" class="img-thumbnail" alt="" width="30" height="30" style="max-width: inherit;"></a></td>
						     		 --%>
						     		 
						     		 <div class="col-sm-2 col-xs-2">
												<a class="passenger_doc" id="deport_view_document" href="#"> 
													<img width="30" height="30" style="max-width: inherit;" alt="" data-toggle="modal" data-target="#myModal_${deportInfo.id }" class="img-thumbnail" src="/visa/resources/images/view.png">
												</a>
												</div>
						  				  </div>
						  					
						  					
						  		</c:if>
						  					
						  					<!-- Document view starts -->
						  	
						  	<div class="modal fade" id="myModal_${deportInfo.id }" tabindex="-1" role="dialog" aria-labelledby="myModalLabel" aria-hidden="true">
						         <div class="modal-dialog" style="width:70%; height:90%">
						           <div class="modal-content">
						             <div class="modal-header">
						               <button type="button" class="close" data-dismiss="modal"><span aria-hidden="true">&times;</span><span class="sr-only">Close</span></button>              
						             </div>
						             <div class="modal-body" id="deport_view_document_append">
<%-- 						               <img src="${pageContext.request.contextPath}/resources/images/${deportInfo.file_name }" id="imagepreview_${deportInfo.id}" style="width:100%;height:300px;">
 --%>						             </div>
						           
						           </div>
						         </div>
                             </div>
						   				<!-- Document view ends	  -->
						   					 
						   					<!--  if blacklisted removed -->
						   					
						   					 <c:if test="${deportInfo.status==1 }">
						   					 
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
						    					<label class="col-sm-4 col-xs-12" for="Black_listed_reason">Deportation Removed Reason </label>   
						    					<div class="col-sm-5 col-xs-10">
						    						<form:textarea class="form-control lg-inp" id="reason" path="removal_reason" readonly="true"></form:textarea>
						     					</div> 
						  				  </div><!-- Remarks Ends  --> 
						  				  <br>
						  					<br>
						  					
						  					<c:if test="${!empty deportInfo.removal_filename  }">
						  					 <div id="reason_error" class="error_cus" style="color: red;" align="center">Enter Reason</div> 
						  				  <div class="form-group">  
						    					<label class="col-sm-4 col-xs-12" for="Black_listed_reason"> Document of Removal </label>   
						    					<div class="col-sm-5 col-xs-10">
						    						<form:input class="form-control" id="deport_doc" path="removal_filename" readonly="true"></form:input>
						     					</div> 
<%--  							     			<a href="#"  data-toggle="modal" data-target="#myModal_removal_${deportInfo.id }"> <!-- View Image --> <img src="<c:url value="/resources/images/view.png"></c:url>" class="img-thumbnail" alt="" width="30" height="30" style="max-width: inherit;"></a>
 --%>						     		<div class="col-sm-2 col-xs-2">
												<a class="passenger_doc" id="deport_document" href="#"> 
													<img width="30" height="30" style="max-width: inherit;" alt="" data-toggle="modal" data-target="#myModal_removal_${deportInfo.id }" class="img-thumbnail" src="/visa/resources/images/view.png">
												</a>
												</div>
						  				  </div>
						  					
						  					
						  		</c:if>
						   					<!-- Removal document view starts-->
						   					 
						   	<div class="modal fade" id="myModal_removal_${deportInfo.id }" tabindex="-1" role="dialog" aria-labelledby="myModalLabel" aria-hidden="true">
						         <div class="modal-dialog" style="width:70%; height:90%">
						           <div class="modal-content">
						             <div class="modal-header">
						               <button type="button" class="close" data-dismiss="modal"><span aria-hidden="true">&times;</span><span class="sr-only">Close</span></button>              
						             </div>
						             <div class="modal-body" id="deport_document_append">
<%-- 						               <img src="${pageContext.request.contextPath}/resources/images/${deportInfo.removal_filename}" id="imagepreview_${deportInfo.id}" style="width:100%;height:300px;">
 --%>						             </div>
						           
						           </div>
						         </div>
                             </div>
						   						<!-- Removal document view ends--> 
						   					 </c:if>
						   					<div class="form-group text-center">
												<a href="/visa/admin/list/deported"><button type="button" class="btn btn-primary rectborder">Cancel</button>     </a>  			    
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
    