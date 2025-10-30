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
					<h1>PREVIEW INVOICE</h1>  
					<br/><br/>
					
					    <form:form action="${pageContext.request.contextPath}/visa/checkavailability/directorapproval/${id}/${status}" method="post" commandName="applicantinfo">  
					    <div class="form-class-nw" >

					     <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="emailid">Email ID<span class="required"> </span></label>   
						    <div class="col-sm-5 col-xs-10"><form:input type="email"  path="email" class="form-control preview-style" id="emailid" readonly="readonly"/> </div> 
						  </div> 
						  


						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="passportno">Passport Number</label>  
						    <div class="col-sm-5 col-xs-10"><form:input type="text" value="" path="passport_info.passport_num"   class="form-control preview-style" id="passportno" readonly="readonly" /> </div> 
						  </div> 
						  

						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="Due-date">Due Date</label>  
						   
						    <div class='' id=''>
			                    <div class="col-sm-5 col-xs-10"><form:input type='text' path="paymentinfo.due_date" value="" class="form-control  preview-style" id="Due-date" readonly="readonly"/></div>
			                   
		                    </div> 
						  </div> 
						  
                          
						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="payee-bank-name">Payee Bank Name</label>  
						    <div class="col-sm-5 col-xs-10"><form:input type="text" value="SBI"  path="" class="form-control  preview-style" id="payee-bank-name" readonly="readonly"/></div> </div> 
						    

						  <div class="form-group lg-inp">  
						    <label class="col-sm-4 col-xs-12" for="payee-bank-addr">Payee Bank Address</label>  
						   <div class="col-sm-5 col-xs-10"> <form:textarea placeholder="Kazhakuttam branch" path="" class="form-control lg-inp preview-style" id="payee-bank-addr" readonly="readonly"/></div> 
						  </div> 
						  <br/>

						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="accno">Account Number</label>  
						    <div class="col-sm-5 col-xs-10"><form:input type="text" value="216454447" path="" class="form-control  preview-style" id="accno" readonly="readonly" /> </div> 
						  </div> 
						  

						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="invoice-amt">Invoice Amount</label>  
						    <div class="col-sm-5 col-xs-10"><form:input type="text" value="AUD. ${ applicantinfo.paymentinfo.total_amount }" path="paymentinfo.total_amount" class="form-control  preview-style" id="invoice-amt" readonly="readonly"/>  </div>
						  </div> 
						  					

						   <div class="form-group lg-inp">  
						    <label class="col-sm-4 col-xs-12" for="comnt">Comment</label>  
						    <div class="col-sm-5 col-xs-10"><form:textarea class="form-control lg-inp preview-style" value="No Comments" path="" id="comnt" readonly="readonly" /></div>  
						  </div> 
						  
						  <br/>
					
						    <div class="form-group text-center">
								<button type="submit" class="btn btn-primary rectborder">Submit</button>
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