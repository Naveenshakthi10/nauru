<%@ taglib uri="http://tiles.apache.org/tags-tiles" prefix="tiles" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://www.springframework.org/tags/form" prefix="form" %>
<%@ taglib uri="http://www.springframework.org/tags" prefix="spring" %> 
 

<tiles:insertDefinition name="LoginTemplate">
    <tiles:putAttribute name="body">
    
    <!--main body part starts-->
    <div class="container">  
      
    	<div class="row">  
            <div class="col-md-12 col-xs-12">
            		 	
            	<div class="panel panel-default log-panel">
            	  <div class="panel-heading" style="background-color: white;"> Reset Password </div>
				  <div class="panel-body" style="margin: 15px;">
				     <form style="width:100%;" name="login_form" action="${pageContext.request.contextPath}/admin/reset/password/${usertoken }" method="post"> 
					    <div class="form-group">  
						    <label for="exampleInputEmail1">  </label>  
						    <input type="password" class="form-control" id="password" placeholder="Password" name="password" />  
						</div>  
						<div class="form-group">  
						    <label for="exampleInputPassword1"> </label>  
						    <input type="password" class="form-control" id="confpassword" placeholder="Confirm Password" name="confpassword"/>  
						</div>
						
						<br/>
						<button id="login-submit" type="submit" style="width:100%;" class="btn btn-primary"> Reset Password </button>  
                    <form>  
				  </div>
                </div>
            </div>  
        </div>    
    </div>
    <!--main body part**ends-->
    
 
 
    <!--main body part starts-->
   <%--  <div class="container">  
      
    	<div class="row">  
            <div class="col-md-12 col-xs-12">
            	<c:if test="${not empty invalid}">
                    <div class="panel-body">
				  		<div class="alert alert-danger">
 							 <strong>Alert!</strong> Invalid Login Credentials.
						</div> 
				  </div>
				  </c:if>
            	<div class="panel panel-default log-panel">
            	  <div class="panel-heading">Login</div>
				  
				     <form:form style="width:100%;" action="/login" method="post"> 
<!-- 
				     <form style="width:100%;" name="login_form" action="visa_applicationform">  -->
				     

					    <div class="form-group">  
						    <label for="exampleInputEmail1"></label>  
						    <input type="email" name="email" class="form-control" id="exampleInputEmail1" placeholder="Username"/>  
						</div>  
						
						<div class="form-group">  
						    <label for="exampleInputPassword1"></label>  
						    <input type="password" name="password" class="form-control" id="exampleInputPassword1" placeholder="Password"/>  
						</div>
						<br/>
						<button id="login-submit" type="submit" style="width:100%;" class="btn btn-primary">Sign In</button>  
                    </form:form> 
                      

                </div>
            </div>  
        </div>    
    </div> --%>
    <!--main body part**ends-->
 
 
    </tiles:putAttribute>
</tiles:insertDefinition>



 