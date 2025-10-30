$(function(){
	$(".datepicker").datepicker({
		changeMonth: true,
        changeYear: true,
        yearRange: "-100:+0",
        dateFormat: 'dd-M-yy',
        clickInput:true,
/*        beforeShow: function(input, instance) { 
        	//console.log($(this).val());
        	if($(this).val() != ""){
        		$(this).datepicker('setDate', new Date($(this).val()));
        	}
        }*/
	});
	
	//Arrival Date
	$(".datepicker_min").datepicker({
		changeMonth: true,
        changeYear: true,
        dateFormat: 'dd-M-yy',
        clickInput:true,
        minDate: 0,

	});
	
	$("#current_datepicker").datepicker('setDate', new Date());
})


//Accepting only numbers

jQuery(document).ready(function(){
	
	$("#quantity").keypress(function(e)  {   
		//if the letter is not digit then display error and don't type anything    
		if (e.which != 8 && e.which != 0 && (e.which < 48 || e.which > 57)) 

		{        //display error message            
			return false;    
		} 
		});
})


//space removing
function removeSpaces(string) {
	 return string.split(' ').join('');
	}



$("#quantity").keypress(function (e) {
		//if the letter is not digit then display error and don't type anything 
	if (e.which != 8 && e.which != 0 && (e.which < 48 || e.which > 57)) {
		//display error messagereturn false;}});
	}
		});


/* $(function () {
   var bindDatePicker = function() {
		$(".date").datetimepicker({
        format:'DD-MMM-YYYY',
			icons: {
				time: "fa fa-clock-o",
				date: "fa fa-calendar",
				up: "fa fa-arrow-up",
				down: "fa fa-arrow-down"
			}
		}).find('input:first').on("blur",function () {
			// check if the date is correct. We can accept dd-mm-yyyy and yyyy-mm-dd.
			// update the format if it's yyyy-mm-dd
			var date = parseDate($(this).val());

			if (! isValidDate(date)) {
				//create date based on momentjs (we have that)
				date = moment().format('DD-MMM-YYYY');
			}

			$(this).val(date);
		});
	}
   
   var isValidDaite = function(value, format) {
		format = format || false;
		// lets parse the date to the best of our knowledge
		if (format) {
			value = parseDate(value);
		}

		var timestamp = Date.parse(value);

		return isNaN(timestamp) == false;
   }
   
   var parseDate = function(value) {
		var m = value.match(/^(\d{1,2})(\/|-)?(\d{1,2})(\/|-)?(\d{4})$/);
		if (m)
			value = m[5] + '-' + ("00" + m[3]).slice(-2) + '-' + ("00" + m[1]).slice(-2);

		return value;
   }
   
   bindDatePicker();
 });*/
	 /**select editable**/
$(document).ready(function(){
	
	
	$("#pop").on("click", function() {
		   $('#imagepreview').attr('src', $('#imageresource').attr('src')); // here asign the image to the modal when the user click the enlarge link
		   $('#imagemodal').modal('show'); // imagemodal is the id attribute assigned to the bootstrap modal, then i use the show function
		});
	
	var inputs = $(".datepicker");
	for(var i = 0; i < inputs.length; i++){
	    if($(inputs[i]).val() != ""){
	    	/*var old_date = $(inputs[i]).val();
	    	alert(old_date);
	    	$(inputs[i]).removeAttr('value');
	    	//alert($(inputs[i]).val());
	    	$(inputs[i]).datepicker('setDate', new Date(old_date));*/
	    }
	}
	
	
	/****
	 * 
	 * Checks if Fee waiver
	 * If Fee waiver is turned ON - the Invoice Amount will be zero
	 */
	$('#eligible_fee_waiver').on('change', function() {
	    //alert( $(this).find(":selected").val() );
		var value = $(this).find(":selected").val();
		if(value == 1){
			$("#invoice").val("0").prop('readonly', true);
		}else{
			$("#invoice").val("").prop('readonly', false);
		}
	});

	
	/**
	 * Auto populate Issued Date and Expiry date
	 */
	 
	$("#date-visa-issued").datepicker('setDate', new Date());
	
	var duration = $("#duratn1").find(":selected").val();
	var d = new Date();
	
	//var dat='<input type="text" value="' + d+'" path="visainfo.issued_date" />';
	console.log(d);
	//$("#date_issue").append(dat);
	var expiry_date = d.setMonth( d.getMonth( ) + parseInt(duration) );

	$("#visa-exp-date").datepicker('setDate', new Date(expiry_date));
	
	//var duration = $("duratn1").find(":selected").val();
    //var result1 = new Date().addMonths(1);
    //alert(result1);

	
	


	$("#issue").click(function(){
//		console.log("Clicked");
		
		//Show Visa Number
		var visa_number = $("#visa_number_id").val();
		$("#pop_visa_number_id").val(visa_number);
		
		//Show Email Id 
		 var email = $("#email_id").val();
		 $("#pop_email_id").val(email);
		 
		 //Show Issued Date
		var issued_date = $("#date-visa-issued").val();
		$("#pop_issued-officer").val(issued_date);
		
		//Show Expiry Date
		var expiry_date = $("#visa-exp-date").val();
		$("#visa-exp-date_p").val(expiry_date);
		
		//Show Officer Name
		var officer_name = $("#issued_officer").val();
		console.log(officer_name);
		$("#issued_officer_p").val(officer_name);
	})
	

    $("#duratn1").dblclick(function(){
      
        $("#duratn2").css({display:"block"});
        $("#duratn1").css({display:"none"});
        $("#duratn2").focus();
    });
     $("#duratn2").dblclick(function(){
      
        $("#duratn1").css({display:"block"});
         $("#duratn2").css({display:"none"});
    });
     
     $('.dropdown-toggle').dropdown();
});
/**select editable--ends**/

/**Upload documents**/
function show_choosefile1() {
    $("#chose-file1").css({display:"block"});
}
function show_upload_option1() {
    $("#upload-cat2").css({display:"block"});
     $("#addmore1").css({display:"none"});
}
function show_choosefile2() {
    $("#chose-file2").css({display:"block"});
}
function show_upload_option2() {
    $("#upload-cat3").css({display:"block"});
     $("#addmore2").css({display:"none"});
}
function show_choosefile3() {
    $("#chose-file3").css({display:"block"});
}
/**Upload documents--ends**/






/**file upload**/
/*data=encodeURIComponent(data);*/
var isJpg = function(name) {
    return name.match(/jpg$/i)
};
    
var isPng = function(name) {
    return name.match(/png$/i)
};
    
$(document).ready(function() {
	//console.log("ready");
    var file = $('[name="file"]');
    var imgContainer = $('#imgContainer');
    
    
   // alert(file);
    $('#btnUpload').on('click', function() {
    	var filename = $("#upload-pay-receipt").val();
        data = new FormData();
        data.append( 'file', $( '#upload-pay-receipt' )[0].files[0] );
        
        //console.log(new FormData(document.getElementById("fileForm")));
        
     /*   if (!(isJpg(filename) || isPng(filename))) {
            alert('Please browse a JPG/PNG file to upload ...');
            return;
        }*/
        $.ajax({
            url: '/visa/echofile',                              /*'<%=baseUrl%>api/echofile'*/
            type: "POST",
            //data: new FormData(document.getElementById("fileForm")),
            data:data,
            enctype: 'multipart/form-data',
            processData: false,
            contentType: false
          }).done(function(data) {
              imgContainer.html('');
             /* var img = '<img src="data:' + data.contenttype + ';base64,'
              + data.base64 + '"/>';*/
             var file='<input type="text" value="' +data.filename +'" path="paymentinfo.receipt"  />';
            imgContainer.append(file);        
              $("#uploadReceipt").val(data.filename);
              //imagepreview
              var src = "/visa/resources/images/"+data.filename;
              $("#imagepreview").attr('src', src);  
              alert('Succesfully uploaded File...');
          }).fail(function(jqXHR, textStatus) {
              //alert(jqXHR.responseText);
              alert('File upload failed ...');
          });
        
    });
      
   
    $('#btnClear').on('click', function() {
        imgContainer.html('');
        
        file.val('');
   
});
  
});
    
 
    
    
    //**renewal file upload**//*
   /* data=encodeURIComponent(data);*/
    var isJpg = function(name) {
        return name.match(/jpg$/i)
    };
        
    var isPng = function(name) {
        return name.match(/png$/i)
    };
        
    $(document).ready(function() {
    	//console.log("ready");
        var file = $('[name="file"]');
        var imgContainer = $('#imgContainer');
        
        
       // alert(file);
        $('#btnUploadr').on('click', function() {
        	var filename = $("#upload-pay-receiptr").val();
            data = new FormData();
            data.append( 'file', $( '#upload-pay-receiptr' )[0].files[0] );
            
            //console.log(new FormData(document.getElementById("fileForm")));
            
            if (!(isJpg(filename) || isPng(filename))) {
                alert('Please browse a JPG/PNG file to upload ...');
                return;
            }
            $.ajax({
                url: '/visa/renewal/echofile',                             /* '<%=baseUrl%>api/echofile'*/
                type: "POST",
                //data: new FormData(document.getElementById("fileForm")),
                data:data,
                enctype: 'multipart/form-data',
                processData: false,
                contentType: false
              }).done(function(data) {
                  imgContainer.html('');
                  var img = '<img src="data:' + data.contenttype + ';base64,'
                  + data.base64 + '"/>';
                 var file='<input type="text" value="' +data.filename +'" path="paymentinfo.receipt"  />';
                imgContainer.append(file);        
                  $("#uploadReceiptr").val(data.filename);
                  //imagepreview
                  var src = "/visa/resources/images/"+data.filename;
                  $("#imagepreviewr").attr('src', src);  
                  alert('Succesfully uploaded File...');
              }).fail(function(jqXHR, textStatus) {
                  //alert(jqXHR.responseText);
                  alert('File upload failed ...');
              });
            
        });
          
       
        $('#btnClearr').on('click', function() {
            imgContainer.html('');
            
            file.val('');
       
    });
        
    });
    
  
    
    
	/*});*/

/*check_eligibility_preivious_history*/

jQuery(document).ready(function($){
	console.log("Ready");
	
	//Autocomplete Country List
	$( "#nationality" ).autocomplete({
	      source: function( request, response ) {
	    	  console.log(request);
	    	  console.log(request.term);
	        $.ajax({
	        	type: "post",
	      		  url: "/visa/getCountrylist",
	      		  cache: false,    
	      		  data:'search_val=' + request.term,
	          success: function( data ) {
	            response( data );
	          }
	        });
	      },
	     
	    });

    
	//alert("READY");
	$("#view-hist").one("click",function(){
		var no=$("#passportno").val();
		console.log(no);
		$.ajax({
			type:"POST",
			url:"/visa/visa/checkavailability/viewhist",
			data: { passport_num: no },
			success: function(data)
			{
				console.log(data);
				//show(data);
				
				if(data.length > 0)
				{
					
					show(data);
				}else{
					//$("#demo1").show();
					 $('#results').append("<tr><td style='text-align:center;color:red;' colspan='9'>No Records Found</td></tr>");
					// $('#tab2').empty();
					//alert("No Record found");
				}
				//alert(data);
		
			}
		})	
	})
});
function show(data)
{
	 for ( var i = 0, len=data.length; i < len; ++i) {
	
         var user = data[i];
         
         var type=user.visa_type;
         var visa=user.visa_number;
         if(user.visa_number==null)
        	 var visa="None";
         else
        	 var visa=user.visa_number;
         if(user.visa_type==1)
        	 var type="Business";
         else if(user.visa_type==2)
        	 var type="Education";
         else if(user.visa_type==3)
        	 var type="Residence";
         else if(user.visa_type==4)
        	 var type="Visit";
         else if(user.visa_type==5)
        	 var type="Other";
        	 //STATUS
         var status=user.status;
         if( user.status=="check")
        	 var status="Check Eligibility";
         if( user.status=="pending_approval1")
        	 var status="Pending Initial Approval";
         if( user.status=="need_dtl_initial")
        	 var status="Need Further Details";
         if( user.status=="need_dtl_final")
        	 var status="Need Further Details";
         if( user.status=="geninvoice")
        	 var status="Generate Invoice";
         if( user.status=="invoiced")
        	 var status="Invoiced";
         if( user.status=="pending_approval2")
        	 var status="Pending Final Approval";
         if( user.status=="issue_visa")
        	 var status="Issue visa";
         if( user.status=="issued")
        	 var status="Issued";
         if( user.status=="cancelled")
        	 var status="Cancelled";
         if( user.status=="Rejected")
        	 var status="Rejected";
         
         var duration=user.duration;
         if(user.duration==1)
        	 var duration="1 Month";
         if(user.duration==3)
        	 var duration="3 Months";
         if(user.duration==6)
        	 var duration="6 Months";
         if(user.duration==12)
        	 var duration="12 Months";
        
         
         
        $('#results').append("<tr><td>"+user.passport_num+"</td><td>"+visa+"</td><td>"+ user.first_name+"</td><td>"+user.nationality+"</td><td>"+user.gender+"</td><td>"+duration+"</td><td>"+type+"</td><td></td><td>"+status+"</td></tr>");
 }
	
}



/*check_eligibility_preivious_history_preview*/
	
jQuery(document).ready(function($){
	console.log("Ready");
	//alert("READY");
	
		var no=$("#passportno").val();
		console.log(no);
		$.ajax({
			type:"POST",
			url:"/visa/visa/checkavailability/viewhist/preview",
			data: { passport_num: no },
			success: function(data)
			{
				console.log(data);
				//showp(data);
				//alert(data);
		
				if(data.length > 0)
				{
					
					showp(data);
				}else{
					//$("#demo1").show();
					 $('#results_preview').append("<tr><td style='text-align:center;color:red;' colspan='9'>No Records Found</td></tr>");
					// $('#tab2').empty();
					//alert("No Record found");
				}
			}
		})	
	
});
function showp(data)
{
	 for ( var i = 0, len=data.length; i < len; ++i) {
	
         var user = data[i];
         var visa=user.visa_number;
         if(user.visa_number==null)
        	 var visa="None";
         else
        	 var visa=user.visa_number;
         
         var type=user.visa_type;
         var visa=user.visa_number;
         
         if(user.visa_number==null)
        	 var visa="None";
         else
        	 var visa=user.visa_number;
         if(user.visa_type==1)
        	 var type="Business";
         else if(user.visa_type==2)
        	 var type="Education";
         else if(user.visa_type==3)
        	 var type="Residence";
         else if(user.visa_type==4)
        	 var type="Visit";
         else if(user.visa_type==5)
        	 var type="Other";
         
         var status=user.status;
         if( user.status=="check")
        	 var status="Check Eligibility";
         if( user.status=="pending_approval1")
        	 var status="Pending Initial Approval";
         if( user.status=="need_dtl_initial")
        	 var status="Need Further Details";
         if( user.status=="need_dtl_final")
        	 var status="Need Further Details";
         if( user.status=="geninvoice")
        	 var status="Generate Invoice";
         if( user.status=="invoiced")
        	 var status="Invoiced";
         if( user.status=="pending_approval2")
        	 var status="Pending Final Approval";
         if( user.status=="issue_visa")
        	 var status="Issue visa";
         if( user.status=="issued")
        	 var status="Issued";
         if( user.status=="cancelled")
        	 var status="Cancelled";
         if( user.status=="Rejected")
        	 var status="Rejected";
         
         var duration=user.duration;
         if(user.duration==1)
        	 var duration="1 Month";
         if(user.duration==3)
        	 var duration="3 Months";
         if(user.duration==6)
        	 var duration="6 Months";
         if(user.duration==12)
        	 var duration="12 Months";
         
         
         
        $('#results_preview').append("<tr><td>"+user.passport_num+"</td><td>"+visa+"</td><td>"+ user.first_name+"</td><td>"+user.nationality+"</td><td>"+user.gender+"</td><td>"+duration+"</td><td>"+type+"</td><td></td><td>"+status+"</td></tr>");
 }
	
	
}
	
/*check_eligibility_passport_details*/

jQuery(document).ready(function($){
	console.log("Ready");
	//alert("READY");
	$("#pass-details").one("click",function(){
		
		
		var no=$("#passportno").val();
		console.log(no);
		$.ajax({
			type:"POST",
			url:"/visa/visa/checkavailability/passdetails",
			data: { passport_num: no },
			success: function(data)
			{
				console.log(data);
				show1(data);
			}
		
		})
	
	})
});
function show1(data)
{
	 for ( var i = 0, len = data.length; i < len; ++i) {
         var user = data[i];
         
         $('#results1').append("<tr><td>"+user.passport_num+"</td><td>"+ user.nationality+"</td><td>Texas</td><td>30-jan-2010</td><td>30-jan-2020</td><td>Diplomatic</td></tr>");
 }
	}

/*check_eligibility_passport_details_preview*/
jQuery(document).ready(function($){
	console.log("Ready");
/**/
	//alert("READY");
	
		
		var no=$("#passportno").val();
		console.log(no);
		$.ajax({
			type:"POST",
			url:"/visa/visa/checkavailability/passdetails/preview",
			data: { passport_num: no },
			success: function(data)
			{
				console.log(data);
				show11(data);
				//alert(data);
		
			}
		})

});
function show11(data)
{
	 for ( var i = 0, len = data.length; i < len; ++i) {
         var user = data[i];
         
         
         
         $('#results1_preview').append("<tr><td>"+user.passport_num+"</td><td>"+ user.nationality+"</td><td>Texas</td><td>30-jan-2010</td><td>30-jan-2020</td><td>Diplomatic</td></tr>");
 }
	}




/*visa renewal dirapproval view history*/
jQuery(document).ready(function($){
	console.log("Ready");
	//alert("READY");
	
	$("#view-hist1").one("click",function(){
		var no=$("#passportno").val();
		console.log(no);
		$.ajax({
			type:"POST",
			url:"/visa/renewal/checkavailability/view_renewal_history",
			data: { passport_num: no },
			success: function(data)
			{
				console.log(data);
				//showrh(data);
				//alert(data);
				if(data.length > 0)
				{
					
					showrh(data);
				}else{
					
					 $('#renewal_his').append("<tr><td style='text-align:center;color:red;' colspan='9'>No Records Found</td></tr>");
					
					//alert("No Record found");
				}
		
			}
		
		})
		
	})
});
function showrh(data)
{
	 for ( var i = 0, len = data.length; i < len; ++i) {
         var user = data[i];
         
     	var type=user.visa_type;
        var visa=user.visa_number;
        if(user.visa_number==null)
       	 var visa="None";
        else
       	 var visa=user.visa_number;
        if(user.visa_type==1)
       	 var type="Business";
        else if(user.visa_type==2)
       	 var type="Education";
        else if(user.visa_type==3)
       	 var type="Residence";
        else if(user.visa_type==4)
       	 var type="Visit";
        else if(user.visa_type==5)
       	 var type="Other";
        
        var status=user.status;
        if( user.status=="check_eligibility")
       	 var status="Check Eligibility";
        if( user.status=="re_dirapproval1")
       	 var status="Pending Initial Approval ";
        if( user.status=="need_dtl_initial")
       	 var status="Need Further Details";
        if( user.status=="need_dtl_final")
       	 var status="Need Further Details";
        if( user.status=="re_geninvoice")
       	 var status="Generate Invoice";
        if( user.status=="re_invoiced")
       	 var status="Invoiced";
        if( user.status=="re_dirapproval2")
       	 var status="Pending Final Approval ";
        if( user.status=="re_renew_visa")
       	 var status="Renew Visa";
        if( user.status=="renewed")
       	 var status="Renewed";
        if( user.status=="cancelled")
       	 var status="Cancelled";
        if( user.status=="Rejected")
       	 var status="Rejected";
        
        
        var duration=user.duration;
        if(user.duration==1)
       	 var duration="1 Month";
        if(user.duration==3)
       	 var duration="3 Months";
        if(user.duration==6)
       	 var duration="6 Months";
        if(user.duration==12)
       	 var duration="12 Months";
         
         $('#renewal_his').append("<tr><td>"+visa+"</td><td>"+user.passport_num+"</td><td>"+user.first_name+"</td><td>"+ user.nationality+"</td><td>"+user.gender+"</td><td>"+duration+"</td><td>"+type+"</td><td>"+status+"</td></tr>");
	 }
	}

/*visa renewal dirapproval view history_preview*/
jQuery(document).ready(function($){
	console.log("Ready");
	//alert("READY");
	
		
		var no=$("#passportno").val();
		console.log(no);
		$.ajax({
			type:"POST",
			url:"/visa/renewal/checkavailability/view_renewal_history/preview",
			data: { passport_num: no },
			success: function(data)
			{
				console.log(data);
				//showrhp(data);
				//alert(data);
				if(data.length > 0)
				{
					
					showrhp(data);
				}else{
					//$("#demo1").show();
					 $('#renewal_history_preview').append("<tr><td style='text-align:center;color:red;' colspan='9'>No Records Found</td></tr>");
					// $('#tab2').empty();
					//alert("No Record found");
				}
		
			}
		
		})
	
	
});
function showrhp(data)
{
	 for ( var i = 0, len = data.length; i < len; ++i) {
         var user = data[i];
         
         var type=user.visa_type;
         var visa=user.visa_number;
         if(user.visa_number==null)
        	 var visa="None";
         else
        	 var visa=user.visa_number;
         if(user.visa_type==1)
        	 var type="Business";
         else if(user.visa_type==2)
        	 var type="Education";
         else if(user.visa_type==3)
        	 var type="Residence";
         else if(user.visa_type==4)
        	 var type="Visit";
         else if(user.visa_type==5)
        	 var type="Other";
         
         var status=user.status;
         if( user.status=="check_eligibility")
        	 var status="Check Eligibility";
         if( user.status=="re_dirapproval1")
        	 var status="Pending Initial Approval ";
         if( user.status=="need_dtl_initial")
        	 var status="Need Further Details";
         if( user.status=="need_dtl_final")
        	 var status="Need Further Details";
         if( user.status=="re_geninvoice")
        	 var status="Generate Invoice";
         if( user.status=="re_invoiced")
        	 var status="Invoiced";
         if( user.status=="re_dirapproval2")
        	 var status="Pending Final Approval ";
         if( user.status=="re_renew_visa")
        	 var status="Renew Visa";
         if( user.status=="renewed")
        	 var status="Renewed";
         if( user.status=="cancelled")
        	 var status="Cancelled";
         if( user.status=="Rejected")
        	 var status="Rejected";
         
         var duration=user.duration;
         if(user.duration==1)
        	 var duration="1 Month";
         if(user.duration==3)
        	 var duration="3 Months";
         if(user.duration==6)
        	 var duration="6 Months";
         if(user.duration==12)
        	 var duration="12 Months";
         
         $('#renewal_history_preview').append("<tr><td>"+visa+"</td><td>"+user.passport_num+"</td><td>"+user.first_name+"</td><td>"+ user.nationality+"</td><td>"+user.gender+"</td><td>"+duration+"</td><td>"+type+"</td><td>"+status+"</td></tr>");
	 }
	}



/*visa renewal dirapproval passport details*/
jQuery(document).ready(function($){
	console.log("Ready");
	//alert("READY");
	$("#pass-details2").one("click",function(){
		var no=$("#passportno").val();
		console.log(no);
		$.ajax({
			type:"POST",
			url:"/visa/renewal/checkavailability/renewal_passdetails",
			data: { passport_num: no },
			success: function(data)
			{
				console.log(data);
				showrp(data);
				//alert(data);
		
			}
		
		})
	
	})
});
function showrp(data)
{
	 for ( var i = 0, len = data.length; i < len; ++i) {
         var user = data[i];
         
         $('#renewal_pass').append("<tr><td>"+user.passport_num+"</td><td>"+ user.nationality+"</td><td>Texas</td><td>30-jan-2010</td><td>30-jan-2020</td><td>Diplomatic</td></tr>");
 }
	}


/*visa renewal dirapproval passport details_preview*/

jQuery(document).ready(function($){
	console.log("Ready");
	//alert("READY");

		var no=$("#passportno").val();
		console.log(no);
		$.ajax({
			type:"POST",
			url:"/visa/renewal/checkavailability/renewal_passdetails/preview",
			data: { passport_num: no },
			success: function(data)
			{
				console.log(data);
				showrpp(data);
				//alert(data);
		
			}
		
		})
	

});
function showrpp(data)
{
	 for ( var i = 0, len = data.length; i < len; ++i) {
         var user = data[i];
         
         $('#renewal_pass_preview').append("<tr><td>"+user.passport_num+"</td><td>"+ user.nationality+"</td><td>Texas</td><td>30-jan-2010</td><td>30-jan-2020</td><td>Diplomatic</td></tr>");
 }
}







//JENCY 
/*SEARCH*/

function openNav() {
document.getElementById("mySidenav").style.width = "70%";
// document.getElementById("flipkart-navbar").style.width = "50%";
document.body.style.backgroundColor = "rgba(0,0,0,0.4)";
}

function closeNav() {
document.getElementById("mySidenav").style.width = "0";
document.body.style.backgroundColor = "rgba(0,0,0,0)";
}

/*SEARCHING BY VISA NUMBER*/

jQuery(document).ready(function($) {
	console.log("Ready");
	$("#tab").hide();
	//$('#search').one("click",(function() {
	$('#search').click(function() {
		//event.preventDefault();
		//$("#tab").hide();
		console.log("Serach ready");
		
		var no=$('#in').val();
		
			 console.log("dfffdf");
		$.ajax({
			type:"POST",
				url:"/visa/visa/search",
				data:{visa_no:no},
				success:function(data){
					console.log(data);
					if(data.length > 0)
					{
						
						search(data);
					}else{
						$("#tab").show();
						 $('#tab2').empty().append("<tr><td></td><td></td><td></td><td style='text-align:center;color:red;'>No Records Found</td><td></td><td></td><td></td><td></td></tr>");
						// $('#tab2').empty();
						//alert("No Record found");
					}
					
			
				}
		})
		
	//	location.reload();
	})
	
	$("#in").keypress(function(event){			//Enter key press
		if(event.which == 13)
			{ 
			$('#search').click();
			
			}
	})

	
});
function search(data){
	 $('#tab2').empty();
	 for ( var i = 0, len = data.length; i < len; ++i) {
         var user = data[i];
         console.log(user);
         console.log("length"+data.length);
         
         var status=user.status;
         if( user.status=="check")
        	 var status="Check Eligibility";
         if( user.status=="pending_approval1")
        	 var status="Pending Initial Approval";
         if( user.status=="need_dtl_initial")
        	 var status="Need Further Details";
         if( user.status=="need_dtl_final")
        	 var status="Need Further Details";
         if( user.status=="geninvoice")
        	 var status="Generate Invoice";
         if( user.status=="invoiced")
        	 var status="Invoiced";
         if( user.status=="pending_approval2")
        	 var status="Pending Final Approval";
         if( user.status=="issue_visa")
        	 var status="Issue visa";
         if( user.status=="issued")
        	 var status="Issued";
         if( user.status=="cancelled")
        	 var status="Cancelled";
         if( user.status=="Rejected")
        	 var status="Rejected";
         
         if(status=="Issued")
        	 {
        	 $("#tab").show();
             // $('#tab2').empty();
              $('#tab2').append("<tr><td>"+user.passport_num+
             		 "</td><td>"+ user.first_name+
             		 "</td><td>"+user.gender+
             		 "</td><td>"+user.sur_name+
             		 "</td><td>"+user.nationality+
             		 "</td><td>"+status+
             		 "</td><td><a href='/visa/cancel/application/"+user.id+"'><img  src='/visa/resources/images/cancel-visa.png' width='25' height='25'></a></td>" +
             		 "<td><a href='/visa/renewal/application/"+user.id+"'><img  src='/visa/resources/images/visarenew.png' width='25' height='25'></a></td></tr>");
           
              
        	 }
         else
        	 {
        	 $("#tab").show();
        	 // $('#tab2').empty();
        	 $('#tab2').append("<tr><td>"+user.passport_num+
        		 "</td><td>"+ user.first_name+
        		 "</td><td>"+user.gender+
        		 "</td><td>"+user.sur_name+
        		 "</td><td>"+user.nationality+
        		 "</td><td>"+status+
        		 "</td><td><a href='#"+user.id+"'><img  src='/visa/resources/images/disabled.png' width='25' height='25'></a></td>" +
        		 "<td><a href='#"+user.id+"'><img  src='/visa/resources/images/disabled.png' width='25' height='25'></a></td></tr>");
   
        	 }  
 }
}
/*
PREVIEW*/
/*$('.preview_disable').find('input, textarea, select').attr('disabled','disabled');*/
jQuery(document).ready(function($) {
	$('.preview_disable').find('input, textarea, select').attr("disabled", true);
	
	$(".visa-detail-table").hide();
	
	$("#cancel").click(function(e){
		e.preventDefault();
		var env = "test";
		if(env == "test"){
			var hostName = "/visa";
		}else{
			var hostName = "";
		}
		window.location.href = hostName+"/visa/listapplications";
		})
		
		$("#edit_preview").click(function(){
			parent.history.back();
			return false;
		})
		

		//*********** On Arrival ****************''//
//if(window.location.pathname == "/visa/arrival/arrivalform"){
		
		$("#duratn1").on('change', function(){
			var duration = $(this).find(":selected").val();
			$("#date-visa-issued").datepicker('setDate', new Date());
			var duration = $("#duratn1").find(":selected").val();
			var d = new Date();
			//console.log(d);
			
			var expiry_date = d.setMonth( d.getMonth( ) + parseInt(duration) );

			$("#visa-exp-date").datepicker('setDate', new Date(expiry_date));
		})
		
		
		
		
	//}
	
	if(window.location.pathname =="/visa/departure/scan"){
		
		var nationality = $("#arrival_nationality").val();
		var passport_num = $("#arrival_passportno").val();
		//if(nationality.)
		if(nationality.length > 0 && passport_num.length > 0){
		var data ={
				"nationality": nationality,
				"passport_num":passport_num,
		}
		today = new Date();  
		//console.log(moment(today).format('DD-MMM-YYYY'));
		var getVisa = getActiveVisaDetails(data);
		if(getVisa != " "){
			visa_issued_date = moment(new Date(getVisa.issued_date)).format('DD-MMM-YYYY');
				
			visa_expiry_date = moment(new Date(getVisa.expiry_date)).format('DD-MMM-YYYY');
			var htm_con = "<tr><td>"+ getVisa.visa_number +"</td><td>"+ visa_issued_date +"</td><td>"+ visa_expiry_date +"</td><td>"+ getVisa.visa_type+"</td></tr>";
		}else{
			var htm_con = "No Visa Founds";
		}
		console.log(htm_con);
		$("#departure_table tbody").append(htm_con);
		
		if(Date.parse(today) > Date.parse(getVisa.expiry_date)){
			//alert("Expiry date is greater");
			$('#checkout').prop('disabled', true);
			
		}else{
			//alert("Expiry Date is lesser");
			$('#overstayed').prop('disabled', true);
		}
		
		
		}
		
	}
if(window.location.pathname == "/visa/arrival/arrivalform"){
	
	$(".visa-detail-table").hide();
	
	setInterval(function(){
		console.log("Called");
		RefershPage();
	}, 6000);
	
	//*********** On Arrival ****************''//
	//$("#arrival_nationality").change(function(event){
		//alert("Nationality changed on Arrival");
		var nationality = $("#arrival_nationality").val();
		var passport_num = $("#arrival_passportno").val();
		//if(nationality.)
		if(nationality.length > 0 && passport_num.length > 0){
		var data ={
				"nationality":nationality,
				"passport_num":passport_num
				
		}
		
		var blackListed = isBlackListedfunc(data);
		console.log(blackListed);
		if( blackListed ){
			//show Blacklisted and do nothing
			$("#button_actions").hide();
			//alert("Blacklisted");
			
		}else{
			//alert("Not Blacklisted");
			$(".blacklisted-div").hide();
			//$(".visa-detail-table").show();
			
			//check isVisaRequired
			var visaRequired = isVisaRequired(data);
			console.log( visaRequired);
			
			if(visaRequired){
				//alert("Visa Required")
				//check if any active visa available
				var visaDetails = getActiveVisaDetails(data);
				
				if(visaDetails){
					/**
					 * Show Visa Details in 
					 * Table
					 */
					if(visaDetails != " "){
						visa_issued_date = moment(new Date(visaDetails.issued_date)).format('DD-MMM-YYYY');
							
						visa_expiry_date = moment(new Date(visaDetails.expiry_date)).format('DD-MMM-YYYY');
						var htm_con = "<tr><td>"+ visaDetails.visa_number +"</td><td>"+ visa_issued_date +"</td><td>"+ visa_expiry_date +"</td><td>"+ visaDetails.visa_type+"</td></tr>";
					}else{
						var htm_con = "No Visa Founds";
					}
					console.log(htm_con);
					$("#arrival_table tbody").append(htm_con);
					//alert("Visa Details Available")
					$(".visa-detail-table").show();
					$(".eligible").hide();
				}else{
					//alert("No Visa Found")
					
					/**
					 * Check if the Country
					 * is eligible for arrival visa
					 */
					counEligible = eligibleOnarrival(data);
					if(counEligible){
						//Show Eligible button
						//And allow for creating a new Application
						alert("Eligible");
						$(".checkout").hide();
						$(".onhold").hide();
						$(".rejected").hide();
						
					}else{
						//Put the Application on Hold
						//alert("Not Eligible and put it on Onhold")
					}
				}
				
			}else{
				
			}
		}
		
		}
	
	
	
	
	
}	
		
			
	
		//});
	
//Function to check is Passport is BlackListed.
function isBlackListedfunc(data){
	var is_blacklisted = false;
	$.ajax({
		  type: "post",
		  url: "/visa/arrival/isblacklisted",
		  cache: false,
		  async: false,  
		  data:data,
		  success: function(response){
			  console.log("BlackListed Response is:"+response)
			  if(response){
				  is_blacklisted = response
			  }
			  },
			  error: function(){      
			   alert('Error while request on BlackListed');
			  }
	})
	//console.log("Final blacklisted"+is_blacklisted);
	//return is_blacklisted;
	return is_blacklisted;
	
}

//Function to check is Visa Required

function isVisaRequired(data){
	var visa_required = true;
	$.ajax({
		  type: "post",
		  url: "/visa/arrival/isvisarequired",
		  cache: false, 
		  async: false,  
		  data:data,
		  success: function(response){
			  console.log(response)
			  if(!response){
				  visa_required = response;
			  }
			  },
			  error: function(){      
			   alert('Error while request.. on visa Required');
			  }
	})
	
	return visa_required;
}

//function to get active Visa details
function getActiveVisaDetails(data){
	var visadetails = "";
	$.ajax({
		  type: "post",
		  url: "/visa/arrival/getvisadetails",
		  cache: false, 
		  async: false,  
		  data:data,
		  success: function(response){
			  if(response){
				  visadetails = response;
			  }
			  console.log(response);
			 
			  },
			  error: function(){      
			   alert('Error while request.. getVisa');
			  }
	})
	return visadetails;
	
}

//function to check if country has OnArrival
function eligibleOnarrival(data){
	var eligible = true
	$.ajax({
		  type: "post",
		  url: "/visa/arrival/eligibleforOnarrival",
		  cache: false,
		  cache: false, 
		  data:data,
		  success: function(response){
			  if(!response){
				  eligible = false;
			  }
			 
			  },
			  error: function(){      
			   alert('Error while request.. eligible check');
			  }
	})
	return eligible;
	
}


function RefershPage(){
	$.ajax({
		  type: "post",
		  url: "/visa/arrival/checkdb",
		  cache: false,
		  async: false,  
		  success: function(response){
			  console.log("Response is working");
			  
			  if(response){
				  location.reload();
			  }
			 /* if(response){
				  is_blacklisted = response
			  }*/
			  },
			  error: function(){      
			   alert('Error while request on BlackListed');
			  }
	})
}


});

/************* Invoice DATE ******************/

jQuery(document).ready(function($) {
	console.log("DATE READY");
	var now = new Date();
	
	var day = ("0" + now.getDate()).slice(-2);
	var month = ("0" + (now.getMonth() + 1)).slice(-2);

	var today=(day)+"-"+(month)+"-"+now.getFullYear();
	console.log(today);
	
	$('#div1').append(today);

	
	/*$("#date").datepicker('setDate', new Date());*/
})


/****************Invoice popup**********************/

jQuery(document).ready(function(){
jQuery("#showmodal").click(function(){
//jQuery('#myModal123').modal('show');


var invoice_amt = $("#quantity").val();

if(invoice_amt == 0 || invoice_amt == '')
{
$("#inv").append("Invoice cannot be empty");
}
else
{

$('#myModal123').modal('show');



$("#amt").append(invoice_amt);
$("#amt1").append(invoice_amt);
var pro_fee=$("#quantity1").val();
console.log(pro_fee);
$("#amtp1").append(pro_fee);
$("#amtp2").append(pro_fee);

var x= parseInt(invoice_amt) + parseInt(pro_fee);
console.log("sum:"+x);
$("#amt3").append(x);
$("#amt4").append(x);

}
});
});

/********************Reason field director approval************************/


jQuery(document).ready(function($){
	//$("#reason").hide();

	$("#director_approval").change(function(){
		var status=$(this).val();
		if(status == 2 || status == 0)
			{
			$("#reason").show();
			}
		if(status ==1)
			{
			$("#reason").hide();
			}
		console.log(status);
	})
/************************Reason Validation***********************/	
		$("#pre").click(function(){
			var status=$("#director_approval").val();
			if(status == 0 || status == 2)
				{
		
					var aboutme = $("#resn").val();
					if (aboutme == "") 
					{
						var reson="Reason cannot be empty"
						$("#reason").append(reson);
			
						return false;
					}
				}
		
	})
	
/********************Director approval preview*********************/
	var dir=$("#director_approval1").val();
	console.log("final:"+dir);
	if(dir == 0 || dir == 2)
		{
		$("#reason1").show();
		}
	if(dir == 1)
		{
		$("#reason1").hide();
		}
	
	
	/*******************************Receipt no validation*************************************/
	
	/*$("#paysubmit").click(function(){
		var recpt=$("#payment").val();
		if(recpt == '' || recpt == 0)
			{
			$("#pay").append("Receipt number cannot be empty ");
			}
	})*/
	
	

/**********************Other in Duration**************************/	
	
	$("#dur").hide();
	$("#duratn1").change(function(){
		console.log("duration")
	var duratn=$("#duratn1").val()
	console.log(duratn)
	if(duratn == 1 || duratn == 3 || duratn == 6 || duratn == 12)
	{
		$("#dur").hide();
	}
	if(duratn == 0)
		{
		$("#dur").show();
		}
	
	})
	
/**********************Other in Duration- Preview**************************/	
	
	var durp=$("#duratnp").val();
	console.log("duration:"+durp);
	if(durp == 1 || durp == 3 || durp == 6 || durp == 12)
		{
		$("#durp").hide();
		}
	if(durp == 0)
		{
		$("#durp").show();
		}

	$("#duratn1").change(function(){
		var duratn=$("#duratn1").val()
		
		
	})
	
	
	
})


