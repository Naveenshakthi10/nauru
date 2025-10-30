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
		      				<h1> VIEW OVERSTAYED VISITORS</h1>  
							<br/><br/>
								<form:form action="" method="get" commandName="overstay" enctype="multipart/form-data">
									<div class="form-class-nw">
									
										<!-- Field Passport Number -->
                         				<div class="form-group"> 
						    				 <label class="col-sm-4 col-xs-12" for="passport_num"> Passport Number </label>  
						   					 <div class="col-sm-5 col-xs-10">
						   					 	<form:input type="text" class="form-control" id="over_passport_num"  value="${passport.passport_num}" path="" readonly="true"/>
						   					 </div> 
						   				</div><!--  Field Passport Number Ends -->
						   				
						   				
						   				<!-- Field Nationality  -->
						  				<div class="form-group">
						   					 <label class="col-sm-4 col-xs-12" for="nationality">Nationality</label>   
						    			 	<div class="col-sm-5 col-xs-10">
						    					<div class="col-sm-8 col-xs-8 nation_name">
   									 				<form:input type="text"  class="form-control ui-autocomplete-input" value="${passport.country_name }" path="" id="countryname" autocomplete="off" readonly="true"/>  <!--countryname nationality autocomplete="off" -->
						    					</div>
						    					<div class="col-sm-4 col-xs-4 nation_code">
						             				<form:input type="text"   class="form-control" value="${passport.nationality }" path="" id="nationality" readonly="true"/>
						    					</div>
						    				</div>
						 				 </div><!-- Field Nationality Ends  --> 
						 				 
						 				  <!-- SurName  -->
						 				 <div class="form-group">
						   					 <label class="col-sm-4 col-xs-12" for="surname">Surname</label>   
						   					 <div class="col-sm-5 col-xs-10">
						   					 	<form:input type="text" class="form-control " id="surname" value="${passport.sur_name }" path="" readonly="true"/>
						    			 	</div> 
						 				 </div><!-- SurName Ends -->
						 				 
						 				  <!-- First name  -->
						 				 <div class="form-group">
						   					 <label class="col-sm-4 col-xs-12" for="firstName">First Name</label>   
						   					 <div class="col-sm-5 col-xs-10">
						   					 	<form:input type="text" class="form-control " id="firstName" value="${passport.first_name }" path="" readonly="true"/>
						    			 	</div> 
						 				 </div><!-- First name Ends -->
						 				 
						 				 <!-- Middle name  -->
						 				 <div class="form-group">
						   					 <label class="col-sm-4 col-xs-12" for="middleName">Middle Name</label>   
						   					 <div class="col-sm-5 col-xs-10">
						   					 	<form:input type="text" class="form-control " id="middleName" value="${passport.middle_name }" path="" readonly="true"/>
						    			 	</div> 
						 				 </div><!-- Middle name Ends -->
						 				 
						 				  <!-- Visa Number  -->
						 				 <div class="form-group">
						   					 <label class="col-sm-4 col-xs-12" for="visa_number">Visa Number</label>   
						   					 <div class="col-sm-5 col-xs-10">
						   					 	<form:input type="text" class="form-control " id="visa_number" value="${visa.visa_number }" path="" readonly="true"/>
						    			 	</div> 
						 				 </div><!-- Visa Number Ends -->
						 				 <fmt:formatDate value="${visa.expiry_date}" var="formattedDate"
                                type="date" pattern="dd-MMM-yyyy" />
						 				  <!-- Visa Expiry Date  -->
						 				 <div class="form-group">
						   					 <label class="col-sm-4 col-xs-12" for="expiry_date"> Expiry Date </label>   
						   					 <div class="col-sm-5 col-xs-10">
						   					 	<form:input type="text" class="form-control " id="expiry_date" value="${formattedDate}" path="" readonly="true"/>
						    			 	</div> 
						 				 </div><!-- Visa Expiry Date Ends -->
						 				 
						 				  <%--  <!-- Remarks  -->
						  				  <div class="form-group">  
						    					<label class="col-sm-4 col-xs-12" for="Black_listed_reason"> Remarks </label>   
						    					<div class="col-sm-5 col-xs-10">
						    						<form:textarea class="form-control lg-inp" id="remarks" path="remarks" readonly="true"></form:textarea>
						     					</div> 
						  				  </div><!-- Remarks Ends  --> 
						  				   --%>
						  				  
						  				  
						  				  <!-- BlackListed Date  -->
										  	<div class="form-group">  
										    	<label class="col-sm-4 col-xs-12" for="remove_over_stay_date">OverStay Removed Date </label>   
										    	<div class="col-sm-5 col-xs-10">
										    		<form:input type="text"  class="form-control"  id="quantity11" path="removal_date" readonly="true"/>
										     	</div> 
										  </div><!-- BlackListed Date Ends  -->
										  
										  <!-- Remarks  -->
						  				  <div class="form-group">  
						    					<label class="col-sm-4 col-xs-12" for="reason_remove_overstay">Overstay Removed Reason </label>   
						    					<div class="col-sm-5 col-xs-10">
						    						<form:textarea class="form-control lg-inp" id="reason" path="removal_reason" readonly="true"></form:textarea>
						     					</div> 
						  				  </div><!-- Remarks Ends  --> 
						  				  <br>
						  					<br>
						  					
						  					
						  				  <div class="form-group">  
						    					<label class="col-sm-4 col-xs-12" for="Black_listed_reason"> Document of Removal </label>   
						    					<div class="col-sm-5 col-xs-10">
						    						<form:input class="form-control" id="reason" path="removal_filename" readonly="true"></form:input>
						     					</div> 
						     					<c:if test="${overstay.removal_filename}">
<%-- 						     			 <img src="<c:url value="/resources/images/view.png"></c:url>" class="img-thumbnail" alt="" width="30" height="30" style="max-width: inherit;">
 --%>						     			<a href="#"  data-toggle="modal" data-target="#myModal_removal_${id }"> <!-- View Image -->
 											 <img src="<c:url value="/resources/images/view.png"></c:url>" class="img-thumbnail" alt="" width="30" height="30" style="max-width: inherit;"></a>
						     		</c:if>
						  				  </div>
						  				  
						  				  <div class="modal fade" id="myModal_removal_${id }" tabindex="-1" role="dialog" aria-labelledby="myModalLabel" aria-hidden="true">
									         <div class="modal-dialog">
									           <div class="modal-content">
									             <div class="modal-header">
									               <button type="button" class="close" data-dismiss="modal"><span aria-hidden="true">&times;</span><span class="sr-only">Close</span></button>              
									             </div>
									             <div class="modal-body">
									               <img src="${pageContext.request.contextPath}/resources/images/${overstay.removal_filename }" id="imagepreview_${id}" style="width:100%;height:300px;">
									             </div>
									           
									           </div>
									         </div>
                             			</div>
									
									<div class="form-group text-center"  id="">
												<a href="/visa/admin/list/overstayed"><button type="button" class="btn btn-primary rectborder">Cancel</button>     </a>  			    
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