<%@ taglib uri="http://tiles.apache.org/tags-tiles" prefix="tiles" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://www.springframework.org/tags/form" prefix="form" %>
<%@ taglib uri="http://www.springframework.org/tags" prefix="spring" %> 
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<%@ taglib prefix="tag" uri="/WEB-INF/taglibs/customTaglib.tld"%>


<tiles:insertDefinition name="innerTemplate">
    <tiles:putAttribute name="body">
 
 <!--main body part starts-->
    <div class="container">  
        <div class="maindiv" style="width:100%;"> 	   
		    <div class="panel panel-default panel-style">  
		      
		      <div class="panel-body">
		    
			    <div class="tbll">
			    
			     <div class="records_prints">
					<h1 class="print_report_center">REPORT OF VISA APPLICATIONS - ON ARRIVAL</h1>  
					<br/>
					<br/>
						<input type="hidden" value="Business" class="form-control" id="visa-type"/>  
					
					    <table class="table table-striped table-hover table-responsive table-condensed ">  
						  <tr>
						      <th>S.No</th>
							  <th>Passport No.</th>
							 <!--  <th>Name</th> -->
							  <!-- <th class="ndisplay">Gender</th> -->
							<!--   <th class="ndisplay">Father Name</th> -->
							  <th>Nationality</th>
							  <th class="ndisplay">Submitted On</th>
							 <th><!-- <select onchange="location = this.value;" style="border: none;color: #263C75 !important;" > 
                 <option value="#">Status</option>
                   <option value="/visa/arrival/list">All</option>
                <option value="/visa/arrival/list?Status=approved">Immigration Cleared</option>
                <option value="/visa/arrival/list?Status=inprogress">In Progress</option>
                <option value="/visa/arrival/list?Status=onhold">On hold</option>
                <option value="/visa/arrival/list?Status=rejected">Rejected</option>
              <option value="/visa/arrival/list?Status=overstayed">Over Stayed</option> </select> -->Status</th>
							  <!-- <th class="ndisplay">Edit</th>
							  <th class="ndisplay">View</th> -->
							  <th> Type </th>
							  <th> View </th>
							 <!--  <th> Issue Visa </th> -->
							</tr> 
							<c:forEach items="${arrivals}" var="arrival" varStatus="itr">
							
							 <fmt:formatDate value="${arrival.created_date }" var="formattedDate" 
                type="date" pattern="dd-MMM-yyyy" />
							
									<jsp:useBean id="yourNewMap" class="java.util.HashMap" scope="request"/>
									<c:set target="${yourNewMap}" property="approved" value="Immigration Cleared"/>
									<c:set target="${yourNewMap}" property="inprogress" value="InProgress"/>
									<c:set target="${yourNewMap}" property="onhold" value="On hold"/>
									<c:set target="${yourNewMap}" property="rejected" value="Rejected"/>
									<c:set target="${yourNewMap}" property="overstayed" value="Over Stayed"/>
								<tr>
								
								<td>${offset + itr.index +1 }</td>
								<%-- <td>${arrival.id}</td> --%>
								<td>${arrival.passport_num }</td>
							   <td>${arrival.name }</td>
							  <!--  <td class="ndisplay">Male</td> -->
							   <!-- <td class="ndisplay">Jack</td> -->
							   <td>${arrival.nationality }</td>
							   <td class="ndisplay">${formattedDate }</td>
							   <td><c:out value="${yourNewMap[arrival.status]}"></c:out></td>
							  <%--  <td class="ndisplay"><a href="#"><img id="logo" src="<c:url value="/resources/images/edit.png"></c:url>" class="img-thumbnail" alt="abc" width="30" height="30"/></a></td>
							   <td class="ndisplay"><a href="#"><img id="logo" src="<c:url value="/resources/images/view.png"></c:url>" class="img-thumbnail" alt="abc" width="30" height="30"/></a></td> --%>
							   <c:choose>
							   	<c:when test="${arrival.type == 0 }">
							   		<td> InComing </td>
							   	</c:when>
							   	<c:when test="${arrival.type == 1 }">
							   		<td> OutGoing </td>
							   	</c:when>
							   </c:choose>
<%-- 							   <td class="ndisplay"><a href="passengerlist/view/${arrival.id }"><img id="logo" src="/visa/resources/images/view.png" class="img-thumbnail" alt="abc" width="30" height="30"></a></td>
 --%>							  <%--  <c:if test="${arrival.status == 'inprogress' }">
							   	<td class="ndisplay"><a href="passengerlist/issuevisa/${arrival.id }"><img id="logo" src="/visa/resources/images/view.png" class="img-thumbnail" alt="abc" width="30" height="30"></a></td>
							   </c:if> --%>
							   
							   
								</tr>
							
							</c:forEach> 
							
							
							
		

						</table>   
						</div>
						<%-- <tag:paginate max="15" offset="${offset}" count="${count}"
			uri="/visa/visa/arrival/arrival_list_report" next="&raquo;" previous="&laquo;" />   --%>
			
			
			 <div align="right">
										  <button type="button" id="btnPrint_report" class="btn btn-primary rectborder">Print</button>
			                              </div>
						
					</div>
			    </div> 
            </div>
       </div>  
    </div>  
    <!--main body part**ends-->
 </tiles:putAttribute>.
</tiles:insertDefinition>