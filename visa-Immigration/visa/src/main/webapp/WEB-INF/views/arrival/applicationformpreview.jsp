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
		      
		      <div class="panel-body panel-border-black">
		    
			    <div class="tbll">
					<h1>VISA APPLICATION ON ARRIVAL</h1>  
					<br/><br/>
					
					    <form:form action="${pageContext.request.contextPath}/arrival/arrivalapplication/submit" commandName="applicantinfo" method="post">  
					    <div class="form-class-nw" >
						  <div class="form-group">  
								    <label class="col-sm-4 col-xs-12" for="">Date</label>  
								    <div class="col-sm-5 col-xs-10"><div class='date' id='datetimepicker1'>
					                    <input type='text' class="form-control preview-style" readonly="readonly"/>
					                   
				                    </div></div>
								  </div> 

								   <div class="form-group">  
								    <label class="col-sm-4 col-xs-12" for="passportno">Passport Number</label>  
								    <div class="col-sm-5 col-xs-10"><form:input type="text" path="passport_info.passport_num" class="form-control preview-style" id="passportno" readonly="readonly"/></div>  
								  </div> 

								  <!--  <div class="form-group">  
								    <label class="col-sm-4 col-xs-12" for="">Passport Type</label>  
								    <div class="col-sm-5 col-xs-10"><input type="text" class="form-control preview-style" id="" readonly="readonly"/></div>  
								  </div>  -->


		                           <div class="form-group">  
								    <label class="col-sm-4 col-xs-12" for="sname">Surname</label>  
								    <div class="col-sm-5 col-xs-10"><form:input type="text" path="passport_info.sur_name" class="form-control preview-style" id="sname" readonly="readonly"/></div>  
								   </div> 
								  


								  <div class="form-group">  
								    <label class="col-sm-4 col-xs-12" for="fname">First Name</label>  
								    <div class="col-sm-5 col-xs-10"><form:input type="text" path="passport_info.first_name" class="form-control preview-style" id="fname" readonly="readonly"/></div> 
								    </div> 
								    

								    <div class="form-group">  
								    <label class="col-sm-4 col-xs-12" for="mname">Middle Name</label>  
								    <div class="col-sm-5 col-xs-10"><form:input type="text" path="passport_info.middle_name" class="form-control preview-style" id="mname" readonly="readonly"/></div>  
								  </div> 

								   <div class="form-group">  
								    <label class="col-sm-4 col-xs-12" for="">Date of Birth</label>  
								    <div class="col-sm-5 col-xs-10"><div class='date' id='datetimepicker1'>
					                    <input type='text' class="form-control preview-style" readonly="readonly"/>
					                   
				                    </div></div>
								  </div> 

								  <div class="form-group">  
								    <label class="col-sm-4 col-xs-12" for="nationality">Nationality</label>  
								    <div class="col-sm-5 col-xs-10"><form:input type="text" path="passport_info.nationality" class="form-control preview-style" id="nationality" readonly="readonly"/></div>  
								  </div> 
								  
								  <!-- <div class="form-group">  
								    <label class="col-sm-4 col-xs-12" for="">Place of Birth</label>  
								    <div class="col-sm-5 col-xs-10"><input type="text" class="form-control preview-style" id="" readonly="readonly"/></div>  
								  </div>

								  <div class="form-group">  
								    <label class="col-sm-4 col-xs-12" for="">Place of Issue</label>  
								    <div class="col-sm-5 col-xs-10"><input type="text" class="form-control preview-style" id="" readonly="readonly"/></div>  
								  </div>

								 <div class="form-group">  
								    <label class="col-sm-4 col-xs-12" for="">Date of Issue</label>  
								    <div class="col-sm-5 col-xs-10"><div class='date' id='datetimepicker1'>
					                    <input type='text' class="form-control preview-style" readonly="readonly"/>
					                    
				                    </div></div>
								  </div> 

								  <div class="form-group">  
								    <label class="col-sm-4 col-xs-12" for="">Date of Expiry</label>  
								    <div class="col-sm-5 col-xs-10"><div class='date' id='datetimepicker1'>
					                    <input type='text' class="form-control preview-style" readonly="readonly"/>
					                   
				                    </div></div>
								  </div>  -->

								   <div class="form-group">  
								    <label class="col-sm-4 col-xs-12" for="">Visa Issuance Date</label>  
								    <div class="col-sm-5 col-xs-10"><div class='date' id='datetimepicker1'>
					                    <form:input type='text' path="visainfo.issued_date" class="form-control preview-style" readonly="readonly"/>
					                   
				                    </div></div>
								  </div> 

								   <div class="form-group">  
								    <label class="col-sm-4 col-xs-12" for="">Visa Expiry Date</label>  
								    <div class="col-sm-5 col-xs-10"><div class='date' id='datetimepicker1'>
					                    <form:input type='text' path="visainfo.expiry_date" class="form-control preview-style" readonly="readonly"/>
					                  
				                    </div></div>
								  </div> 
								 
								  <div class="form-group sel-icon-hide">  
								    <label class="col-sm-4 col-xs-12" for="">Visa Type</label>  
								    <div class="col-sm-5 col-xs-10"><form:select class="form-control preview-style" id="" path="visainfo.visa_type">
									    <form:option value="1">Business</form:option>
							   			<form:option value="2">Education</form:option>	
							    		<form:option value="3">Residence</form:option>	
							    		<form:option value="4">Visit</form:option>	
							    		<form:option value="5">Visa Waiver</form:option>	
							    		<form:option value="6">Others</form:option>							  
									 </form:select></div>  
								  </div> 
						  
						  	<br/>					 
						<div class="form-group text-center">							
							  <button type="submit" class="btn btn-primary rectborder">Print</button>  
							  <button type="submit" class="btn btn-primary rectborder">Edit</button>
							  <button type="submit" class="btn btn-primary rectborder">Cancel</button>   			    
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