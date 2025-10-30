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
					
					    <form:form action="${pageContext.request.contextPath}/admin/adduser" method="post" commandName="user_obj">  
					    <div class="form-class-nw" >
						 
                          
						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="name">Name</label>  
						    <div class="col-sm-5 col-xs-10"><form:input type="text" class="form-control" id="name" path="name"/></div> 
						    </div> 
						 
						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="emailid">Email ID<span class="required"> *</span></label>   
						    <div class="col-sm-5 col-xs-10"><form:input type="email" class="form-control " id="emailid" path="email"/>
						     </div> 

						  </div> 

						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="">Password</label>   
						    <div class="col-sm-5 col-xs-10"><form:input type="password" class="form-control " id="" path="password"/>
						     </div> 

						  </div> 

						  
						  <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="">Roles</label>  
						    <div class="col-sm-5 col-xs-10"><form:select class="form-control" id="roles" name="role" path="role_id">
							    <c:if test="${!empty roles }">
							    	<c:forEach items="${roles}" var="role">
							    		<form:option value="${role.id }">${role.role_name}</form:option>
							    	</c:forEach>
							    </c:if>					   					  
							 </form:select></div>  
						  </div> 
						  

						  </br>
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
    <!--main body part**ends-->
    
    
    </tiles:putAttribute>
</tiles:insertDefinition>

