<%@ taglib uri="http://tiles.apache.org/tags-tiles" prefix="tiles" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://www.springframework.org/tags/form" prefix="form" %>
<%@ taglib uri="http://www.springframework.org/tags" prefix="spring" %> 

<tiles:insertDefinition name="innerTemplate">
    <tiles:putAttribute name="body">



 <!--main body part starts-->
    <div class="container">  	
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
                    <div id="category_error" class="error_cus" style="color: red;" align="center">Select Category</div>  
                    
                    <div class="center-div">
                        <fieldset >
	                        <div class="col-sm-4">
	                            <span><input class="" name="rate1" id="visafee" type="radio"></span>
	                            <span ><label for="visafee" class="visa_formlabel">Issuance</label></span>
	                        </div>    
	                        <div class="col-sm-4">

	                            <span><input class="" name="rate1" id="processfee" type="radio"></span>
	                            <span><label for="processfee" class="visa_formlabel">Renewal</label></span>
	                        </div> 
	                         <div class="col-sm-4">

	                            <span><input class="" name="rate1" id="reevidencefee" type="radio"></span>
	                            <span><label for="reevidencefee" class="visa_formlabel">Re-Evidence</label></span>
	                        </div>     
                        </fieldset>
                    </div>
                    <div class="row report-button">
                   		<button id="generate_pay" class="flipkart-navbar-button">Generate</button>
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



 


