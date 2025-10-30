 <%@ taglib uri="http://www.springframework.org/tags/form" prefix="form" %>
<%@ taglib uri="http://www.springframework.org/tags" prefix="spring" %> 
<%@ taglib uri="http://tiles.apache.org/tags-tiles" prefix="tiles" %>
 

<tiles:insertDefinition name="innerTemplate">
    <tiles:putAttribute name="body">
 
 <!--main body part starts-->
    <div class="container">  	
    <div class="maindiv">    
		    <div class="panel panel-default panel-style">  
		      
		      <div class="panel-body">  
		    
			    <div class="tbll">
					<h1>VISA RENEWAL APPLICATION -RENEW VISA </h1>  
					<br/><br/>
					
					    <form:form action="${pageContext.request.contextPath}/renewal/checkavailability/directorapproval/${id}/${rstatus}/preview" method="post" commandName="renewal">  
					    <div class="form-class-nw" >

					    <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="visa-no">Visa Number</label>  
						    <div class="col-sm-5 col-xs-10"><form:input type="text" path="visainfo.visa_number" class="form-control" id="visa-no"/>  
						  </div> </div>

						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="passportno">Passport Number</label>  
						    <div class="col-sm-5 col-xs-10"><form:input type="text" class="form-control" id="passportno" path="" value="${applicant.passport_info.passport_num}"/>  
						  </div> </div>
						  

						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="sname">Surname</label>  
						    <div class="col-sm-5 col-xs-10"><form:input type="text" value="${applicant.passport_info.sur_name}" path="" class="form-control" id="sname"/>  
						  </div></div> 
						  
                          
						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="fname">First Name</label>  
						    <div class="col-sm-5 col-xs-10"><form:input type="text" class="form-control" value="${applicant.passport_info.first_name}" path="" id="fname"/></div></div>  
						    

						    <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="mname">Middle Name</label>  
						    <div class="col-sm-5 col-xs-10"><form:input type="text" value="${applicant.passport_info.middle_name}" path="" class="form-control" id="mname"/>  
						  </div> </div>
						  

						  <div class="form-group lg-inp">  
						    <label class="col-sm-4 col-xs-12" for="addr">Address</label>  
						   <div class="col-sm-5 col-xs-10"> <textarea class="form-control lg-inp" id="addr" >${applicant.passport_info.address} </textarea> 
						  </div></div> 
						  <br/>

						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="phno">Phone Number</label>  
						    <div class="col-sm-5 col-xs-10"><form:input type="text" value="${applicant.phone}" path="" class="form-control" id="phno"/>  
						  </div></div> 
						  
          
						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="emailid">Email ID<span class="required"> *</span></label>   
						    <div class="col-sm-5 col-xs-10"><form:input type="email" value="${applicant.email}" path="" class="form-control" id="emailid"/>  
						  </div></div> 
						  

						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="gendr">Gender</label>  
						    <div class="col-sm-5 col-xs-10"> <form:select class="form-control" path=""  value="${applicant.passport_info.gender}" id="gendr">
							    <form:option value="Male">Male</form:option>
							    <form:option value="Female">Female</form:option>							  
							 </form:select>
						  </div> </div>
						  

						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="nationality">Nationality</label>  
						    <div class="col-sm-5 col-xs-10"><form:input type="text" class="form-control" path="" value="${applicant.passport_info.nationality}" id="nationality"/>  
						  </div> </div>
						  

						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="visa-type">Visa Type</label>  
						    <div class="col-sm-5 col-xs-10"><form:select class="form-control" path="visainfo.visa_type" id="visa-type">
							    <form:option value="1">Business</form:option>
							    <form:option value="0">Others</form:option>							  
							 </form:select></div>  
						  </div> 
						  

						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="categry">Category</label>  
						    <div class="col-sm-5 col-xs-10"><form:select class="form-control" path="visainfo.category" id="categry">
							    <form:option value="Single">Single</form:option>
							    <form:option value="Others">Others</form:option>							  
							 </form:select> </div> 
						  </div> 
						  

						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="duratn1">Visa Renewal Duration</label>  
						   <div class="col-sm-5 col-xs-10"><select class="form-control" id="duratn1">
							     <option value="1 Month">1 Month</option>
							    <option value="3 Months">3 Months</option>
							    <option value="6 Months">6 Months</option>
							    <option value="12 Months">12 Months</option>						  
							 </select> </div>
							 <div class="col-sm-5 col-xs-10"><input  type="text" class="form-control" style="display:none" id="duratn2"/></div>
						  </div> 
						  

						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="arrival-calnd-date">Arrival</label>  
						 
						    <div class="col-sm-5 col-xs-10"><div class='date' id='datetimepicker1'>
			                    <form:input type='text' class="form-control datepicker " value="${applicant.arrival_date }" path="" />
			                    <!-- <span class="input-group-addon"><span class="glyphicon glyphicon-calendar"></span>
			                    </span> -->
		                    </div></div>
						  </div> 
						  

						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="Departure-calnd-date">Departure</label>  
						
						    <div class="col-sm-5 col-xs-10"><div class='input-group date' id='datetimepicker1'>
			                    <input type='text' class="form-control" />
			                    <span class="input-group-addon"><span class="glyphicon glyphicon-calendar"></span>
			                    </span>
		                    </div></div> 
						  </div> 
						  

						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="visa-rq-received">Visa Request Received</label>
						    <div class="col-sm-5 col-xs-10"><div class='input-group date' id='datetimepicker1'>
			                    <input type='text' class="form-control" />
			                    <span class="input-group-addon"><span class="glyphicon glyphicon-calendar"></span>
			                    </span>
		                    </div></div>
						  </div> 

						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="date-visa-issued">Date Visa Issued</label>  						   
						    <div class="col-sm-5 col-xs-10"><div class='input-group date' id='datetimepicker1'>
			                    <input type='text' class="form-control" id="date-visa-issued" />
			                    <span class="input-group-addon"><span class="glyphicon glyphicon-calendar"></span>
			                    </span>
		                    </div> </div>
						  </div> 
						  

						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="visa-exp-date">Visa Expiry Date</label>  					
						    <div class="col-sm-5 col-xs-10"><div class='input-group date' id='datetimepicker1'>
			                    <input type='text' class="form-control" id="visa-exp-date" />
			                    <span class="input-group-addon"><span class="glyphicon glyphicon-calendar"></span>
			                    </span>
		                    </div> </div>
						  </div> 
						  

						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="client-dept-sponsr">Client/Dept./Sponsor Name</label>  
						    <div class="col-sm-5 col-xs-10"><input type="text" class="form-control" id="client-dept-sponsr">  
						  </div> </div>
						  

						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="officer-name">Officer Name</label>  
						   <div class="col-sm-5 col-xs-10"> <input type="text" class="form-control" id="officer-name">  
						  </div> </div>
						  

						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="eligible-waiver">Eligible For Visa Waiver</label>  
						    <div class="col-sm-5 col-xs-10"><select class="form-control" id="eligible-waiver">
							    <option value="Yes">Yes</option>
							    <option value="No">No</option>							  
							 </select> </div>  
						  </div> 
						  

						 <div class="form-group">  
						   <label class="col-sm-4 col-xs-12" for="">Eligible For Visa Extension</label>  
						   <div class="col-sm-5 col-xs-10"><select class="form-control" id="">
							    <option value="Yes">Yes</option>
							    <option value="No">No</option>							  
							 </select> </div>
						  </div> 

						  

                           <div class="form-group">  
						   <label class="col-sm-4 col-xs-12" for="invoice">Invoice</label>  
						    <div class="col-sm-5 col-xs-10"><input type="text" class="form-control" id="invoice">  
						  </div> </div>
						  

						   <div class="form-group">  
						   <label class="col-sm-4 col-xs-12" for="payment-receiptno">Payment Receipt Number</label>  
						    <div class="col-sm-5 col-xs-10"><input type="text" class="form-control" id="payment-receiptno">  
						  </div> </div>
						  

						  <div class="form-group">  
						   <label class="col-sm-4 col-xs-12" for="pay-receipt">Payment Receipt</label>  
						    <div class="col-sm-5 col-xs-10"><input type="text" class="form-control" id="pay-receipt">  
						  </div> </div>

						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="pre-visa-no">Previous Visa Number</label>  
						    <div class="col-sm-5 col-xs-10"><input type="text" class="form-control" id="pre-visa-no"/>  
						  </div> </div>

						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="new-visa-no">New Visa Number</label>  
						    <div class="col-sm-5 col-xs-10"><input type="text" class="form-control" id="new-visa-no"/>  
						  </div> </div>
						  
                           <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="new-visa-exp-date">New Visa Expiry Date</label>
						    <div class="col-sm-5 col-xs-10"><div class='input-group date' id='datetimepicker1'>
			                    <input type='text' class="form-control" id="new-visa-exp-date" />
			                    <span class="input-group-addon"><span class="glyphicon glyphicon-calendar"></span>
			                    </span>
		                    </div></div>
						  </div>

                           <div class="form-group">  
						   <label class="col-sm-4 col-xs-12" for="director-approval">Director Approval</label>  
						   <div class="col-sm-5 col-xs-10"><select class="form-control" id="director-approval">
							    <option value="Yes">Yes</option>
							    <option value="No">No</option>							  
							 </select> </div>
						  </div> 

						   <div class="form-group lg-inp">  
						    <label class="col-sm-4 col-xs-12" for="">Remarks</label>  
						    <div class="col-sm-5 col-xs-10"><textarea class="form-control lg-inp" id="remarks">  </textarea>
						  </div></div> 
						  
						  
						  <form:input type="hidden"  path="applicant_id" class="form-control" id="applicant_id"/>
						
						    <div class="form-group text-center">
							  <button type="submit" class="btn btn-primary rectborder">Preview</button>						
							  <button type="submit" class="btn btn-primary rectborder">Cancel</button>       			    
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
    <!--main body part**ends-->