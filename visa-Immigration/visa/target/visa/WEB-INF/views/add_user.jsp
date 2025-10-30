 <%@ taglib uri="http://tiles.apache.org/tags-tiles" prefix="tiles" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://www.springframework.org/tags/form" prefix="form" %>
<%@ taglib uri="http://www.springframework.org/tags" prefix="spring" %> 

<tiles:insertDefinition name="innerTemplate">
    <tiles:putAttribute name="body">
 
 <!--main body part starts-->
    <div class="container">
     <h1 align="center" style="color: grey">${message}</h1>   	   	 
        <div class="maindiv">  
		    <div class="panel panel-default panel-style">  
		      
		      <div class="panel-body">  
		    
			    <div class="tbll">
					<h1>ADD USER</h1>  
					<br/><br/>
					
					    <form:form action="${pageContext.request.contextPath}/adduser" method="post" commandName="user_obj" enctype="multipart/form-data">  
					    <div class="form-class-nw" >
						 
                      <div id="uname_error" class="error_cus" style="color: red;" align="center">Enter  Name</div> 
                          
						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="name">Name</label>  
						    <div class="col-sm-5 col-xs-10"><form:input type="text" class="form-control" id="name" path="name"/></div> 
						    </div> 
		
		                      <div id="email_error" class="error_cus" style="color: red;" align="center">Enter  Email</div> 
						 
						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="emailid">Email ID<span class="required"> *</span></label>   
						    <div class="col-sm-5 col-xs-10"><form:input type="email" class="form-control " id="emailid" path="email"/>
						     </div> 

						  </div> 
						  
		                      <div id="pass_error" class="error_cus" style="color: red;" align="center">Enter  Password</div> 

						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="">Password</label>   
						    <div class="col-sm-5 col-xs-10"><form:input type="password" class="form-control " id="pswd" path="password"/>
						     </div> 

						  </div> 

						  
						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="">Roles</label>  
						    <div class="col-sm-5 col-xs-10"><form:select class="form-control" id="roles" name="role" path="role_id">
							    <c:if test="${!empty roles }">
							    	<c:forEach items="${roles}" var="role">
							    	<c:if test="${role.role_name=='clerk'}">
							    	<c:set value="Officer" var="roless"></c:set>
							    	</c:if>
							    	<c:if test="${role.role_name != 'clerk'}">
							    	<c:set value="${role.role_name}" var="roless"></c:set>
							    	</c:if>
							    		<form:option value="${role.id }">${roless}</form:option>
							    	</c:forEach>
							    </c:if>					   					  
							 </form:select></div>  
						  </div> 
						  
						  <div id="role_div">
						   <div id="sig_error" class="error_cus" style="color: red;" align="center">Please select a file</div>
						  	<div class="form-group" >  
						    <label class="col-sm-4 col-xs-12" for=""> Signature </label>  
						    <div class="col-sm-5 col-xs-10">
						    <div data-tip="Choose a file of size 100 X 100 px">
						    <input type="file" id="director_signature" name="file"/></div> </div> 
						  </div>
						  
						   <div id="desi_error" class="error_cus" style="color: red;" align="center">Enter Designation</div>
						  
						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="emailid">Designation<span class="required"> *</span></label>   
						    <div class="col-sm-5 col-xs-10"><form:input type="text" class="form-control " id="designation" path="designation"/>
						     </div> 

						  </div>  
						  </div> 

						  </br>
						  <div class="form-group text-center">
							  <button type="submit" class="btn btn-primary rectborder" id="create_user">Create User</button>
					<a href="/visa/visa/listapplications"><button type="button" class="btn btn-primary rectborder">Cancel</button>  </a>     			    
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

