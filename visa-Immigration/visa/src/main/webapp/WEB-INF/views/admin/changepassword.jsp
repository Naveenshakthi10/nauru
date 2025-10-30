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
					<h1> CHANGE PASSWORD </h1>  
					<br/><br/>
					
					    <form action="${pageContext.request.contextPath}/admin/changepassword" method="post" >  
					    <div class="form-class-nw" >
						 
                          
						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="current_password"> Current Password <span class="required"> *</span></label>  
						    <div class="col-sm-5 col-xs-10"><input type="password" class="form-control" id="current_password" name="current_password"/></div> 
						    </div> 
						 
						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="new_password"> New Password <span class="required"> *</span></label>   
						    <div class="col-sm-5 col-xs-10"><input type="password" class="form-control " id="new_password" name="new_password"/>
						     </div> 

						  </div> 

						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="confirm_new_password"> Confirm New Password <span class="required"> *</span></label>   
						    <div class="col-sm-5 col-xs-10"><input type="password" class="form-control " id="confirm_new_password" name="confirm_new_password"/>
						     </div> 

						  </div> 
						  
						  <div class="form-group">  
						  <label class="col-sm-4 col-xs-12"></label>
						    <div class="col-sm-5 col-xs-10">
						    	<p style="color:green"><c:out value = "${codeSucess}" />  </p>
						     </div> 

						  </div>
						  
						  <div class="form-group">  
						  <label class="col-sm-4 col-xs-12"></label>
						    <div class="col-sm-5 col-xs-10">
						    	<p style="color:red"><c:out value = "${codeError}" />  </p>
						     </div> 

						  </div>

							         
						  

						  </br>
						  <div class="form-group text-center">
							  <button type="submit" class="btn btn-primary rectborder">Submit</button>
							  <button type="submit" class="btn btn-primary rectborder">Cancel</button>       			    
						    </div>
						    </div>
						</form>				
			    </div> 
			    </div>
            </div>
        </div>
       
    </div>  
    <!--main body part**ends-->
    
    
    </tiles:putAttribute>
</tiles:insertDefinition>

