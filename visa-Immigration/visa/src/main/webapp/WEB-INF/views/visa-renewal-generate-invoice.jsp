<%@ taglib uri="http://www.springframework.org/tags/form" prefix="form" %>
<%@ taglib uri="http://www.springframework.org/tags" prefix="spring" %> 
<%@ taglib uri="http://tiles.apache.org/tags-tiles" prefix="tiles" %>
 

<tiles:insertDefinition name="innerTemplate">
    <tiles:putAttribute name="body">
 <div class="container">  	   
        <div class="maindiv"> 
		    <div class="panel panel-default panel-style">  
		      
		      <div class="panel-body">  
		    
			    <div class="tbll">
					<h1>VISA RENEWAL INVOICE</h1>  
					<br/><br/>
					
					    <form:form action="${pageContext.request.contextPath}/renewal/checkavailability/directorapproval/${id}/${rstatus}/preview" method="post"  commandName="renewal">  
					    <div class="form-class-nw" >

					    <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="visa-no">Visa Number</label>  
						    <div class="col-sm-5 col-xs-10"><form:input type="text" class="form-control preview-style" value="" path="visainfo.visa_number" id="visa-no" readonly="readonly"/>  
						  </div> </div>

					    <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="passportno">Passport Number</label>  
						    <div class="col-sm-5 col-xs-10"><form:input type="text" class="form-control  preview-style"  value="${applicant.passport_info.passport_num}" path="" id="passportno" readonly="readonly" /> </div> 
						  </div>

					     <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="emailid">Email ID<span class="required"> *</span></label>   
						    <div class="col-sm-5 col-xs-10"><form:input type="email" value="${applicant.email}" path="" class="form-control preview-style" id="emailid" readonly="readonly"/> </div> 
						  </div> 
						  

						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="Due-date">Due Date</label>  
						   
						    <div class='' id=''>
			                    <div class="col-sm-5 col-xs-10"><form:input type='text' path="paymentinfo.due_date" class="form-control  preview-style" id="Due-date" disabled="disabled" /></div>
			                   
		                    </div> 
						  </div> 
						  
                          
						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="payee-bank-name">Payee Bank Name</label>  
						    <div class="col-sm-5 col-xs-10"><form:input type="text" value="South Indian Bank" path="" class="form-control  preview-style" id="payee-bank-name" readonly="readonly" /></div> </div> 
						    

						  <div class="form-group lg-inp">  
						    <label class="col-sm-4 col-xs-12" for="payee-bank-addr">Payee Bank Address</label>  
						   <div class="col-sm-5 col-xs-10"> <textarea  class="form-control lg-inp preview-style" id="payee-bank-addr" readonly="readonly">Kazhakuttam</textarea></div> 
						  </div> 
						  <br/>

						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="accno">Account Number</label>  
						    <div class="col-sm-5 col-xs-10"><form:input type="text" value="SIB3254687952" class="form-control  preview-style" path="" id="accno" readonly="readonly" /> </div> 
						  </div> 
						  

						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="invoice-amt">Invoice Amount</label>  
						    <div class="col-sm-5 col-xs-10"><form:input type="text" value="" path="paymentinfo.total_amount" class="form-control  preview-style" id="invoice-amt" readonly="readonly" />  </div>
						  </div> 
						  					

						   <div class="form-group lg-inp">  
						    <label class="col-sm-4 col-xs-12" for="comnt">Comment</label>  
						    <div class="col-sm-5 col-xs-10"><form:textarea class="form-control lg-inp preview-style"  path="paymentinfo.comment" id="comnt" readonly="readonly"/></div>  
						  </div> 
						    <form:input type="hidden"  path="applicant_id" class="form-control" id="applicant_id"/>

					<br/>
						    <div class="form-group text-center">
								<button type="submit" class="btn btn-primary rectborder">Send</button>
								 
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