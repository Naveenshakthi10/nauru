<%@ taglib uri="http://tiles.apache.org/tags-tiles" prefix="tiles" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://www.springframework.org/tags/form" prefix="form" %>
<%@ taglib uri="http://www.springframework.org/tags" prefix="spring" %> 

<tiles:insertDefinition name="innerTemplate">
    <tiles:putAttribute name="body">



 <!--main body part starts-->
    <div class="container">  
    <h1 align="center" style="color: grey">${message}</h1>  
   <form name="Form1" action="#" >
    	
    <div class="maindiv"> 
    
    <div id="flipkart-navbar" style="width:100%;margin: 100px 10px;">
    <div class="container" style="width:100%;">
       
        <div class="row row2" style="padding: 40px;">   
	
	 
	
	 <!--report form-start-->


            <div class="flipkart-navbar-search smallsearch col-sm-11 col-xs-11" style="margin: 0 auto;float: none;">
                <div class="row">
                   <div class="form-group center-div">
                   
                     <div id="from_error" class="error_cus" style="color: red;" align="center">Enter Two Dates</div>  
                     <div id="flight_error" class="error_cus" style="color: red; text-align: right; width: 91%"  align="center" >Select Flight</div>  
                   

                         <label class="visa_formlabel"><b>From</b></label>

                         <input type="text" class="visa_forminput datepicker"  placeholder="From date" id='date1' />

                          <label class="visa_formlabel visa_lbl2"><b>To</b></label>

                          <input type="text" class="visa_forminput datepicker" id='date2'   placeholder="To date">
                          
                          <label class="visa_formlabel visa_lbl2"><b>Flight Code</b></label>

                          

                         <!--  <input type="text" class="visa_forminput" id='flight'   placeholder="Flight no"> -->
                       <div id="flight_error" class="error_cus" style="color: red;" align="center">Select Flight</div>  
                      
                       <select class="visa_forminput" id="flight_date" name="" >
								    <option value="" >Select Flight Code</option>
								   <%--  <c:if test="${!empty flights }">
				
				 
				                  <c:forEach items="${flights}" var="flight">	
				                 
				 	      
                                  <option value="${flight.flight_no}">${flight.flight_no}</option>
                           
                                  </c:forEach>
                                  </c:if> 		 --%>		  
									 </select> 
                          <br>
                    </div>
                    <div class="center-div">
                       
                      
                        
                        <div id="rates">
  <input type="radio" id="i1" name="rate" value="0" class="reportform">  <span><label  for="i1" class="visa_formlabel">In Coming</label></span>
  <input type="radio" id="i2" name="rate" value="1" class="reportform">  <span><label  for="i2" class="visa_formlabel">Out Going</label></span>

  <input type="radio" id="i5" name="rate" value="5" class="reportform">  <span><label  for="i5" class="visa_formlabel">All</label></span>
 
 <!--  <input type="radio" id="i3" name="rate" value="2" class="reportform">  <span><label  for="i3" class="visa_formlabel">On Hold</label></span>
  <!-- <input type="radio" id="i3" name="rate" value="2" class="reportform">  <span><label  for="i3" class="visa_formlabel">On Hold</label></span>
  <input type="radio" id="i4" name="rate" value="3" class="reportform">  <span><label  for="i4" class="visa_formlabel">Rejected</label></span>
   -->
</div>
                        
                    </div>
                    <div class="row report-button">
                    <div id="message_error" class="error_cus" style="color: red;" align="center">Select an Option and Flight</div>  
                    
                   		<button id="generate_immi" type="submit" class="flipkart-navbar-button">Generate</button>
               		</div>
                </div>
            </div>
        <!--report form-ends-->
           


</div>
</div>
</div>

 	</div>
 	
 	
 	</form>
 	</div>
 
    <!--main body part**ends-->

    </tiles:putAttribute>
</tiles:insertDefinition>



 


