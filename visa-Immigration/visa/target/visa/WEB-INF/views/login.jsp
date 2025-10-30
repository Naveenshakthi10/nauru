<%@ taglib uri="http://tiles.apache.org/tags-tiles" prefix="tiles" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://www.springframework.org/tags/form" prefix="form" %>
<%@ taglib uri="http://www.springframework.org/tags" prefix="spring" %> 
 

<tiles:insertDefinition name="LoginTemplate">
    <tiles:putAttribute name="body">
    
    <!--main body part starts-->
    <div class="container" style="min-height: calc(100% - 209px) !important;">  
      
    	<div class="row">  
            <div class="col-md-12 col-xs-12">
            		 	<c:if test="${not empty param.invalid}">
            		 		<c:if test="${param.invalid == 'inactive' }">
            		 			<div class="panel-body">
				  					<div class="alert alert-danger">
 							 			<strong></strong> Inactive User
									</div> 
				 				 </div>
            		 		</c:if>
            		 		<c:if test="${param.invalid == 'invalid' }">
            		 			 <div class="panel-body">
							  		<div class="alert alert-danger">
			 							 <strong></strong> Invalid Login Credentials.
									</div> 
							    </div>
            		 		</c:if>
				  </c:if>
            	<div class="panel panel-default log-panel">
            	  <div class="panel-heading" style="background-color: white;">Login</div>
				  <div class="panel-body" style="margin: 15px;">
				     <form:form style="width:100%;" name="login_form" action="${pageContext.request.contextPath}/login" method="post" commandName="loginbean"> 
					    <div class="form-group">  
						    <label for="exampleInputEmail1"></label>  
						    <form:input type="email" class="form-control" id="exampleInputEmail1" placeholder="email" path="email" />  
						</div>  
						<div class="form-group">  
						    <label for="exampleInputPassword1"></label>  
						    <form:input type="password" class="form-control" id="exampleInputPassword1" placeholder="Password" path="password"/>  
						</div>
						<%-- <div class="form-group fg-pswd" >
							<a href="${pageContext.request.contextPath}/admin/initiate/forgetpassword">Forgot password?</a>
						</div> --%>
						<br/>
						<button id="login-submit" type="submit" style="width:100%;" class="btn btn-primary">Sign In</button>  
                    </form:form>  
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



 