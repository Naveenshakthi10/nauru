<%@ taglib uri="http://tiles.apache.org/tags-tiles" prefix="tiles" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://www.springframework.org/tags/form" prefix="form" %>
<%@ taglib uri="http://www.springframework.org/tags" prefix="spring" %> 

<tiles:insertDefinition name="innerTemplate">
    <tiles:putAttribute name="body">
    
    <!--main body part starts-->
    <div class="container">  	
        <div class="maindiv">    
		    <div class="panel panel-default panel-style">  
		      
		      <div class="panel-body">
		    
			    <div class="tbll">
					<h1>VISA APPLICATION ON ARRIVAL</h1>  
					<br/><br/>
					
					    <form:form action="${pageContext.request.contextPath}/arrival/arrivalapplication/submit/${id}" commandName="applicantinfo" method="post" id="myForm">  
					    <div class="form-class-nw">
						  
						  

						  <div class="form-group">  
								    <label class="col-sm-4 col-xs-12" for="">Date</label>  
								    <div class="col-sm-5 col-xs-10"><div class='date' id='datetimepicker1'>
					                    <input type='text' class="form-control datepicker"  id="current_datepicker"/>   <!-- id="current_datepicker" -->
				                    </div></div>
								  </div> 

								   <div class="form-group">  
								    <label class="col-sm-4 col-xs-12" for="passportno">Passport Number</label>  
								    <div class="col-sm-5 col-xs-10"><form:input type="text" path="passport_info.passport_num" class="form-control" id="arrival_passportno"/></div>  
								  </div> 

		                           <div class="form-group">  
								    <label class="col-sm-4 col-xs-12" for="sname">Surname</label>  
								    <div class="col-sm-5 col-xs-10"><form:input type="text" path="passport_info.sur_name" class="form-control" id="sname"/></div>  
								   </div> 
								  


								  <div class="form-group">  
								    <label class="col-sm-4 col-xs-12" for="fname">First Name</label>  
								    <div class="col-sm-5 col-xs-10"><form:input type="text" path="passport_info.first_name" class="form-control" id="fname"/></div> 
								    </div> 
								    

								    <div class="form-group">  
								    <label class="col-sm-4 col-xs-12" for="mname">Middle Name</label>  
								    <div class="col-sm-5 col-xs-10"><form:input type="text" path="passport_info.middle_name" class="form-control" id="mname"/></div>  
								  </div> 

								   <div class="form-group">  
								    <label class="col-sm-4 col-xs-12" for="">Date of Birth</label>  
								    <div class="col-sm-5 col-xs-10"><div class=' date' id='datetimepicker1' >
					                    <form:input type='text' class="form-control datepicker" path="passport_info.dob" />
				                    </div></div>
								  </div> 

								  <div class="form-group">  
								    <label class="col-sm-4 col-xs-12" for="nationality">Nationality</label>  
								    <div class="col-sm-5 col-xs-10"><form:input type="text" path="passport_info.nationality" class="form-control" id="arrival_nationality"/></div>  
								  </div> 
								  
							<!-- 	  <div class="form-group">  
								    <label class="col-sm-4 col-xs-12" for="">Place of Birth</label>  
								    <div class="col-sm-5 col-xs-10"><input type="text" class="form-control" id=""/></div>  
								  </div>

								  <div class="form-group">  
								    <label class="col-sm-4 col-xs-12" for="">Place of Issue</label>  
								    <div class="col-sm-5 col-xs-10"><input type="text" class="form-control" id=""/></div>  
								  </div>

								 <div class="form-group">  
								    <label class="col-sm-4 col-xs-12" for="">Date of Issue</label>  
								    <div class="col-sm-5 col-xs-10"><div class='date' id='datetimepicker1'>
					                    <input type='text' class="form-control datepicker" />
				                    </div></div>
								  </div> 

								  <div class="form-group">  
								    <label class="col-sm-4 col-xs-12" for="">Date of Expiry</label>  
								    <div class="col-sm-5 col-xs-10"><div class=' date' id='datetimepicker1'>
					                    <input type='text' class="form-control datepicker" />
				                    </div></div>
								  </div>  -->
								  
							
								 
								  <div class="form-group">  
								    <label class="col-sm-4 col-xs-12" for="">Visa Type</label>  
								    <div class="col-sm-5 col-xs-10"><form:select class="form-control" id="visa-type" path="visainfo.visa_type">
								    <form:option value="no" >select</form:option>
								    <c:if test="${!empty visatypes }">
				 
				                  <c:forEach items="${visatypes}" var="visatypes">	
				 	      
                                  <form:option value="${visatypes}">${visatypes}</form:option>
                           
                                  </c:forEach>
                                  </c:if> 
								    
									   <%--  <form:option value="1">Business</form:option>
							   			<form:option value="2">Education</form:option>	
							    		<form:option value="3">Residence</form:option>	
							    		<form:option value="4">Visit</form:option>	
							    		<form:option value="5">Visa Waiver</form:option>	
							    		<form:option value="6">Others</form:option>		 --%>					  
									 </form:select></div>  
								  </div> 
								  
								  
								  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="duratn1">Classification<span class="required"> *</span></label>  
						    <div class="col-sm-5 col-xs-10"><form:select class="form-control" id="classification" path="visainfo.classification">
							    <form:option value="no" >select</form:option> 
							    <form:option value="Employment(Gov) ">Employment(Gov)</form:option>
							    <form:option value="Employment(RPC)">Employment(RPC)</form:option>
							    <form:option value="General">General</form:option>
							    <form:option value="Others(Domestic Duties)">Others(Domestic Duties)</form:option>	
							    <form:option value="Diplomatic">Diplomatic</form:option>
							    <form:option value="Education">Education</form:option>
							    <form:option value="Media">Media</form:option>
							    <form:option value="Religious Vocation">Religious Vocation</form:option>	
							    <form:option value="Research">Research</form:option>	
							    <form:option value="Dependent(Gov)">Dependent(Gov)</form:option>
							    <form:option value="Dependent(Others)">Dependent(Others)</form:option>
							    <form:option value="Visit">Visit</form:option>
							    <form:option value="Tourist">Tourist</form:option>
							   					    					  				    					  
							</form:select></div> 

                            </div> 
								  
								  
								  
								  
							 
								  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="categry">Category</label>  
						    <div class="col-sm-5 col-xs-10"><form:select class="form-control" id="categry" path="visainfo.category">
							    <%-- <form:option value="Single">Single</form:option>
							    <form:option value="Multiple">Multiple</form:option> --%>
							    <%-- <form:option value="Others">Others</form:option>	 --%>						  
							 </form:select></div>  
						  </div> 
								  
								  
								<%--   <div class="form-group">  
								    <label class="col-sm-4 col-xs-12" for="">Visa Duration</label>  
								    <div class="col-sm-5 col-xs-10"><form:select class="form-control" id="duratn1" path="visainfo.duration">
								<form:option value="9">select</form:option>
								<form:option value="1">1 Month</form:option>
							    <form:option value="3">3 Months</form:option>
							    <form:option value="6">6 Months</form:option>
							    <form:option value="12">12 Months</form:option>						  
									 </form:select></div>  
								  </div> 
								  
 --%>							
 
 
 
 
 	

								   <div class="form-group">  <!-- <div id="issued" style="color: red;" align="center"></div> -->
								    <label class="col-sm-4 col-xs-12" for="">Visa Issued Date</label>  
								    <div class="col-sm-5 col-xs-10"><div class='date' id='datetimepicker1'>
					                    <form:input path="visainfo.issued_date" type='text' class="form-control datepicker_min"  id="quantity2"/>
				                    </div></div>
								  </div> 


                                <div class="form-group"> <div id="duration" style="color: red;" align="center"></div>
								<label class="col-sm-4 col-xs-12" for="">Visa Duration</label>  
								<div class="col-sm-5 col-xs-10"><form:select class="form-control" id="duratn1" path="visainfo.duration">
								<form:option value="9">select</form:option>
								<form:option value="1">1 Month</form:option>
							    <form:option value="3">3 Months</form:option>
							    <form:option value="6">6 Months</form:option>
							    <form:option value="12">12 Months</form:option>		
							    <form:option value="0">Others</form:option>				  
								</form:select></div>  
								</div> 
								  
							 <div style="" class="form-group" id="dur">  	
						     <div class="field-errors">
					    	<label class="col-sm-4 col-xs-12"></label >
					    	<span class="col-sm-2 col-xs-10"><form:errors path="visainfo.months" cssClass="error"/></span>
					    	<span class="col-sm-2 col-xs-10"><form:errors path="visainfo.duration_type" cssClass="error"/></span>
					    	</div>
							 <label class="col-sm-4 col-xs-12" ></label>
							 <div style="" class="col-sm-2 col-xs-10 splitt"  ><form:input class="form-control "  id="mon" type="text" path="visainfo.months" maxlength="2" /></div>
						     <div style="" class="col-sm-2 col-xs-10 splitt"  ><form:select class="form-control"  path="visainfo.duration_type" id="dur_type">
						     <form:option value="9">select</form:option>
						     <form:option value="0">Years</form:option>	
							 <form:option value="1">Months</form:option>						    					  				    					  
							</form:select>
						  </div> </div> 
								   

<br>

								   <div class="form-group"> <!--  <div id="expired" style="color: red;" align="center"></div> -->
								   <label class="col-sm-4 col-xs-12" for="">Visa Expiry Date</label>  
								   <div class="col-sm-5 col-xs-10"><div class='date' id='datetimepicker1'>
					                <form:input type='text' path="visainfo.expiry_date" class="form-control datepicker" id="quantity3" />
					                 
				                    </div></div>
								  </div> 
								
								  
								 
							<%-- 	   <div class="form-group">  
								    <label class="col-sm-4 col-xs-12" for="">Visa Issued Date</label>  
								    <div class="col-sm-5 col-xs-10"><div class='date' id='datetimepicker1'>
					                    <form:input path="visainfo.issued_date" type='text' class="form-control datepicker"  id=""/>
				                    </div></div>
								  </div> 


                                     <div class="form-group">  
								    <label class="col-sm-4 col-xs-12" for="">Visa Duration</label>  
								    <div class="col-sm-5 col-xs-10"><form:select class="form-control" id="duratn1" path="visainfo.duration">
								<form:option value="9">select</form:option>
								<form:option value="1">1 Month</form:option>
							    <form:option value="3">3 Months</form:option>
							    <form:option value="6">6 Months</form:option>
							    <form:option value="12">12 Months</form:option>						  
									 </form:select></div>  
								  </div> 
								  

								   <div class="form-group">  
								   <label class="col-sm-4 col-xs-12" for="">Visa Expiry Date</label>  
								   <div class="col-sm-5 col-xs-10"><div class='date' id='datetimepicker1'>
					                    <form:input type='text' path="visainfo.expiry_date" class="form-control datepicker" id="visa-exp-date" />
					                 
				                    </div></div>
								  </div>  --%>
				<%-- 				  
								  
								  <div class="form-group" >  
						    <label class="col-sm-5 col-xs-12" for="gendr">Flight Number</label>  
								    <div class="col-sm-7 col-xs-10"><form:input type="text" path="" class="form-control" id="fname"/></div> 
						       </div>
						  
					
					    	  <div class="form-group" >  
						    <label class="col-sm-5 col-xs-12" for="gendr">Flight Name</label>  
								    <div class="col-sm-7 col-xs-10"><form:input type="text" path="" class="form-control" id="fname"/></div> 
						       </div>
						  
					
					    	  <div class="form-group" >  
						    <label class="col-sm-5 col-xs-12" for="gendr">From Country</label>  
								    <div class="col-sm-7 col-xs-10"><form:input type="text" path="" id="nationality" class="form-control" /></div> 
						       </div>
						  
						  
						   --%>
						  	<br/>					 
						<div class="form-group text-center">
							  <button type="submit" id="onarrival_submit" class="btn btn-primary rectborder">Submit</button>
							  <button  class="btn btn-primary rectborder"  id="live_cancel">Cancel</button>       			    
						    </div>
						    </div>
						</form:form>				
			    </div> 
			    </div>  
            </div>
        </div>
    </div>  
    <!--main body part**ends-->
    </tiles:putAttribute>.
</tiles:insertDefinition>