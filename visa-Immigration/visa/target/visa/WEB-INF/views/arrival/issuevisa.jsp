<%@ taglib uri="http://tiles.apache.org/tags-tiles" prefix="tiles" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://www.springframework.org/tags/form" prefix="form" %>
<%@ taglib uri="http://www.springframework.org/tags" prefix="spring" %> 

<tiles:insertDefinition name="innerTemplate">
    <tiles:putAttribute name="body">
    
    <!--main body part starts-->
    <div class="container">  	
        <div class="maindiv">    
             <div class="panel panel-default " style="margin-top: 0px;">  
		      
		      <div class="panel-body">  
		    
			    <div >
			    <div align="center">
					<h1>VISA DETAILS</h1>  </div>
					<br/><br/>
					
					${visa_template }
					
					    <form:form  commandName="applicantinfo">  
					     <%--<div class="form-class-nw" >
					    
					     <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="passportno">Visa Number</label>  
						    <div class="col-sm-5 col-xs-10"><form:input type="text" path="visainfo.visa_number"   class="form-control preview-style" id="pop_visa_number_id" disabled="disabled" style="width:280px" /> </div> 
						  </div> 

					     <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="emailid">Email ID<span class="required"> </span></label>   
						    <div class="col-sm-5 col-xs-10"><form:input type="email"  path="email" class="form-control preview-style" id="pop_email_id" disabled="disabled" style="width:280px"/> </div> 
						  </div> 
						  
						  
						  
						  <input type="hidden" value="Business" class="form-control" id="visa-type"/>  
						  
						
						 
						  <div class="form-group">  
						 
						    <label class="col-sm-4 col-xs-12" for="issued-date">Issued Date</label>  
						   
						    <div class='form-group' id=''>
			                    <div class="col-sm-5 col-xs-10"><form:input type='text' path="visainfo.issued_date" value="" class="form-control  preview-style" id="pop_issued-officer" /></div>
			                   
		                    </div>  
		                    </div>
		                    
		                    <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="issued-date">Issued Officer</label>  
		                    
		                    <div class='form-group' id=''>
			                    <div class="col-sm-5 col-xs-10"><form:input type='text'  path="visainfo.issued_officer" value="${username}" class="form-control  preview-style"  readonly="true" style="width:280px"/></div>
			                 <!--   id="issued_officer_p" -->
		                    </div> 
						  </div> 
						  
						  
						 						  
						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="issued-date">Expiry Date </label>  
		                    
		                    <div class='form-group' id=''>
			                    <div class="col-sm-5 col-xs-10"><form:input type='text' path="visainfo.expiry_date" value="" class="form-control  preview-style" id="visa-exp-date_p" /></div>
			                   
		                    </div> 
						  </div> 
						 
						  
						  <!-- <div id="div1"></div> -->

					
						    <div class="form-group text-center">
						    	<a class="btn btn-primary rectborder" href="${pageContext.request.contextPath}/arrival/list">Issue</a>
								<!-- <button type="submit" id="print" class="btn btn-primary rectborder">  Save & Print  </button> Print
								<button type="submit" id="email" class="btn btn-primary rectborder"> Send Via Email </button> Email -->
								<button  class="btn btn-primary rectborder" id="cancel_arr"> Cancel </button> 
							</div>  								 							
						    </div>--%>
						      <div class="form-group text-center">
						    	<a class="btn btn-primary rectborder" href="${pageContext.request.contextPath}/arrival/list">Issue</a>
								<!-- <button type="submit" id="print" class="btn btn-primary rectborder">  Save & Print  </button> Print
								<button type="submit" id="email" class="btn btn-primary rectborder"> Send Via Email </button> Email -->
								<button  class="btn btn-primary rectborder" id="cancel_arr"> Cancel </button> 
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