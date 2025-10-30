<%@ taglib uri="http://www.springframework.org/tags/form" prefix="form" %>
<%@ taglib uri="http://www.springframework.org/tags" prefix="spring" %> 
<%@ taglib uri="http://tiles.apache.org/tags-tiles" prefix="tiles" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri = "http://java.sun.com/jsp/jstl/functions" prefix = "fn" %>
 


<html>

  <head>
    <script>
      function loadModalWindow() {
         // open your window here
         window.open("/myModalWindowURL");
      }
  </script>
  </head>

  <body onload="loadModalWindow()">
    <h1>Hello World!</h1>
    
    
    
  <tiles:insertDefinition name="innerTemplate">
    <tiles:putAttribute name="body">
    
  
    
      <!-- Modal content-->
      <div class="modal-content" style="width: 800px;margin-right: 500%"  align="center"  >
        <div class="modal-header">
          <button type="button" class="close" data-dismiss="modal">&times;</button>
          <h4 class="modal-title"> </h4>
        </div>
        <div class="modal-body">

             <div class="panel panel-default " style="margin-top: 0px; ">  
		      
		      <div class="panel-body">  
		    
			    <div >
					<h1>VISA DETAILS</h1>  
					<br/><br/>
					
					   
					    <div class="form-class-nw" >
					    
					  <%--    <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="passportno">Visa Number</label>  
						    <div class="col-sm-5 col-xs-10"><form:input type="text" path=""   class="form-control preview-style" id="pop_visa_number_id" disabled="disabled" style="width:200px" /> </div> 
						  </div> 

					     <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="emailid">Email ID<span class="required"> </span></label>   
						    <div class="col-sm-5 col-xs-10"><form:input type="email"  path="" class="form-control preview-style" id="pop_email_id" disabled="disabled"/> </div> 
						  </div> 
						  
						  
						  
						  
						
						 
						  <div class="form-group">  
						 
						    <label class="col-sm-4 col-xs-12" for="issued-date">Issued Date</label>  
						   
						    <div class='form-group' id=''>
			                    <div class="col-sm-5 col-xs-10"><form:input type='text' path="" value="" class="form-control  preview-style" id="pop_issued" /></div>
			                   
		                    </div>  
		                    </div>
		                    
		                    <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="issued-date">Issued Officer</label>  
		                    
		                    <div class='form-group' id=''>
			                    <div class="col-sm-5 col-xs-10"><form:input type='text' id="issued_office" path="" value="" class="form-control  preview-style"  readonly="true"/></div>
			                   
		                    </div> 
						  </div> 
						  
						  
						 						  
						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="issued-date">Expiry Date </label>  
		                    
		                    <div class='form-group' id=''>
			                    <div class="col-sm-5 col-xs-10"><form:input type='text' path="" value="" class="form-control  preview-style" id="visa-exp-date_p" /></div>
			                   
		                    </div> 
						  </div> 
						  
						  <!-- <div id="div1"></div> -->

					
						    <div class="form-group text-center">
								<button type="submit" id="print" class="btn btn-primary rectborder">  Save & Print  </button> <!-- Print -->
								<button type="submit" id="email" class="btn btn-primary rectborder"> Send Via Email </button><!--  Email -->
								<button type="submit" class="btn btn-primary rectborder"> Submit </button> <!-- Issued -->
								<button  class="btn btn-primary rectborder" id="cancelp"> Cancel </button> 
							</div>  								 							
						    </div>
						    --%>
						</div>
						</div>			
			    </div> 
            </div>
        </div>
        <div class="modal-footer">
          <!-- <button type="button" class="btn btn-default" data-dismiss="modal">Close</button> -->
        </div>
      </div>
      
    
    
   
    
    </tiles:putAttribute>
</tiles:insertDefinition>
  </body>
</html>

