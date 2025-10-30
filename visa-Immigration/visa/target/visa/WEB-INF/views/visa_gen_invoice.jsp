<%@ taglib uri="http://tiles.apache.org/tags-tiles" prefix="tiles" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://www.springframework.org/tags/form" prefix="form" %>
<%@ taglib uri="http://www.springframework.org/tags" prefix="spring" %> 
 <%@ page import="java.io.*,java.util.*, javax.servlet.*" %>




<tiles:insertDefinition name="LoginTemplate">
    <tiles:putAttribute name="body">
    <style type="text/css">
	.maindiv-preview{
		width: 900px;
    margin: 0 auto;
    padding: 61px;
    border: 1px solid lightgray;
    border-radius: 20px;
    margin-top: 60px;
    background-color:#fff
	}
	.invno{
		color:red;
	}
	.bordercl{
		border: 1px solid lightsteelblue;
    height: auto;
    padding: 30px;
    border-radius: 20px;
	}
	.maindiv-preview tr {
    height: 35px;
    }
    .maindiv-preview tr,.maindiv-preview th,.maindiv-preview td{
    	border:1px solid lightgrey;
    }

</style>
    
    <div class="container">
	    <div class="maindiv-preview">
	     <form:form action="${pageContext.request.contextPath}/visa/checkavailability/directorapproval/${id}/${status}" method="post" commandName="applicantinfo">  
            <div class="row">
           
           <c:set var="processing_fee" value="${50}"></c:set>
           <c:set var="total_amount" value="${processing_fee+applicantinfo.paymentinfo.total_amount}"></c:set>
          
         
          <c:out value=""></c:out>
		            <div class="col-md-6">
		                <div class="pull-left">
			                <div class="row">
				                 <div class="col-md-12">
				       	              <img src="/visa/resources/images/preview_logo.png" class="img-thumbnail" alt="abc" width="300" height="250" style="width: 100px;
    border: none;">
				                  </div>
		                    </div>
		                    <div class="row">
				                 <div class="col-md-12">
				       	             <strong>Republic of Nauru</strong>
				       	             <div>Immigration Division</div>
									 <div>Department of Justice & Border Control</div>
				                  </div>
		                    </div>
		                </div>
		            </div>        
	            		       	             		            
		            <div class="col-md-6">
		                <div class="pull-right">
		       	         <h2>INVOICE</h2>
		       	         <p>INVOICE No: <span class="invno">VOPC842-16 </span></p>
		       	        </div>
		            </div>
	        </div> 
	        <div class="row" style="margin-top: 50px;">
		       <div class="col-md-8">
		       	   <div class="bordercl">
		       	        <div class="row">
			       	   	    <div class="col-md-4">
			       	   	    	<div>To:</div>
			       	   	    </div>
			       	   	    <div class="col-md-8">
			       	   	        <div><strong>Employer/Sponsor name : ${ applicantinfo.sponsor_name }</strong></div>				
	                            <div><strong>Name of applicant : ${ applicantinfo.passport_info.sur_name } ${ applicantinfo.passport_info.first_name } ${ applicantinfo.passport_info.middle_name } </strong></div>		
	                        </div>
                        </div>
		       	   </div>
		       </div>
		       <div class="col-md-4">
		    
		    
    
		       	     <div class="bordercl" >
		       	   	   <!--  <div>Date:	10 June 2016</div>	 -->
		       	   	
		       	   	   
		       	   	   
		       	  <div id="date">Date:</div>
		       	  date<c:out value="${date}"></c:out>
		       	
                        <div>Contact:visa@naurugov.nr</div>			
		       	   </div>
		       </div>		       
	        </div>
		<%-- <jsp:scriptlet>  
            java.util.Date currentDate = new java.util.Date();  
        </jsp:scriptlet> --%>  
            <div class="row" style="margin-top: 50px;">
            	<table class="table table-striped">
				    <thead>
				      <tr>
				        <th class="col-md-1">ITEM</th>
				        <th class="col-md-5">DESCRIPTION</th>
				        <th class="col-md-2">UNIT PRICE</th>
				       
				        <th class="col-md-2">LINE TOTAL</th>
				      </tr>
				    </thead>
				    <tbody>
				      <tr>
				        <td>1</td>
				        	<%-- <jsp:useBean id="yourNewMap" class="java.util.HashMap" scope="request"/> 
									<%-- <c:set target="${applicantinfo.visainfo.visa_type}" property=""  value="Business Visa"/>  --%>
				        <td>${applicantinfo.visainfo.visa_type}(${ applicantinfo.visainfo.category })</td>
				        
				        <td><span>AU $</span>${ applicantinfo.paymentinfo.total_amount }</td>
				        
				        <td><span>AU $</span>${ applicantinfo.paymentinfo.total_amount }</td>
				      </tr>
				      <tr>
				        <td>2</td>
				        <td>Processing Fee</td>
				        <td>AU $50</td>
				        <td>AU $50</td>
				      </tr>
				      <tr>
				        <td>  </td>
				        <td>  </td>
				        <td>  </td>
				        <td>  </td>
				      </tr>
				      
	
				      
				      
				      <tr style="border: none; background:none;">
				      	
				      <td style="border: none; background:none;text-align: right;" colspan="3">Sub Total </td>
				      	<td colspan="1"> <span>AU $</span><c:out value="${total_amount }"></c:out></td>
				      </tr>
				      <tr style="border: none;">
				      	
				      	
				      <td style="border: none; background:none;text-align: right;" colspan="3">Total </td>
				      	<td colspan="1"><span>AU $</span><c:out value="${total_amount }"></c:out></td>
				      </tr>

				       </tbody>
				  </table>
				 
            </div>
	        <div class="row" style="margin-top: 50px;">
		       <div class="col-md-10"  style="margin:0 auto;float:none;">
		       	   <div class="bordercl" style="font-size: 12px;">
                           <div>Make all cash payments to Nauru Revenue Office, Cvic Centre, Aiwo District Or by TT to the following bank account:</div>
                           <div class="row">
	                           <div class="col-md-4">
			       	   	    	   <div>Account Name:</div>
			       	   	       </div>
			       	   	       <div class="col-md-8">
			       	   	            <div>Nauru Receipting Account</div>
			       	   	       </div> 
			       	   	    </div>   
			       	   	    <div class="row">
	                           <div class="col-md-4">
			       	   	    	   <div>BSB Number:</div>
			       	   	       </div>
			       	   	       <div class="col-md-8">
			       	   	            <div> 633-000</div>
			       	   	       </div> 
			       	   	    </div> 
			       	   	    <div class="row">
	                           <div class="col-md-4">
			       	   	    	   <div>Account Number:</div>
			       	   	       </div>
			       	   	       <div class="col-md-8">
			       	   	            <div>1549-08735</div>
			       	   	       </div> 
			       	   	    </div> 
			       	   	    <div class="row">
	                           <div class="col-md-4">
			       	   	    	   <div>BankName:</div>
			       	   	       </div>
			       	   	       <div class="col-md-8">
			       	   	            <div>Bendigo & Adelaide Bank Limited</div>
			       	   	       </div> 
			       	   	    </div> 
			       	   	    <div class="row">
	                           <div class="col-md-4">
			       	   	    	   <div>Bank Address:</div>
			       	   	       </div>
			       	   	       <div class="col-md-8">
			       	   	            <div>The Bendigo Centre, Bendigo Victoria 3559 Australia</div>
			       	   	       </div> 
			       	   	    </div> 
			       	   	    <div class="row">
	                           <div class="col-md-4">
			       	   	    	   <div>Swift Code:</div>
			       	   	       </div>
			       	   	       <div class="col-md-8">
			       	   	            <div>BENDAU3BXXX</div>
			       	   	       </div> 
			       	   	    </div> 
			       	   	    <div class="row">
	                           <div class="col-md-4">
			       	   	    	   <div>Currency:</div>
			       	   	       </div>
			       	   	       <div class="col-md-8">
			       	   	            <div>AU $</div>
			       	   	       </div> 
			       	   	    </div> 
		       	   </div>
		       	</div>   
		    </div> 
		    
						    <div class="form-group text-center">
								<button type="submit" class="btn btn-primary rectborder">Submit</button>
								<button type="button" class="btn btn-primary rectborder" >Cancel</button>
							</div>  		
		    </form:form>  	
	     </div>      
    </div>
    
    
    
    
     </tiles:putAttribute>
</tiles:insertDefinition>



 