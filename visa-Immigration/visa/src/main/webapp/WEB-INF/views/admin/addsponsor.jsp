<%@ taglib uri="http://tiles.apache.org/tags-tiles" prefix="tiles" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://www.springframework.org/tags/form" prefix="form" %>
<%@ taglib uri="http://www.springframework.org/tags" prefix="spring" %> 

<tiles:insertDefinition name="innerTemplate">
    <tiles:putAttribute name="body">
     <div class="container search_container"> 
    <div style="width:100%; height: 100px;" class="maindiv" > 
     <div class="panel panel-default panel-style" style="margin-top: 0px;">  
		<div class="panel-body">
		<div class="alert alert-danger search_filter_alert" id="search_error">
  					<strong>Error!</strong> Fields cannot be Empty.
				</div> 
		  <div class="row searchFilter" >
		  <form:form action="${pageContext.request.contextPath}/admin/sponsor/search/list" method="post">
		     <div class="col-sm-12" >
		      <div class="input-group search_filter_inputgroup" >
		       <input id="table_filter" type="text" value="${searchValue }" class="form-control search_filter_inputfield" name="searchValue" aria-label="Text input with segmented button dropdown" placeholder="Sponsor Name" >
		       <div class="input-group-btn search_filter_inputgroupbtn" >
		        <div class="form-group">
		      <select class="selectpicker form-control" id="filterBy" name="filterBy">
		      		<c:forEach var="search" items="${searchList}">
		      				<c:choose>
		      					<c:when test="${filterBy == search.key }">
		      						<option value="${search.key }" selected="selected"> ${search.value }</option>
		      					</c:when>
		      					<c:otherwise>
		      						<option value="${search.key }"> ${search.value }</option>
		      					</c:otherwise>
		      				</c:choose>
					</c:forEach>
		      </select>
		    </div>
		    </div>
		        <button id="searchBtn" type="submit" class="btn btn-secondary btn-search search_filter_searchbtn" ><span class="label-icon" >Search</span></button><!-- <span class="glyphicon glyphicon-search" >&nbsp;</span>  -->
		        <c:if test="${!empty searchValue }">
		       	 <div class="col-sm-12 search_filter_backlist" ><a href="/visa/admin/addsponsor"><p><i class="pull-right icon-chevron-right"></i>Back to List</p> </a></div>
		       	 </c:if>
		      </div>
		     </div>
		     
		     </form:form>	
		  </div>
		  </div>
  	</div>
  	</div>
	</div> 
    
    
    <!--main body part starts-->
    <div class="container">  	 
        <div class="maindiv">  
        
      
		    <div class="panel panel-default panel-style">  
		      
		      <div class="panel-body">  
		      
		          <div class="tbll">
					<h1> MANAGE SPONSOR </h1>  
					
					<br/>
					<br/>
					<table class="table table-striped table-hover table-responsive table-condensed "> 
					
					<tr>
						<th> Sponsor Name </th>
					<!-- 	<th> sponsors Name </th>
						<th> Type</th> -->
						<th> Edit </th>
						<th> Delete </th>
					</tr>
						<c:if test="${!empty sponsor}">
						  <c:forEach items="${sponsor}" var="sponsors">
						  	<tr>
						  		<%-- <td><c:out value="${sponsors.sponsors_no }"></c:out></td> --%>
						  		<td><c:out value="${sponsors.sponsor_name }"></c:out></td>
						  	<%--	<td>
						  			
						  		 	<c:if test="${sponsors.type == 0 }">
						  				Incoming
						  			</c:if>
						  			<c:if test="${sponsors.type == 1 }">
						  				Outgoing
						  			</c:if> 
						  		</td>--%>
						  		<td class="ndisplay"><a href="${pageContext.request.contextPath}/admin/addsponsor/edit/${sponsors.id }"><img id="logo" src='<c:url value="/resources/images/edit.png"></c:url>' class="img-thumbnail" alt="abc" width="30" height="30"/></a></td>
<%-- 						  		<td class="ndisplay"><a href="${pageContext.request.contextPath}/admin/addsponsor/delete/${sponsors.id }"><img id="logo" src='<c:url value="/resources/images/delete_icon.png"></c:url>' class="img-thumbnail delete_sponsor" alt="abc" width="30" height="30"/></a></td>
 --%>		
 				  	
 <td><img src="<c:url value="/resources/images/delete_icon.png" ></c:url>" class="img-thumbnail delete_sponsor" data-id="${sponsors.id}"  alt="" width="30" height="30" style="max-width: inherit;">
						  		
						  		</td>
						  	</tr>
						  
						  		
						  
						  </c:forEach>
						 </c:if>
						
						 
						 
						 
						 
					
					</table>
					
					
					</div>
					</br>
					<hr>
		    
			    <div class="tbll">
					<h1> ADD SPONSOR</h1>  
					<br/><br/>
					
					    <form:form action="${pageContext.request.contextPath}/admin/addsponsor" method="post" commandName="sponsorinfo">  
					    <div class="form-class-nw" >
						 
						 
						 
<!-- 						  <div id="sponsorsnum_error" class="error_cus" style="color: red;" align="center">Enter sponsors Number.</div>
 -->						 
						    <div id="sponsorsname_error" class="error_cus" style="color: red;" align="center"> Enter Sponsor Name</div>
						   <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="sponsors_no">Sponsor Name </label>  
						    <div class="col-sm-5 col-xs-10"><form:input type="text" class="form-control" id="sponsors_no"  path="sponsor_name"/></div> 
						    </div> 
                      
						    <div id="sponsorsname_error" class="error_cus" style="color: red;" align="center"> Enter sponsors Name</div>
						 <%--    
						    <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="sponsors_no"> sponsors Name </label>  
						    <div class="col-sm-5 col-xs-10"><form:input type="text" class="form-control" id="sponsors_name"  path="sponsors_name"/></div> 
						    </div>
						    
						    
						    <div id="sponsorscountry_error" class="error_cus" style="color: red;" align="center"> Enter sponsors Name</div>
						    
						    <div class="form-group">  
						    <label class="col-sm-4 col-xs-12" for="type"> Type </label>  
						    <div class="col-sm-5 col-xs-10"><form:select class="form-control" id="sponsors_type" path="type">
							    <form:option value="no" >select</form:option> 
							    <form:option value="0"> InComing </form:option>
							    <form:option value="1"> Outgoing </form:option>
							 </form:select></div>  
						  </div> 
						    
				
						     --%>
						 
						  <br/>
						  <div class="form-group text-center">
							  <button type="submit" class="btn btn-primary rectborder" id="sponsor_submit"> Save </button>
							  <a href="${pageContext.request.contextPath}/visa/listapplications" class="btn btn-primary rectborder" > Cancel </a>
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
    