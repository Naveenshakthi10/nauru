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
    
    <div id="flipkart-navbar" style="width:100%;margin: 100px 10px;">
    <div class="container" style="width:100%;">
       
        <div class="row row2" style="padding: 40px;">   
	
	 <!--report form-start-->


            <div class="flipkart-navbar-search smallsearch col-sm-11 col-xs-11" style="margin: 0 auto;float: none;">
                <div class="row">
                   <div class="form-group center-div">
                   	<div id="from_error" class="error_cus" style="color: red;" align="center">Enter Two Dates</div>  

                         <label class="visa_formlabel"><b>From</b></label>

                         <input type="text" class="visa_forminput datepicker"  placeholder="From date" id='date1' />

                          <label class="visa_formlabel visa_lbl2"><b>To</b></label>

                          <input type="text" class="visa_forminput datepicker" id='date2'   placeholder="To date">
                          <br>
                    </div>
                    <div class="center-div">
                      
                        
                        
                        <div id="rates">
                     	<div id="category_error" class="error_cus" style="color: red;" align="center">Select Category</div>  
                        
                       
    <div class="row">
	    <div class="col-md-3 radiobutton_center"><input type="radio" id="r1" name="rate" value="0">  <span ><label for="r1" class="visa_formlabel">Issuance</label></span></div>
	    <div class="col-md-3 radiobutton_center"><input type="radio" id="r2" name="rate" value="1">  <span><label  for="r2" class="visa_formlabel">Renewal</label></span></div>
	    <div class="col-md-3 radiobutton_center"><input type="radio" id="r3" name="rate" value="2">  <span><label  for="r3" class="visa_formlabel">Cancel</label></span></div>
	    <div class="col-md-3 radiobutton_center"><input type="radio" id="r4" name="rate" value="3">  <span><label  for="r4" class="visa_formlabel">Reevidence</label></span></div>
    </div>
    <div class="row">
	    <div class="col-md-3 radiobutton_center"><input type="radio" id="r5" name="rate" value="4">  <span><label  for="r5" class="visa_formlabel">Blacklisted</label></span></div>
	    <div class="col-md-3 radiobutton_center"><input type="radio" id="r6" name="rate" value="5">  <span><label  for="r6" class="visa_formlabel">Deported</label></span></div>
	    <div class="col-md-3 radiobutton_center"><input type="radio" id="r7" name="rate" value="6">  <span><label  for="r7" class="visa_formlabel">TravelBanned</label></span></div>
	    <div class="col-md-3 radiobutton_center"><input type="radio" id="r8" name="rate" value="7">  <span><label  for="r8" class="visa_formlabel">Overstayed</label></span></div>
 	    <div class="col-md-4 radiobutton_center"><input type="radio" id="r9" name="rate" value="8">  <span><label  for="r9" class="visa_formlabel">Potential Overstayed</label></span></div>
 	    
    </div>
   
  
  
</div>
                        
                    </div>
                    <div class="row report-button">
                   		<button id="generate" type="submit" class="flipkart-navbar-button">Generate</button>
               		</div>
                </div>
            </div>
        <!--report form-ends-->
           


</div>
</div>
</div>

 	</div>
 	</div>
 
    <!--main body part**ends-->

    </tiles:putAttribute>
</tiles:insertDefinition>



 


