	
/***************scanned-image thumbnail--starts*********************/
 jQuery(document).ready(function($) {
	// alert("load");
	
	/* $(".check_edit").click(function(e){
		 alert("inside edit");
		 window.location.reload(true);
		 })*/
	 
	 
	//alert("exp date:"+$("#depdate").val());
	 $("#sig_hide").hide();
	
	 if(window.location.href.split('/').length>6){
		$('#pre_submit').removeAttr('disabled');
	}
	
	 
	 /*//Disable Right Click 
	 $("html").on("contextmenu",function(e){
		   return false;
		});
	 */
	 
	/* $("#save").click(function(e){
		 alert("clicked");
		 var pass = $("#bk_passport_num").val();
		 if(pass ==''){e.preventDefault();
		 $("#passport_num_error").show();
		 }else{
				$("#passport_num_error").hide();
			}
		 var countryname = $("#countryname").val();
		 if(countryname == '')
		 {
			 e.preventDefault();
			 $("#nation_name_error").show();
			 }else{
					$("#nation_name_error").hide();
				}
		 var surname = $("#surname").val();
		 if(surname == '')
		 {
			 e.preventDefault();
			 $("#name_error").show();
			 }else{
					$("#name_error").hide();
				}
		 
		 var firstName = $("#firstName").val();
		 if(firstName == '')
		 {
			 e.preventDefault();
			 $("#first_name_error").show();
			 }else{
					$("#first_name_error").hide();
				}
		 var middleName = $("#middleName").val();
		 if(middleName == '')
		 {
			 e.preventDefault();
			 $("#middle_name_error").show();
			 }else{
					$("#middle_name_error").hide();
				}
		 
		 
		
	 })
	 */
	 $("#update_blacklist").click(function(e){
		 
		 var passnumm=$("#bk_passport_num").val();
		 var coun_try=$("#countryname").val();
		 var nationa_lity=$("#nationality").val();
		 var sur_name=$("#surname").val();
		 var first_name=$("#firstName").val();
		 var middl_name=$("#middleName").val();
		 var for_removal=$("#for_removal").val();
		 var reason=$("#reason").val();
		 var idd=$("#hid").val(); 
		 var error=0;
		 if(passnumm==""){
			 error=1;
			 $("#passport_num_error").show();
		 }
		 if(coun_try==""){
			 error=1;
			 $("#nation_name_error").show();
		 }
		 if(sur_name==""){
			 error=1;
			 $("#name_error").show();
		 }
		 if(first_name==""){
			 error=1;
			 $("#first_name_error").show();
		 }
		 if(for_removal==""){
			 error=1;
			 $("#date_error").show();
		 }
		 if(reason==""){
			 error=1;
			 $("#reason_error").show();
		 }
		 if(error==0)
		{
			$.ajax({
				type: "post",
	    		  url: "/visa/admin/blacklisted/edit/submit/",
	    		  cache: false,
	    		  data:{id:idd,passport_num :passnumm, nationality : nationa_lity,countryName:coun_try,surname:sur_name,firstName:first_name,middleName:middl_name,blacklisted_date:for_removal,blacklisted_reason:reason},
	    		  success: function( data ) {
	    			
	    				  swal({
	            			  title: "Updated Successfully",	            			 
	            			  type: "success",	            			 
	            			 // confirmButtonText: "Re-Generate",
	            			  closeOnConfirm: false
	            			},
	            			function(isConfirm){
	            			 if (isConfirm) {
	            				window.location.href="/visa/admin/list/blacklisted";
	            			}
	    		  }
	            			)
	    			  
	    		
	    		
	    	        	  
	    	        	//  console.log(data);
	    	          }
			})
		 
		}
		 
		 
	 })
	 
	
	 
	 
/***************************EDIT USER VALIDATION**************************************/
	 $("#edit_user").click(function(e){
			//alert("clicked");
	       var name=$("#name").val();
	       var email=$("#emailid").val();
	       var password=$("#password").val();
			if(name ==''){
				e.preventDefault();
				 $("#name_error").show();
			 }else{
					$("#name_error").hide();
				}
			if(email ==''){
				e.preventDefault();
				 $("#email_error").show();
			 }else{
					$("#email_error").hide();
				}
			if(password ==''){
				e.preventDefault();
				 $("#password_error").show();
			 }else{
					$("#password_error").hide();
				}
			var iss_sig=$("#sig").val();
			console.log("issue dir:"+iss_sig);
			var role_value=$('#roles').val();
			var sig=$("#director_signature").val();
			console.log("value dir:"+sig);
			var desi=$("#designation").val();
			if(role_value == 5 )
			{
				if(iss_sig == null || iss_sig == undefined || iss_sig == '')
				{
				if(sig == null || sig == undefined || sig == '')
				{
					e.preventDefault();
					$("#sig_error").show();
				}
				else
				{
					$("#sig_error").hide();
				}
				}
				if(desi == '')
				{
					e.preventDefault();
					$("#desi_error").show();
				}
				else
				{
					$("#desi_error").hide();
				}
			}
			
			else
				{
				$("#sig_error").hide();
				}
		})
		
/***************************NEW PASSWORD & CONFORIM PASSWORD VALIDATION**************************************/
		$("#edit_user_match").click(function(e){
		var newpassword=$("#newpass").val();
	    var conpassword=$("#conpass").val();
        var check = document.getElementById("changepass").checked;
        if(check==true){
        	//alert("inside check");
        	if(newpassword ==''){
				e.preventDefault();
				 $("#newpass_error").show();
			 }else{
					$("#newpass_error").hide();
				}
			if(conpassword ==''){
				e.preventDefault();
				 $("#conpass_error").show();
			 }else{
					$("#conpass_error").hide();
				}
			if(newpassword != conpassword && conpassword!='')
				{
				e.preventDefault();
				 $("#matchpass_error").show();
			 }else{
					$("#matchpass_error").hide();
				}		
        }
	})
	        $("#changepass").click(function () {
	        	$("#newpass").val('');
				$("#conpass").val('');
	        	
	            if ($(this).is(":checked")) {
	                $("#dvChange").show();
	                $("#normal").hide();
	            } else {
	                $("#dvChange").hide();
	                $("#normal").show();
	            }
	        });
	 $('.dis_right').bind('contextmenu', function(e) {
		    return false;
		}); 
	 
	 $(".datepicker_prev_past").datepicker({
			changeMonth: true,
	        changeYear: true,
	        yearRange: "-30:+100",
	        dateFormat: 'dd-M-yy',
	       
	   	});
	 
 /***************************DIRECT VISA ENTRY ISSUED DATE **************************************/	
		$(".datepicker_direct_issue").datepicker({
			changeMonth: true,
	        changeYear: true,
	        yearRange: "-30:+0",
	        dateFormat: 'dd-M-yy',
	        clickInput:true,
	        maxDate: new Date(),

		});
		
		//disabling after a particular date
		
		var min_date=$("#for_removal").val();
		
		//alert(min_date);
		
		$(".datepicker_removing_bans").datepicker({
			changeMonth: true,
	        changeYear: true,
	        yearRange: "-30:+50",
	        dateFormat: 'dd-M-yy',
	        clickInput:true,
	        minDate: new Date(),
			//maxDate: new Date(),
		});
		//Revidence 
		
		$("#cancel_reevidence").click(function(e){
			e.preventDefault();
			var env = "test";
			if(env == "test"){
				var hostName = "/visa";
			}else{
				var hostName = "";
			}
			window.location.href = hostName+"/renewal/reevidencelistapplications_byofficer";
			})
		
		$("#submit_reev_inv_pop").click(function(event){
			event.preventDefault();
			var id = $(this).attr('data-id');
			var remark=$(remarks).val();
			console.log("remarks"+remark);
			console.log("reevidence id:"+id);
			var invoiceNumber = $(".invno").html();
			$.ajax({
				type:"post",
				url:"/visa/visa/reevidenceInvoiceAjax",
				cache:false,
				data:{app_id:id,remarks:remark,invoice_number:invoiceNumber},
				success:function(data){
					
					console.log(data);
					if(parseInt(data.status_code)==0){
						 swal({
	            			  title: "Invoice Number Exists",
	            			  text: "Please Re-Generate Invoice",
	            			  type: "warning",
	            			  //showCancelButton: true,
	            			  confirmButtonClass: "btn-danger",
	            			  confirmButtonText: "Re-Generate",
	            			  closeOnConfirm: false
	            			},
	            			function(){
	            				location.reload();
	            			});
					}
					if(parseInt(data.status_code)==1){
						$("#submit_reev_inv_pop").attr('disabled','disabled');
						$(".inv_print_pop").removeAttr('disabled');
						$("#rev_email").removeAttr('disabled');
						$('.invno').html("").append(data.inv_num);
					}
					if(parseInt(data.status_code)==2){
						 swal({
	            			  title: "Invoiced Already",
	            			  text: "Return to List",
	            			  type: "warning",
	            			  //showCancelButton: true,
	            			  confirmButtonClass: "btn-danger",
	            			  confirmButtonText: "Return",
	            			  closeOnConfirm: false
	            			},
	            			function(){
	            				window.location("/visa/renewal/reevidencelistapplications_byofficer");
	            			});
					}
				}
			})
		})
/****invoice ajax issuance****/
$("#submit_invoice_pop").one("click",function(event){
	//  $("#submit_invoice_pop").click(function(event){
		$('#submit_invoice_pop').attr('disabled','disabled');
			event.preventDefault();
			var id = $(this).attr('data-id');
			var remark=$("#remarks").val();
			var invoiceNumber = $(".invno").html();
			var generatedTemplate = $(".invoice_template_append").html();
		//	alert(id);
			$.ajax({
				type: "post",
	    		  url: "/visa/visa/invoicepopupAjax",
	    		  cache: false,
	    		  data:{app_id : id, remarks : remark,invoice_number:invoiceNumber,generatedTemplate:generatedTemplate},
	    		  success: function( data ) {
	    			  console.log(data);
	    			  if(parseInt(data.status_code) == 0 ){
	    				  swal({
	            			  title: "Invoice Number Exists",
	            			  text: "Please Re-Generate Invoice",
	            			  type: "warning",
	            			  //showCancelButton: true,
	            			  confirmButtonClass: "btn-danger",
	            			  confirmButtonText: "Re-Generate",
	            			  closeOnConfirm: false
	            			},
	            			function(){
	            				location.reload();
	            			});
	    			  }
	    			  if(parseInt(data.status_code) == 1){
	    				  $('#submit_invoice_pop').attr('disabled','disabled');
	            		  $('.inv_print_pop').removeAttr('disabled');
	                	  $('#inv_email').removeAttr('disabled');
	                	  $('.invno').html("").append(data.inv_num);
	    			  }
	    			  if(parseInt(data.status_code)==2){
							 swal({
		            			  title: "Invoiced Already",
		            			  text: "Return to List",
		            			  type: "warning",
		            			  //showCancelButton: true,
		            			  confirmButtonClass: "btn-danger",
		            			  confirmButtonText: "Return",
		            			  closeOnConfirm: false
		            			},
		            			function(){
		            				window.location("/visa/visa/listapplications");
		            			});
						}
	    	          }
			})
		})
	 
/****renewal invoice****/
	
	$("#submit_renewal_invoice_pop").click(function(event){
		event.preventDefault();
		var id = $(this).attr('data-id');
		var remark=$("#remarks").val();
		var invoiceNumber = $(".invno").html();
		//alert(id);
		console.log(remark);
		$.ajax({
			type: "post",
    		  url: "/visa/visa/renewal_invoicepopupAjax",
    		  cache: false,
    		  data:{app_id : id, remarks : remark,invoice_number:invoiceNumber},
    		  success: function( data ) {
    			  console.log(data);
    			  if(parseInt(data.status_code) == 0 ){
    				  swal({
            			  title: "Invoice Number Exists",
            			  text: "Please Re-Generate Invoice",
            			  type: "warning",
            			  //showCancelButton: true,
            			  confirmButtonClass: "btn-danger",
            			  confirmButtonText: "Re-Generate",
            			  closeOnConfirm: false
            			},
            			function(){
            				location.reload();
            			});
    			  }
    			  if(parseInt(data.status_code) == 1){
    				  $('#submit_renewal_invoice_pop').attr('disabled','disabled');
            		  $('.inv_rev_email').removeAttr('disabled');
                	  $('.inv_rev_print').removeAttr('disabled');
                	  $('.invno').html("").append(data.inv_num);
    			  }
    			  if(parseInt(data.status_code)==2){
						 swal({
	            			  title: "Invoiced Already",
	            			  text: "Return to List",
	            			  type: "warning",
	            			  //showCancelButton: true,
	            			  confirmButtonClass: "btn-danger",
	            			  confirmButtonText: "Return",
	            			  closeOnConfirm: false
	            			},
	            			function(){
	            				window.location("/visa/visa/renewal/listapplications");
	            			});
						
					}
    			  /*if(data == id){
    				//  alert(data);
    				 // alert("inside if");
            		  $('#submit_renewal_invoice_pop').attr('disabled','disabled');
            		  $('.inv_rev_print').removeAttr('disabled');
                	  $('.inv_rev_email').removeAttr('disabled');
            	  }*/
    	        	  
    	        	  
    	        	  console.log(data);
    	          }
		})
		
	})
	 
/**** SPONSOR VALIDATION ****/	 
	 $("#sponsor_submit").click(function(e){
		 var spnsr_nam  = $("#sponsors_no").val();
		 if(spnsr_nam == ""){
			 e.preventDefault();
			 $("#sponsorsname_error").show();
		 }
	 })
	 
	 
	 $(".sp").hide();
	 var sponsr=$("#client-sponsr").val();

	 if(sponsr ==  "Other")
		 {
		 $(".sp").show();
		 }
	 
	 $("#client-sponsr").on('change',function(e){
		 var sponsr=$("#client-sponsr").val();
		// alert(sponsr);
		 if(sponsr ==  "Other")
			 {
			// alert("inside");
			 $(".sp").show();
			 }
		 if(sponsr != "Other"){
			 $(".sp").hide();
		 }
	 })
	 
	 $(".fee_waiver_change").change(function(event){
		 
		 var e = document.getElementById("fee-waiver1");
		 var strUser = e.options[e.selectedIndex].text;
		 
		 if(strUser=='Yes' ){
			 
			 $("#visa_fee").closest('div').parent().closest('div').fadeOut(); 
			 $("#processing_fee").closest('div').parent().closest('div').fadeOut();

			 
		 }else{
			 
			 $("#visa_fee").closest('div').parent().closest('div').fadeIn(); 
			 $("#processing_fee").closest('div').parent().closest('div').fadeIn();
			 
		 }
			 
		 
	 })
	 
	 var fee=$("#fee-waiver1").val();
	// alert("fee"+fee);
	/* if(fee=='Yes')
		 {
		 alert("inside p")
		 $("#visa_fee").closest('div').parent().closest('div').fadeOut(); 
		 $("#processing_fee").closest('div').parent().closest('div').fadeOut();

		 }
	 else{
		 
		 $("#visa_fee").closest('div').parent().closest('div').fadeIn(); 
		 $("#processing_fee").closest('div').parent().closest('div').fadeIn();
		 
	 }*/
	 
	 
/**** REPORT PDF GENERATION ****/	 
	 $("#btnPrint_report").click(function(event){
		 event.preventDefault();
		
	
		
			 var contents = $(".records_prints").html();
			 console.log(contents);
		        var frame1 = $('<iframe />');
		        frame1[0].name = "frame1";
		        frame1.css({ "position": "absolute", "top": "-1000000px" });
		        $("body").append(frame1);
		        var frameDoc = frame1[0].contentWindow ? frame1[0].contentWindow : frame1[0].contentDocument.document ? frame1[0].contentDocument.document : frame1[0].contentDocument;
		        frameDoc.document.open();
		        //Create a new HTML document.
		        //frameDoc.document.write('<html><head><title></title>');
		        /*frameDoc.document.write('</head><body>');*/
		        frameDoc.document.write('<html><head><title></title>');
                frameDoc.document.write('</head><style> .print_report_center{'
                        +'text-align:center !important;'
                        +'}'
                        +'</style>');
                frameDoc.document.write('<body>');
		        
		        //Append the external CSS file.
		        frameDoc.document.write('<link rel="stylesheet" type="text/css" href="/visa/resources/css/print.css">');
		        //Append the DIV contents.
		        frameDoc.document.write(contents);
		        frameDoc.document.write('</body></html>');
		        frameDoc.document.close();
		        setTimeout(function () {
		            window.frames["frame1"].focus();
		            window.frames["frame1"].print();
		            frame1.remove();
		        }, 500);
		        
		        //$(this).parents('form').submit()
		 });
	 
	 
	 
	 
	 
	 $("#special_fee").keypress(function(e)  {   
			//if the letter is not digit then display error and don't type anything    
		 if  (e.which != 8 && e.which != 0 && (e.which < 48 || e.which > 57))
			{        //display error message            
				return false;    
			} 
			});
	 $(".datepicker_exp").datepicker({changeMonth: false,
		 changeYear: false,
		 yearRange: "-100:-1",
		 dateFormat: 'dd-M-yy',
		 clickInput:false,
		 showOn: 'none',
		 });
	 
	 
	 
	 
	 var is_special_fee_invoice = $("#is_special_fee_invoice").val();
	// alert(is_special_fee_invoice);
	 if(is_special_fee_invoice){
		 
		// $("#visa_fee").closest('div').parent().closest('div').fadeOut(); 
		 $("#quantity1").closest('div').parent().closest('div').fadeOut();

		 
	 }
	 var preview_is_special_fee = $("#is_special_fee_preview").val();
	 //alert(preview_is_special_fee);
	 console.log(preview_is_special_fee);
	 if(preview_is_special_fee == "true" || fee=='Yes' || fee==1){
		 //alert("inside"+preview_is_special_fee);
		 $("#visa_fee").closest('div').parent().closest('div').fadeOut(); 
		 $("#processing_fee").closest('div').parent().closest('div').fadeOut();

		 
	 }else{
		 
		 $("#visa_fee").closest('div').parent().closest('div').fadeIn(); 
		 $("#processing_fee").closest('div').parent().closest('div').fadeIn();
		 
	 }
	
	 
	 if ($("#is_special_fee").is(':checked')){
		// alert("other");
		 $("#visa_fee").closest('div').parent().closest('div').fadeOut();
		 $("#processing_fee").closest('div').parent().closest('div').fadeOut();

		 $('#special_fee').attr("readonly", false)
		 $('#processing_fee').attr("readonly", false)
		}else{
			//alert("unchecked");
			//$(".visa_fee_div").fadeIn();
			// $('#special_fee').attr("readonly", true)
		}
	 /*if ($('#is_special_fee').is(":checked"))
	 {
	   // it is checked
		 alert("checked");
	 }*/
	 //$("#special_fee").attr('readonly', 'true');
	 $('#special_fee').attr("readonly", true) 
	 $("#is_special_fee").click(function(){
		 if ($('#is_special_fee').is(":checked")){
			// alert("checked");
			 $('#special_fee').attr("readonly", false);
			 $('#processing_fee').attr("readonly", false);

			 $("#visa_fee").closest('div').parent().closest('div').fadeOut();
			 $("#processing_fee").closest('div').parent().closest('div').fadeOut();

		 }else{
			// alert("unChecked");
			//
			// $("#special_fee").val("0.00");
			 $("#visa_fee").closest('div').parent().closest('div').fadeIn();
			 $("#processing_fee").closest('div').parent().closest('div').fadeIn();
			 $('#special_fee').attr("readonly", true)
			 $('#processing_fee').attr("readonly", false)

		 }
	 })

/***** DIRECTOR APPROVAL FORM VALIDATION *****/
	 
	 $("#pre_checks4").click(function(e){
		 
		//pass_issued_date
			var pass_issueddate=$("#pass_issue").val();
			//alert("pass issue"+pass_issueddate);
			if(pass_issueddate ==''){
				e.preventDefault();
				$("#pass_issue_error").show();
			}else{
				$("#pass_issue_error").hide();
			}
			//pass_expiry_date
			var pass_expirydate=$("#pass_expiry").val();
			//alert("pass expiry"+pass_expirydate);
			if(pass_expirydate ==''){
				e.preventDefault();
				$("#pass_expiry_error").show();
			}else{
				$("#pass_expiry_error").hide();
			}
			var today=new Date();
			var date = moment(new Date(today)).format('DD-MMM-YYYY');
			//alert(today);
			//alert(date);
			
			var date2 = moment(new Date(pass_issueddate)).format('DD-MMM-YYYY');
			var date1 = moment(new Date(pass_expirydate)).format('DD-MMM-YYYY');
			if(pass_issueddate !='' && pass_issueddate !== undefined && pass_expirydate !=''&& pass_expirydate !== undefined ){
				//alert("inside");

				if(pass_issueddate == pass_expirydate ||new Date(date1).getTime()< new Date(date2).getTime() || pass_expirydate == date){	
					e.preventDefault();
					$("#pass_expiry_invalid_error").show();
				}else{
					$("#pass_expiry_invalid_error").hide();

				}
			}
		 
		 var status=$("#director_approval").val();
			if(status == 2 || status == 1)
				{
		
					var aboutme = $("#resn").val();
					if (aboutme == "") 
					{
						var reson="Reason cannot be empty"
							$("#err").empty().append(reson);
						return false;
					}
				}
		 
			
			var natin=$("#nationality").val();
			var natin_code=$("#nationality_code").val();
			//alert(natin);
			if(natin == '' || natin_code == '')
			 {
				e.preventDefault();
				$("#nation_code_error").show();
			 }
			 else{
				 $("#nation_code_error").hide();
			 }
			
			var dateof=$("#dob").val();
		    if(dateof == ''){
		       e.preventDefault();
		        $("#dob_error").show();
		    }else{
		        $("#dob_error").hide();
		    }

			
			var surname=$("#sname").val();
			if(surname == ''){
				e.preventDefault();
				$("#sname_error").show();
			}else{
				$("#sname_error").hide();
			}
			
			var firstname=$("#fname").val();
				if(firstname == ''){
					e.preventDefault();
					$("#fname_error").show();
				}else{
					$("#fname_error").hide();
				}
			
			var email=$("#emailid").val();
			if(!ValidateEmail(email)){
				e.preventDefault();
				$("#email_error").show();
			}else{
				$("#email_error").hide();
			}
				 		
				 		var gender=$("#gendr").val();
				 		if(gender == "no")
						 {
							 e.preventDefault();
							 $("#gender_error").show();
						 }else{
							 $("#gender_error").hide();
						 }

			             
			             var duration=$("#duratn1").val();
				 		if(duration == 9)
						 {
							 e.preventDefault();
							 $("#duration_error").show();
						 }else{
							 $("#duration_error").hide();
						 }
				 		
				 		if(duration == 0)
				 			{
				 				 var month=$("#mon").val();
				 				if(month == '')
				 					{
				 					e.preventDefault();
					 				$("#month_error").show();
				 					}else{
				 						$("#month_error").hide();
				 					}
				 				
				 				var year=$("#dur_type").val();
				 				if(year == 9)
				 					{
				 					e.preventDefault();
					 				$("#year_error").show();
				 					}else{
				 						$("#year_error").hide();
				 					}
				 				
				 			}
				 		
				 		/*var exp=$("#quantity3").val();
				 		if(exp==""){
				 			e.preventDefault();
				 			$("#exp_error").show();
				 		}
				 		else
				 			{
				 			$("#exp_error").hide();
				 			}
*/
				 		var sponsr=$("#client-sponsr").val();
				 		//alert(sponsr);
				 		if(sponsr == "Other"){
				 			
				 			var sponsr_othr=$("#sponsor_other").val();
				 		//	alert("ddd"+sponsr_othr);
				 			if(sponsr_othr == '')
				 				{
				 				//alert("ddd"+sponsr_othr);
				 				e.preventDefault();
				 				$("#sothr_error").show();
				 				}
				 			else
				 				{
				 				$("#sothr_error").hide();
				 				}
				 		}
		 
		 
		 var classi=$("#classification").val();
		 //alert("classi:"+classi);
		 var special_fee=$("#special_fee").val();
		 if ($('#is_special_fee').is(":checked")){
				// alert("checked");
			 if(special_fee == ''  || special_fee == 0){
				// alert("inside");
					e.preventDefault();
					$("#special_fee_error").show();
				}else{
					$("#special_fee_error").hide();
				}
				
			 }
		 
		 
		 if(classi == "no")
		 {
			 e.preventDefault();
		 $("#classi_error").show();
		 }
		 else{
			 $("#classi_error").hide();
		 }
		 var catgry=$("#categry").val();
		 //alert("catgry:"+catgry);
		 if(catgry == 'no')
	 
		 {
			 e.preventDefault();
			 $("#category_error").show();
		 }
		 else
		 {
			 $("#category_error").hide();
		 }
		 var arri=$("#quantity2").val();
			//alert("arrival:"+arri);
			var expi=$("#quantity3").val();
			//alert("expiry:"+expi);
			if(arri !="" && expi == "")
				{
				e.preventDefault();
				$("#arri_error").show();
				}
			else
				{
				$("#arri_error").hide();
				}
	 })
	 
	 
	 
	
	 
	 
	
			 
	 $("#categry").change(function(event){
		 event.preventDefault();
		 //alert("called");
		 var id = $(this).val();
		// alert(id);
		 $.ajax({		 
			 type: "post",			 
			 url: "/visa/visa/visaCategory/byId",			 
			 cache: false,    			 
			 data:{cat_id:id},			 
			/* beforeSend: function(){
				 swal({					  
					 title: "",					  
					 text: "Successfully updated",					  
					 showConfirmButton: false					
					 });        
				 },	*/	          
				 success: function( data ) {
					 //swal("Email", "Sent Successfully", "success");	        	 
					 console.log(data);
					 append(data);
					 }	       
				 });		 	 
	 })
				 
		 
	 
	 function append(data){
			
		//alert(data.fees);
	    $('#visa_fee').val(data.fees);
	    $('#processing_fee').val(data.processing_fees);
			  
		 
	 }
	 
	 // *** PRINT PASSANGER ****//
	 $("#passanger_print").click(function(event){
		 window.print();
	 })
	 
/******* PRINT GENERATION *******/	 
	 $("#inv_print").click(function(event){
		 event.preventDefault();
		 //alert("called");
		 var contents = $(".invoice_template_append").html();
		 console.log(contents);
	        var frame1 = $('<iframe />');
	        frame1[0].name = "frame1";
	        frame1.css({ "position": "absolute", "top": "-1000000px" });
	        $("body").append(frame1);
	        var frameDoc = frame1[0].contentWindow ? frame1[0].contentWindow : frame1[0].contentDocument.document ? frame1[0].contentDocument.document : frame1[0].contentDocument;
	        frameDoc.document.open();
	        //Create a new HTML document.
	        frameDoc.document.write('<html><head><title></title>');
	        frameDoc.document.write('</head>');
	        //Append the external CSS file.
	        frameDoc.document.write('</head><style> .invtemplate_to {'	        	  
	        	    +'float:left !important;'
	        	     +'width:700px !important;'
	        	    /* +'border: 1px solid #B0C4DE;'*/
	        	    /* +'border-radius: 20px;'  */
	        	     +'padding: 10px 10px;}'
	        	     +'.invtemplate_date {'
	        	     +'float: left !important;'
	        	     +'width:300px !important;'
	        	    /* +'border: 1px solid #B0C4DE;'
	        	     +'border-radius: 20px;'*/
	        	     +'padding: 10px 10px;}'
	        	     +'.invtemplate_to_date {'
	        	    /* +'margin-top: 50px;'	    */
	            +'height: 30px !important;'
        	   +'width: 900px !important;'
	        	     +'}'
	        	     +'.inv_topdiv {'
	        	    +'height: 70px !important;'
	        	     +'width: 900px !important;'
	        	     +'}'	
	        	     +'.invoice_template_append{'
	        	     +'}'
	        	     +'.table tbody tr th {'
	        	     +'border: 1px solid #D3D3D3;'
	        	     +'}'		
	        	     +'.table tbody tr td{'
	        	     +'vertical-align: middle;'
	        	     +'word-wrap: break-word;'
	        	     +'border: 1px solid #D3D3D3;'
	        	     +'}'
	        	     +'.inv_acc_details{'
	        	     +'float:left !important;'
	        	     +'}'
	        	     +'.invoice_template_append {'
	        	     +'width: 800px !important;'
	        	     +'margin: 0 auto !important;'
	        	     +'}'
	        	     +'.invoice_template_append p{'
	        	     +'font-size: 20px !important;'
    				+'}'	
    				+'table.table.table-striped.tableinv{'   				
    				+'width:900px!important;'
    				+'margin:0 auto !important;'
    				+'}'
					+'.table_invtemplate{'
					+'width:900px!important;'
					+'color:#ff0000;'
					+'}'
	        	     +'</style>'
	   );
	        frameDoc.document.write('<link rel="stylesheet" type="text/css" href="/visa/resources/css/print.css"><body>');
	        //Append the DIV contents.
	        frameDoc.document.write(contents);
	        frameDoc.document.write('</body></html>');
	        frameDoc.document.close();
	        setTimeout(function () {
	            window.frames["frame1"].focus();
	            window.frames["frame1"].print();
	            frame1.remove();
	        }, 500);
	 })
	  
		 
	 
	 
	 
	 /*$("#inv_print").click(function(event){
		 event.preventDefault();
		 //alert("called");
		 var contents = $(".invoice_template_append").html();
		 console.log(contents);
	        var frame1 = $('<iframe />');
	        frame1[0].name = "frame1";
	        frame1.css({ "position": "absolute", "top": "-1000000px" });
	        $("body").append(frame1);
	        var frameDoc = frame1[0].contentWindow ? frame1[0].contentWindow : frame1[0].contentDocument.document ? frame1[0].contentDocument.document : frame1[0].contentDocument;
	        frameDoc.document.open();
	        //Create a new HTML document.
	        frameDoc.document.write('<html><head><title></title>');
	        frameDoc.document.write('</head><body>');
	        //Append the external CSS file.
	        frameDoc.document.write('<link rel="stylesheet" type="text/css" href="/visa/resources/css/print.css">');
	        //Append the DIV contents.
	        frameDoc.document.write(contents);
	        frameDoc.document.write('</body></html>');
	        frameDoc.document.close();
	        setTimeout(function () {
	            window.frames["frame1"].focus();
	            window.frames["frame1"].print();
	            frame1.remove();
	        }, 500);
	 })
	 */
	 
/*** RENEWAL EMIAL****/	 
	 $("#inv_rev_email").click(function(e){
		 e.preventDefault();
		 var in_type = "old";
			var id = $(this).attr('data-id');
			var splitted_id = id.split("_");
			var template = $(".invoice_template_append").html();
			if(splitted_id[0] == "new"){
				in_type = "new";
			}
					$.ajax({
	        	type: "post",
	      		  url: "/visa/visa/renewal/invoice/email",
	      		  cache: false,    
	      		  data:{app_id: splitted_id[1],in_type:in_type,template:template},
	      		  beforeSend: function(){
		            	swal({
							  title: "",
							  text: "Sending Email...",
							  showConfirmButton: false
							});
		            	
	              },
	          success: function( data ) {
	        	  //$(".invoice_template_append").html("").append(data);
	        	  if(data == "no"){
						swal("Email", "No Email Found","error");
					}else{
						
						swal("Email", "Sent Successfully", "success");
					}
	        	  console.log(data);
	          }
	        });
		 
	 })
	 
	 
	 $(".inv_rev_email").click(function(e){
		 e.preventDefault();
		 var in_type = "old";
			var id = $(this).attr('data-id');
			var splitted_id = id.split("_");
			var template = $(".invoice_template_append").html();
			if(splitted_id[0] == "new"){
				in_type = "new";
			}
					$.ajax({
	        	type: "post",
	      		  url: "/visa/visa/renewal/invoice/email",
	      		  cache: false,    
	      		  data:{app_id: splitted_id[1],in_type:in_type,template:template},
	      		  beforeSend: function(){
		            	swal({
							  title: "",
							  text: "Sending Email...",
							  showConfirmButton: false
							});
		            	
	              },
	          success: function( data ) {
	        	  //$(".invoice_template_append").html("").append(data);
	        	  if(data == "no"){
						swal("Email", "No Email Found","error");
					}else{
						
						swal("Email", "Sent Successfully", "success");
					}
	        	  console.log(data);
	          }
	        });
		 
	 })
	 
/**** REEVIDENCE EMIAL****/	 
	 $(".inv_revi_email").click(function(e){
		 e.preventDefault();
		 var in_type = "old";
			var id = $(this).attr('id');
			var splitted_id = id.split("_");
			var template = $(".invoice_template_append").html();
			if(splitted_id[0] == "new"){
				in_type = "new";
			}
					$.ajax({
	        	type: "post",
	      		  url: "/visa/visa/revidence/invoice/email",
	      		  cache: false,    
	      		  data:{app_id: splitted_id[1],in_type:in_type,template:template},
	      		  beforeSend: function(){
		            	swal({
							  title: "",
							  text: "Sending Email...",
							  showConfirmButton: false
							});
		            	
	              },
	          success: function( data ) {
	        	  //$(".invoice_template_append").html("").append(data);
	        	  if(data == "no"){
						swal("Email", "No Email Found","error");
					}else{
						
						swal("Email", "Sent Successfully", "success");
					}
	        	  console.log(data);
	          }
	        });
		 
	 })
/**** ISSUANCE EMAIL ****/ 
	 $(".inv_email").click(function(e){
		e.preventDefault();
		var in_type = "old";
		var id = $(this).attr('data-id');
		var splitted_id = id.split("_");
		var template = $(".invoice_template_append").html();
		if(splitted_id[0] == "new"){
			in_type = "new";
		}
				$.ajax({
        	type: "post",
      		  url: "/visa/visa/send/invoice/email",
      		  cache: false,    
      		  data:{app_id: splitted_id[1],in_type:in_type,template:template},
      		  beforeSend: function(){
	            	swal({
						  title: "",
						  text: "Sending Email...",
						  showConfirmButton: false
						});
	            	
              },
          success: function( data ) {
        	  //$(".invoice_template_append").html("").append(data);
        	  if(data == "no"){
					swal("Email", "No Email Found","error");
				}else{
					
					swal("Email", "Sent Successfully", "success");
				}
        	  console.log(data);
          }
        });
		
	})
	 
	 
	 
	 function ValidateEmail(mail)   {
		    //var x = document.forms["myForm"]["email"].value;
		    var atpos = mail.indexOf("@");
		    var dotpos = mail.lastIndexOf(".");
		    if (atpos<1 || dotpos<atpos+2 || dotpos+2>=mail.length) {
		        //alert("Not a valid e-mail address");
		        return false;
		    }else{
		    	return true;
		    }
		    }  
	 $("#u_phno").keypress(function(e)  {   
			//if the letter is not digit then display error and don't type anything    
			if (e.which != 8 && e.which != 0 && (e.which < 48 || e.which > 57))
			{        //display error message            
				return false;    
			} 
			});
/***** Update data if email,phone no, dob are not present *****/	 
	 $(".update_personal_data").click(function(event){
		 event.preventDefault();
		 var app_id = $(this).attr("data-id");
		 var u_phone = "";
		 var u_emailid = "";
		 var u_dob = "";
		 var u_gender="";
		 u_phone = $("#u_phno").val();
		 u_emailid = $("#u_emailid").val();
		 u_dob = $("#u_dob").val();
		 u_gender=$("#u_gender").val();

		 if(!ValidateEmail(u_emailid)){
				$("#uemail_error").show();
				return false;
			}else{
				$("#uemail_error").hide();
			}
		 
		 var data={
				 app_id:app_id,
				 phone_number : u_phone,
				 email:u_emailid,
				 dob:u_dob,
				 gender:u_gender,
		 }
		 
		 
		 $.ajax({
	            type: "POST",
	            url: " /visa/visa/updatePersonalData",
	            data: data,
	            beforeSend: function(){
	            	
          },
	            success: function (data) {
	            	if(data == "ok"){
	            		$("#phno").val(u_phone);
	            		$("#emailid").val(u_emailid);
	            		$("#dob").val(u_dob);
	            		$("#gendr").val(u_gender);
	            		//$("#rgendr").val(u_gender);
						swal("Success!", " Updated Successfully","success");
					}
	            	$('#personalupdate').modal('toggle');
			}
	})
	 })
	 
	 $("#send_rev_email").click(function(){
		// alert("called");
		 var rev_id = $(this).attr("data-id");
		 if(rev_id != ""){
			 $.ajax({
		            type: "POST",
		            url: " /visa/renewal/reevidenced/sendvisaemail",
		            data: { rev_id:rev_id},
		            beforeSend: function(){
		            	
		            	swal({
							  title: "",
							  text: "Sending Email...",
							  showConfirmButton: false
							});
		            	
	                },
		            success: function (data) {
		            	if(data == "no"){
							swal("Email", "No Email Found","error");
						}else{
							
							swal("Email", "Sent Successfully", "success");
						}
	
				}
		})
			 
		 }
	 })
	 
	 $(".rev_id_print_c").click(function(){
			var rev_id = $(this).attr("data-id");
			//alert(rev_id);
			
			 if(rev_id != ""){
				 $.ajax({
			            type: "POST",
			            url: " /visa/renewal/reevidenced/visaletter",
			            data: { rev_id:rev_id},
			            beforeSend: function(){
			            	
		                },
			            success: function (data) {
			            	$(".visa_letter_append").html("").append(data);
						
		
					}
			})
				 
			 }
		})
	 
 //reevidence-view-history
	 $("#view-rev-hist").one("click",function(){
		 //alert("clicked");
			//var no=$("#passportno_old").val();
		 var no=$("#passportno").val();
			console.log("yes");
			console.log(no);
			$.ajax({
				type:"POST",
				url:"/visa/reevidence/checkavailability/viewhist",
				data: { passport_num: no },
				success: function(data)
				{
					console.log(data);
					if(data.length > 0)
					{
						
						show_reevidence_new(data);
						//show_reevidence(data);

					
					}
					else{
						
						 $('#results_reevidence').append("<tr><td style='text-align:center;color:red;' colspan='10'>No Records Found</td></tr>");
					}
				}
			})	
		})
		
		
		
		
		function show_reevidence_new(data)
        {
		 var active;
		 	console.log("inside show data");
		 	for ( var i = 0, len=data.length; i < len; ++i) {
		 		
		 		var user = data[i];
		 		//alert(user.status);
		 		//var status=user.status;
		 		if(user.status=="reevidence_check_eligibility")
		 			var status="Check Eligibility";
		 		if(user.status=="geninvoice")
		 			var	status="Generate invoice";
		 		if(user.status=="pending_approval1")
		 			var status="Pending Approval";
		 		if(user.status=="invoiced")
		 			var status="Invoiced";
		 		if(user.status=="reevidence")
		 			var	status="Issue Re-evidence";
		 		if(user.status=="reevidenced")
		 			var	status="Re-evidenced";
		 		if(user.status=="rev_need_dtl")
		 			var status="Need Further Details";
		 		if(user.status=="cancelled")
		 			var	status="Cancelled";
		 		if(user.status=="rejected")
		 			var	status="Rejected";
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
		         if( user.status=="renewed")
		        	 var status="Renewed";
		         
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
		        
		 		
		 		//alert("is_cancelled"+user.visainfo.is_cancelled);
		 		//alert("is renewed"+user.visainfo.is_renewed);
		 		console.log(data[i]);
		 		var reevidenced=user.passport_info.rev_id;
		 		//alert(reevidenced);
		 		if(reevidenced==1)
		 			{
		 			active="Inactive";
		 			}
		 		else{
		 			active="Active";
		 		}
		 		
		 		var expiry_date = moment(new Date(user.visainfo.expiry_date)).format('DD-MMM-YYYY');
		 		// $('#results_reevidence').append("<tr><td>"+user.visainfo.visa_number+"</td><td>"+user.passport_info.passport_num+"</td><td>"+ user.passport_info.first_name+"</td><td>"+user.passport_info.nationality+"</td><td>"+user.passport_info.gender+"</td><td>"+user.visainfo.duration+ " Month</td><td>"+user.visainfo.visa_type+"</td><td>"+expiry_date+"</td><td>"+status+"</td><td>"+active+"</td></tr>");
		 		
		 	 if(user.duration==1)
	        	{
				 	 $('#results_reevidence').append("<tr><td>"+user.visainfo.visa_number+"</td><td>"+user.passport_info.passport_num+"</td><td>"+ user.passport_info.first_name+"</td><td>"+user.passport_info.nationality+"</td><td>"+user.passport_info.gender+"</td><td>"+duration+ " Month</td><td>"+user.visainfo.visa_type+"</td><td>"+expiry_date+"</td><td>"+status+"</td><td>"+active+"</td></tr>");

	        	 }
	         else if(user.duration == null)
	    	 {
		 	 $('#results_reevidence').append("<tr><td>"+user.visainfo.visa_number+"</td><td>"+user.passport_info.passport_num+"</td><td>"+ user.passport_info.first_name+"</td><td>"+user.passport_info.nationality+"</td><td>"+user.passport_info.gender+"</td><td>Nil(direct entry)</td><td>"+user.visainfo.visa_type+"</td><td>"+expiry_date+"</td><td>"+status+"</td><td>"+active+"</td></tr>");

	    	 }
	         else 
	        	 {
			 	 $('#results_reevidence').append("<tr><td>"+user.visainfo.visa_number+"</td><td>"+user.passport_info.passport_num+"</td><td>"+ user.passport_info.first_name+"</td><td>"+user.passport_info.nationality+"</td><td>"+user.passport_info.gender+"</td><td>"+duration+" Months</td><td>"+user.visainfo.visa_type+"</td><td>"+expiry_date+"</td><td>"+status+"</td><td>"+active+"</td></tr>");

	        	 
	        	 }
		 		
		 	}
       }
	   
	 function show_reevidence_preview_new(data)
     {
		/* var active;
		 	console.log("inside show data");
		 	for ( var i = 0, len=data.length; i < len; ++i) {
		 		var user = data[i];
		 		console.log(data[i]);
		 		var reevidenced=user.passport_info.rev_id;
		 		//alert(reevidenced);
		 		if(reevidenced==1)
		 			{
		 			active="Inactive";
		 			}
		 		else{
		 			active="Active";
		 		}
		 		
		 		var expiry_date = moment(new Date(user.visainfo.expiry_date)).format('DD-MMM-YYYY');
		 		*/
		 
		 var active;
		 	console.log("inside show data");
		 	for ( var i = 0, len=data.length; i < len; ++i) {
		 		
		 		var user = data[i];
		 		//alert(user.status);
		 		//var status=user.status;
		 		if(user.status=="reevidence_check_eligibility")
		 			var status="Check Eligibility";
		 		if(user.status=="geninvoice")
		 			var	status="Generate invoice";
		 		if(user.status=="pending_approval1")
		 			var status="Pending Approval";
		 		if(user.status=="invoiced")
		 			var status="Invoiced";
		 		if(user.status=="reevidence")
		 			var	status="Issue Re-evidence";
		 		if(user.status=="reevidenced")
		 			var	status="Re-evidenced";
		 		if(user.status=="rev_need_dtl")
		 			var status="Need Further Details";
		 		if(user.status=="cancelled")
		 			var	status="Cancelled";
		 		if(user.status=="rejected")
		 			var	status="Rejected";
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
		         if( user.status=="renewed")
		        	 var status="Renewed";
		         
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
		           
		 		
		 		//alert("is_cancelled"+user.visainfo.is_cancelled);
		 		//alert("is renewed"+user.visainfo.is_renewed);
		 		console.log(data[i]);
		 		var reevidenced=user.passport_info.rev_id;
		 		//alert(reevidenced);
		 		if(reevidenced==1)
		 			{
		 			active="Inactive";
		 			}
		 		else{
		 			active="Active";
		 		}
		 		
		 		var expiry_date = moment(new Date(user.visainfo.expiry_date)).format('DD-MMM-YYYY');
		 		
		 
		// $('#results_reevidence_preview').append("<tr><td>"+user.visainfo.visa_number +"</td><td>"+user.passport_info.passport_num+"</td><td>"+ user.passport_info.first_name+"</td><td>"+user.passport_info.nationality+"</td><td>"+user.passport_info.gender+"</td><td>"+user.visainfo.duration+" Month</td><td>"+user.visainfo.visa_type+"</td><td>"+expiry_date+"</td><td>"+status+"</td><td>"+active+"</td></tr>");
		 
		 		if(user.duration==1)
	        	{
				 	 $('#results_reevidence_preview').append("<tr><td>"+user.visainfo.visa_number+"</td><td>"+user.passport_info.passport_num+"</td><td>"+ user.passport_info.first_name+"</td><td>"+user.passport_info.nationality+"</td><td>"+user.passport_info.gender+"</td><td>"+duration+ " Month</td><td>"+user.visainfo.visa_type+"</td><td>"+expiry_date+"</td><td>"+status+"</td><td>"+active+"</td></tr>");

	        	 }
	         else if(user.duration == null)
	    	 {
		 	 $('#results_reevidence_preview').append("<tr><td>"+user.visainfo.visa_number+"</td><td>"+user.passport_info.passport_num+"</td><td>"+ user.passport_info.first_name+"</td><td>"+user.passport_info.nationality+"</td><td>"+user.passport_info.gender+"</td><td>Nil(direct entry)</td><td>"+user.visainfo.visa_type+"</td><td>"+expiry_date+"</td><td>"+status+"</td><td>"+active+"</td></tr>");

	    	 }
	         else 
	        	 {
			 	 $('#results_reevidence_preview').append("<tr><td>"+user.visainfo.visa_number+"</td><td>"+user.passport_info.passport_num+"</td><td>"+ user.passport_info.first_name+"</td><td>"+user.passport_info.nationality+"</td><td>"+user.passport_info.gender+"</td><td>"+duration+" Months</td><td>"+user.visainfo.visa_type+"</td><td>"+expiry_date+"</td><td>"+status+"</td><td>"+active+"</td></tr>");

	        	 
	        	 }
		 	}
    }
	   
	 
	 
//reevidence history preview
		var no=$("#passportno_old").val();
		console.log("yes");
		console.log(no);
		$.ajax({
			type:"POST",
			url:"/visa/reevidence/checkavailability/viewhist",
			data: { passport_num: no },
			success: function(data)
			{
				console.log(data);
				if(data.length > 0)
				{
					
					//show_reevidence_preview(data);
					show_reevidence_preview_new(data);
					
					
				}
				else{
					
					 $('#results_reevidence_preview').append("<tr><td style='text-align:center;color:red;' colspan='10'>No Records Found</td></tr>");
				}
			}
		})	
	

		
		
		
		
		$("#rev-pass-details").one("click",function(){
		var prepassid=$("#revidd").val();
		var revid=$("#revid").val();
		//var no=$("#passportno_old").val();
		var no=$("#passportno").val();
		console.log("revid in console"+revid);
		var id=$("#aid").val();
		console.log("id in pass check:"+id);
		//var no=$("#passportno").val();
		console.log(no);
		$.ajax({
			type:"POST",
			url:"/visa/reevidence/checkavailability/passdetails",
			data: { passport_num: no,rev_id:prepassid },
			success: function(data)
			{
				console.log(data);
				show1_reevidence_passdetails(data);
			}
		
		})
	
	})
		
	
	    var prepassid=$("#revidd").val();
		var revid=$("#revid").val();
		var noo=$("#passportno_old").val();
		console.log("revid in console"+revid);
		var id=$("#aid").val();
		console.log("id in pass check:"+id);
		console.log(no);
		$.ajax({
			type:"POST",
			url:"/visa/reevidence/checkavailability/passdetails",
			data: { passport_num: noo,rev_id:prepassid },
			success: function(data)
			{
				console.log(data);
				show1_reevidence_passdetails_preview(data);
			}
		
		

	})
		
		
		
		
 });
 
 //reevidence passport details preview
 

 
 
		
		function show_reevidence(data)
        {
	
	   console.log("inside show data");
	   for ( var i = 0, len=data.length; i < len; ++i) {
	
         var user = data[i];
       //  alert("v"+ data[i]);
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
         else if (user.visa_type==5)
        	 var type="Other";
        else 
        	 var type=user.visa_type;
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
         if( user.status=="renewed")
        	 var status="Renewed";
         
         var exp_date=user.expiry_date;
         
        /* var renewed=user.is_renewed;
         if(renewed == 0)
       	  {
       	  var active="Active";
       	  }
         else{
       	  var active="Inactive";
         }
         var expired=user.is_expired;
         if(expired == 0)
       	  {
       	  var active="Active";
       	  }
         else{
       	  var active="Inactive";
         }*/
         
         var renewed=user.is_renewed;
         var expired=user.is_expired;
         var cancelled=user.is_cancelled;
         if(renewed==1 || expired==1 || cancelled == 1 || user.status == "Rejected" || user.status == "cancelled")
         {
        	 var active="Inactive";
        	 }
         else{
        	 var active="Active";
        	 }
        
         
         // alert(exp_date);
         
          var expiry_date = moment(new Date(exp_date)).format('DD-MMM-YYYY');
      
          console.log("expiry date in renewal:"+expiry_date);
        
         
         
         var duration=user.duration;
         if(user.duration==1)
        	 {
        	 
                 $('#results_reevidence').append("<tr><td>"+visa+"</td><td>"+user.passport_num+"</td><td>"+user.first_name+"</td><td>"+user.nationality+"</td><td>"+user.gender+"</td><td>"+duration+ " Month</td><td>"+type+"</td><td>"+expiry_date+"</td><td>"+status+"</td><td>"+active+"</td></tr>");
        	 }
         else if(user.duration == null)
    	 {
         $('#results_reevidence').append("<tr><td>"+visa+"</td><td>"+user.passport_num+"</td><td>"+ user.first_name+"</td><td>"+user.nationality+"</td><td>"+user.gender+"</td><td>Nil(direct entry)</td><td>"+type+"</td><td>"+expiry_date+"</td><td>"+status+"</td><td>"+active+"</td></tr>");

    	 
    	 }
         else 
        	 {
             $('#results_reevidence').append("<tr><td>"+visa+"</td><td>"+user.passport_num+"</td><td>"+ user.first_name+"</td><td>"+user.nationality+"</td><td>"+user.gender+"</td><td>"+duration+" Months</td><td>"+type+"</td><td>"+expiry_date+"</td><td>"+status+"</td><td>"+active+"</td></tr>");

        	 
        	 }
	 }
	
}

	//reevidence preview
	function show_reevidence_preview(data)
    {

console.log("inside show data");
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
     else if (user.visa_type==5)
    	 var type="Other";
    else 
    	 var type=user.visa_type;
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
     
     var exp_date=user.expiry_date;
     
    /* var renewed=user.is_renewed;
     if(renewed == 0)
   	  {
   	  var active="Active";
   	  }
     else{
   	  var active="Inactive";
     }
     var expired=user.is_expired;
     if(expired == 0)
   	  {
   	  var active="Active";
   	  }
     else{
   	  var active="Inactive";
     }*/
     
     var renewed=user.is_renewed;
     var expired=user.is_expired;
     var cancelled=user.is_cancelled;
     if(renewed==1 || expired==1 || cancelled == 1 || user.status == "Rejected" || user.status == "cancelled")
     {
    	 var active="Inactive";
    	 }
     else{
    	 var active="Active";
    	 }
     
     // alert(exp_date);
      var expiry_date = moment(new Date(exp_date)).format('DD-MMM-YYYY');
  
      console.log("expiry date in renewal:"+expiry_date);
    
     
     var duration=user.duration;
     if(user.duration==1)
    	 {
    	 
             $('#results_reevidence_preview').append("<tr><td>"+user.passport_num+"</td><td>"+visa+"</td><td>"+ user.first_name+"</td><td>"+user.nationality+"</td><td>"+user.gender+"</td><td>"+duration+ " Month</td><td>"+type+"</td><td>"+expiry_date+"</td><td>"+status+"</td><td>"+active+"</td></tr>");
    	 }
     else if(user.duration == null)
	 {
     $('#results_reevidence_preview').append("<tr><td>"+user.passport_num+"</td><td>"+visa+"</td><td>"+ user.first_name+"</td><td>"+user.nationality+"</td><td>"+user.gender+"</td><td>Nil(direct entry)</td><td>"+type+"</td><td>"+expiry_date+"</td><td>"+status+"</td><td>"+active+"</td></tr>");

	 
	 }
     else 
    	 {
         $('#results_reevidence_preview').append("<tr><td>"+user.passport_num+"</td><td>"+visa+"</td><td>"+ user.first_name+"</td><td>"+user.nationality+"</td><td>"+user.gender+"</td><td>"+duration+" Months</td><td>"+type+"</td><td>"+expiry_date+"</td><td>"+status+"</td><td>"+active+"</td></tr>");

    	 
    	 }
 }

}

	
		
		
	//reevidence-passport details
		function show1_reevidence_passdetails(data)
		{
			 for ( var i = 0, len = data.length; i < len; ++i) {
		         var user = data[i];
		         
		         
		         $('#results1_reevidence').append("<tr><td>"+user.passport_num+"</td><td>"+user.country_name+"</td><td>"+ user.sur_name+"</td><td>"+ user.first_name+"</td></tr>");
		 }
			}
		
	//reevidence-passport preview
		
		function show1_reevidence_passdetails_preview(data)
		{
			 for ( var i = 0, len = data.length; i < len; ++i) {
		         var user = data[i];
		         
		         
		         $('#results1_reevidence_preview').append("<tr><td>"+user.passport_num+"</td><td>"+user.country_name+"</td><td>"+ user.sur_name+"</td><td>"+ user.first_name+"</td></tr>");
		 }
			}
		
		
	 jQuery(document).ready(function($) {

	 
	 
	 $("#doc_refresh").click(function(event){
		// alert("Clicked");
		 event.preventDefault();
		 var appid = $(this).attr("data-id");
		 if(appid != ""){
			 $.ajax({
		            type: "POST",
		            url: " /visa/visa/getAllDocuments",
		            data: { appid:appid},
		            beforeSend: function(){
		            	
	                   },
		            success: function (data) {
					showajax(data);
					
	
				}
		})
			 
		 }
	 });
	 
	 
	 
	 
	 
	//Send Email code
	 $(".send_email").click(function(event){
		 event.preventDefault();
		// alert($(this).attr("data-id"));
		 var appid = $(this).attr("data-id");
		 var visa_number = $("#visa_number_id").val();
		 var issued_date = $("#date-visa-issued").val();
		 if(issued_date == "" || issued_date == undefined){
			 issued_date="";
		 }
		 
		 //var expiry_date = $("#visa-exp-date").val();
		 var expiry_date = $(".expiry_date_class").val();
		 if(expiry_date == "" || expiry_date == undefined){
			 expiry_date ="";
		 }

			$.ajax({
				type:"POST",
				url:"/visa/visa/sendvisaemail",
				data: { appid:appid,visa_number:visa_number,issued_date:issued_date,expiry_date:expiry_date},
				beforeSend: function() {
					swal({
						  title: "",
						  text: "Sending Email...",
						  showConfirmButton: false
						});
			    },
				
				success: function(data)
				{
					if(data == "no"){
						swal("Email", "No Email Found","error");
					}else{
						
						swal("Email", "Sent Successfully", "success");
					}
					
				}
			    
			})
		 
	 });
	 
	 
	//Send Email code
	 $(".renewal_send_email").click(function(event){
		 event.preventDefault();
		// alert($(this).attr("data-id"));
		// alert("clicked");
		 //alert("clicked");
		 var appid = $(this).attr("data-id");
		 var issued_date=$("#date-visa-issued").val();
		 if(issued_date == "" || issued_date == undefined){
			 issued_date ="";
		 }
		 
		 //alert("issue date in renewaal"+issued_date);
			$.ajax({
				type:"POST",
				url:"/visa/visa/renewal/sendvisaemail",
				data: { renewalid:appid,issued_date:issued_date},
				beforeSend: function() {
					swal({
						  title: "",
						  text: "Sending Email...",
						  showConfirmButton: false
						});
			    },
				
				success: function(data)
				{
					
					if(data == "no"){
						swal("Email", "No Email Found","error");
					}else{
						
						swal("Email", "Sent Successfully", "success");
					}
					
				}
			})
		 
	 });
	
	

/***************************DIALOG BOX********************************/	 
	 
	 $(document).on("click", '.dialog_delete', function(){
	 //alert("click");
	 var id = $(this).attr('id');
		//alert("id"+id);

	 JSalert();
	 function JSalert(){
		
		 swal({
			  title: "Are you sure?",
			 /* text: "You will not be able to recover this file!",*/
			  type: "warning",
			  showCancelButton: true,
			  confirmButtonColor: "#DD6B55",
			  confirmButtonText: "Yes, delete it!",
			  cancelButtonText: "No, cancel!",
			  closeOnConfirm: false,
			  closeOnCancel: false
			},
			function(isConfirm){
			  if (isConfirm) {
				 // var id = $(this).attr('id');
					
					$.ajax({
						type:"POST",
						url:"/visa/visa/checkavailability/delete",
						data: { doc_id: id },
						success: function(data)
						{
							console.log("delete data"+data);
							if(data)
							{
								 $('#hide_'+id).hide();
								//show(data);
							}
							
					
					
						}
				
					})
				  
			    swal("Deleted!", "Your file has been deleted.", "success");
			  } else {
				    swal("Cancelled", "Your file is safe :)", "error");
			  }
			});
		}
	})
	
	
	$(document).on("click", '.doc_delete', function(){
		//alert("Confirm Delete");
		
		var checkstr =  confirm('Are you sure you want to delete this?');
		if(checkstr==true){
		
		var id = $(this).attr('id');
		//alert(id);
		$.ajax({
			type:"POST",
			url:"/visa/visa/checkavailability/delete",
			data: { doc_id: id },
			success: function(data)
			{
				console.log("delete data"+data);
				if(data)
				{
					 $('#hide_'+id).hide();
					//show(data);
				}
				
		
		
			}
	
		})
		
	}
		
	})
	
	/*******************Renewal doument deletion***********************/
	 $(document).on("click", '.dialog_delete_renewal', function(){
	 //alert("click");
	 var id = $(this).attr('id');
		//alert("id"+id);

	 JSalert();
	 function JSalert(){
		
		 swal({
			  title: "Are you sure?",
			 /* text: "You will not be able to recover this file!",*/
			  type: "warning",
			  showCancelButton: true,
			  confirmButtonColor: "#DD6B55",
			  confirmButtonText: "Yes, delete it!",
			  cancelButtonText: "No, cancel!",
			  closeOnConfirm: false,
			  closeOnCancel: false
			},
			function(isConfirm){
			  if (isConfirm) {
				 // var id = $(this).attr('id');
					
					$.ajax({
						type:"POST",
						url:"/visa/renewal/checkavailability/delete",
						data: { doc_id: id },
						success: function(data)
						{
							console.log("delete data"+data);
							if(data)
							{
								 $('#hide_'+id).hide();
								//show(data);
								// location.reload();
							}
							
					
					
						}
				
					})
				  
			    swal("Deleted!", "Your file has been deleted.", "success");
			  } else {
				    swal("Cancelled", "Your file is safe :)", "error");
			  }
			});
		}
	})
	
	
/***************************Upload receipt delete**********************************/	
	 
	 $(document).on("click", '.dialog_delete_issuance', function(e){
		 //e.preventDefault();
	 //alert("click isuance");
	 var id = $(this).attr('id');
		//alert("id"+id);

	 JSalert_issuance();
	 function JSalert_issuance(){
		
		 swal({
			  title: "Are you sure?",
			 /* text: "You will not be able to recover this file!",*/
			  type: "warning",
			  showCancelButton: true,
			  confirmButtonColor: "#DD6B55",
			  confirmButtonText: "Yes, delete it!",
			  cancelButtonText: "No, cancel!",
			  closeOnConfirm: false,
			  closeOnCancel: false
			},
			function(isConfirm){
				//alert("in function");
			  if (isConfirm) {
				 // var id = $(this).attr('id');
					//alert("in issuance");
					$.ajax({
						type:"POST",
						url:"/visa/visa/checkavailability/delete_receipt",
						data: { doc_id: id },
						success: function(data)
						{
							console.log("delete data"+data);
							if(data == true)
							{
								//alert("inside sucess");
								// $('#hide_'+id).hide();
							//	 del_recipt();
								 location.reload();
								//show(data);
							}
												
					
						}
				
					})
					
				  
			    swal("Deleted!", "Your file has been deleted.", "success");
			  } else {
				    swal("Cancelled", "Your file is safe :)", "error");
			  }
			});
		}
	})
	
	function del_recipt(){
		// alert("inside del receipt");
		 $('.receipt').val("");
	 }
	
	
	 
/***************************Renewal- Upload receipt delete**********************************/	
	 
	 
	 
	 
	 
	 $(document).on("click", '.dialog_delete_receipt', function(){
	 //alert("click");
	 var id = $(this).attr('id');
		//alert("id"+id);

	 JSalert();
	 function JSalert(){
		
		 swal({
			  title: "Are you sure?",
			 /* text: "You will not be able to recover this file!",*/
			  type: "warning",
			  showCancelButton: true,
			  confirmButtonColor: "#DD6B55",
			  confirmButtonText: "Yes, delete it!",
			  cancelButtonText: "No, cancel!",
			  closeOnConfirm: false,
			  closeOnCancel: false
			},
			function(isConfirm){
			  if (isConfirm) {
				
					$.ajax({
						type:"POST",
						url:"/visa/renewal/checkavailability/delete_receiptr",
						data: { doc_id: id },
						success: function(data)
						{
							console.log("delete data"+data);
							if(data == true)
							{
							 location.reload();
							}
												
					
						}
				
					})
					
				  
			    swal("Deleted!", "Your file has been deleted.", "success");
			  } else {
				    swal("Cancelled", "Your file is safe :)", "error");
			  }
			});
		}
	})
	
	 
	
/************************Receipt delete in reevidence**************************************/	
	
	 $(document).on("click", '.dialog_delete_issuance_reevidence', function(e){
		 //e.preventDefault();
	 //alert("click isuance");
	 var id = $(this).attr('id');
		//alert("id"+id);

	 JSalert_issuance();
	 function JSalert_issuance(){
		
		 swal({
			  title: "Are you sure?",
			 /* text: "You will not be able to recover this file!",*/
			  type: "warning",
			  showCancelButton: true,
			  confirmButtonColor: "#DD6B55",
			  confirmButtonText: "Yes, delete it!",
			  cancelButtonText: "No, cancel!",
			  closeOnConfirm: false,
			  closeOnCancel: false
			},
			function(isConfirm){
				//alert("in function");
			  if (isConfirm) {
				 // var id = $(this).attr('id');
					//alert("in issuance");
					$.ajax({
						type:"POST",
						url:"/visa/reevidence/checkavailability/delete_receipt",
						data: { doc_id: id },
						success: function(data)
						{
							console.log("delete data"+data);
							if(data == true)
							{
								//alert("inside sucess");
								// $('#hide_'+id).hide();
							//	 del_recipt();
								 location.reload();
								//show(data);
							}
												
					
						}
				
					})
					
				  
			    swal("Deleted!", "Your file has been deleted.", "success");
			  } else {
				    swal("Cancelled", "Your file is safe :)", "error");
			  }
			});
		}
	})
	
	function del_recipt(){
		// alert("inside del receipt");
		 $('.receipt').val("");
	 }
	
	
	
/*************************************************Receipt delete in Reevidence*************/	
	
	/* if (window.history && window.history.pushState) {

		    window.history.pushState('forward', null, './#forward');

		    $(window).on('popstate', function() {
		      alert('Back button was pressed.');
		    });
	 }


	 
	 if (('localStorage' in window) && window['localStorage'] !== null) {
		 alert("local");
		 console.log(localStorage.getItem('doc_append'));
		    if ('doc_append' in localStorage && window.location.hash) {
		        $("#doc_append").html(localStorage.getItem('doc_append'));
		    }
		}
	 
	 */
	 
	 
	 
	//Validation-application form	
	 
	    function ValidateEmail(mail)   {
	    //var x = document.forms["myForm"]["email"].value;
	    var atpos = mail.indexOf("@");
	    var dotpos = mail.lastIndexOf(".");
	    if (atpos<1 || dotpos<atpos+2 || dotpos+2>=mail.length) {
	        //alert("Not a valid e-mail address");
	        return false;
	    }else{
	    	return true;
	    }
	    }  
	
	 //months between dates
	
		
		function dateDiff(pass_issue, pass_expiry) {
			//alert("inside checking");
			if(pass_expiry && pass_issue){
				  var months;
				    months = (pass_expiry.getFullYear() - pass_issue.getFullYear()) * 12;
				    months -= pass_issue.getMonth() + 1;
				    months += pass_expiry.getMonth();
				    return months <= 0 ? 0 : months;
			}
		  
		}
		
/**** VISA APPLICATION FORM VALIDATION****/		
$("#pre_submit").click(function(e){
	//pass_issued_date
	
	
	var pass_issueddate=$("#pass_issue_f").val();
	if(pass_issueddate ==''){
		e.preventDefault();
		$("#pass_issue_error").show();
	}else{
		$("#pass_issue_error").hide();
	}
	//pass_expiry_date
	var pass_expirydate=$("#pass_expiry_f").val();
	if(pass_expirydate ==''){
		e.preventDefault();
		$("#pass_expiry_error").show();
	}else{
		$("#pass_expiry_error").hide();
	}
	var today=new Date();
	var date = moment(new Date(today)).format('DD-MMM-YYYY');
	if(pass_issueddate !='' && pass_expirydate !=''){
		var date2 = moment(new Date(pass_issueddate)).format('DD-MMM-YYYY');
		var date1 = moment(new Date(pass_expirydate)).format('DD-MMM-YYYY');
		
		/*var diff = dateDiff($('#pass_issue').datepicker("getDate"), 
                $('#pass_expiry').datepicker("getDate"));
		var mon=Math.abs(diff);
		if(date1 < date ){
			 	swal("Passport Expires!")	 
		 }
		 if(mon<6){
			 
			  var diff=mon+1;
			 //	swal("Passport Validity Less Than 6 Months")
				 swal({
			  title: "Passport Validity Less Than 6 Months" +
			  		"\n "+ 
			  		"Expire Within "+diff+" Months",
			  type: "info",
			  showCancelButton: true,
			  confirmButtonColor: "#DD6B55",
			  confirmButtonText: "Ok",
			  cancelButtonText: "Cancel",
			  closeOnConfirm: false,
			  closeOnCancel: false
			},
		 
			function(isConfirm){
			  if (isConfirm) {
				  e.preventDefault();
				  swal.close();
			  } 
			  else {
				  swal.close();
				   window.location.href="/visa/visa/applynew";
			  }
			});
		 }*/
		 
		
		//if(pass_issueddate == pass_expirydate || date1 < date2 || pass_expirydate == date){
		if(pass_issueddate == pass_expirydate ||new Date(date1).getTime()< new Date(date2).getTime() || pass_expirydate == date){	
		e.preventDefault();
			$("#pass_expiry_invalid_error").show();
		}else{
			$("#pass_expiry_invalid_error").hide();
		 }

	}
	
	
	
	var req_date=$("#quantity11").val();
	if(req_date == ''){
		e.preventDefault();
		$("#req_date_error").show();
	}else{
		$("#req_date_error").hide();
	}
	
	var passno=$("#passportno").val();
	if(passno == ''){
		e.preventDefault();
		$("#pass_error").show();
	}else{
		$("#pass_error").hide();
	}
	
	var dateof=$("#dob").val();
    if(dateof == ''){
        e.preventDefault();
        $("#dob_error").show();
    }else{
        $("#dob_error").hide();
    }

	
	var surname=$("#sname").val();
	if(surname == ''){
		e.preventDefault();
		$("#sname_error").show();
	}else{
		$("#sname_error").hide();
	}
	
	var firstname=$("#fname").val();
		if(firstname == ''){
			e.preventDefault();
			$("#fname_error").show();
		}else{
			$("#fname_error").hide();
		}
		
	/*var address=$("#addr").val();
	if(address == ''){
		e.preventDefault();
		$("#addr_error").show();
	}else{
		$("#addr_error").hide();
	}*/
	
	var email=$("#emailid").val();
	if(!ValidateEmail(email)){
		e.preventDefault();
		$("#email_error").show();
	}else{
		$("#email_error").hide();
	}
		 		
		 		
		 		/*if(email == '')
				 {
		 			alert("Executed empty");
					// e.preventDefault();
					 $("#email_error").show();
				 }*/
		 		//alert(ValidateEmail(email));
		 		/*var emailRegex = new RegExp(/^([\w\.\-]+)@([\w\-]+)((\.(\w){2,3})+)$/i);
		 		 var valid = emailRegex.test(email);
		 		  if (!ValidateEmail(email)) {
		 			 alert("Executed error");
		 			 e.preventDefault();
		 			 $("#email_exp_error").show();
		 		    //return false;
		 		  }
		 	*/
		 		
		 		var gender=$("#gendr").val();
		 		if(gender == "no")
				 {
					 e.preventDefault();
					 $("#gender_error").show();
				 }else{
					 $("#gender_error").hide();
				 }
		 		var nation=$("#nationality").val();
		 		var natin_code=$("#nationality_code").val();
		 		if(nation == '' || natin_code == '')
				 {
					 e.preventDefault();
					 $("#nation_error").show();
				 }else{
					 $("#nation_error").hide();
				 }
		 		
		 		var visa_type=$("#visa-type").val();
		 		if(visa_type == "no")
				 {
					 e.preventDefault();
					 $("#visa_type_error").show();
				 }else{
					 $("#visa_type_error").hide();
				 }
		 		var category=$("#categry").val();
		 		//alert("cateory"+category);
		 		if(category == 0)
				 {
					 e.preventDefault();
					 $("#category_error").show();
				 }else{
					 $("#category_error").hide();
				 }
		 		
		 		var classi=$("#classification").val();
		 		if(classi == "no")
		 			{
		 			e.preventDefault();
					 $("#classi_error").show();
				 }else{
					 $("#classi_error").hide();
		 			}
		 		
		 		
		 		var duration=$("#duratn1").val();
		 		if(duration == 9)
				 {
					 e.preventDefault();
					 $("#duration_error").show();
				 }else{
					 $("#duration_error").hide();
				 }
		 		
		 		if(duration == 0)
		 			{
		 				 var month=$("#mon").val();
		 				if(month == '')
		 					{
		 					e.preventDefault();
			 				$("#month_error").show();
		 					}else{
		 						$("#month_error").hide();
		 					}
		 				
		 				var year=$("#dur_type").val();
		 				if(year == 9)
		 					{
		 					e.preventDefault();
			 				$("#year_error").show();
		 					}else{
		 						$("#year_error").hide();
		 					}
		 				
		 			}
		 		
		 		var sponsr=$("#client-sponsr").val();
		 		//alert(sponsr);
		 		if(sponsr == "Other"){
		 			
		 			var sponsr_othr=$("#sponsor_other").val();
		 			//alert("ddd"+sponsr_othr);
		 			if(sponsr_othr == '')
		 				{
		 				//alert("ddd"+sponsr_othr);
		 				e.preventDefault();
		 				$("#sothr_error").show();
		 				}
		 			else
		 				{
		 				$("#sothr_error").hide();
		 				}
		 		}
		 		var category=$("#categry").val();
		 		//alert(category);
		 		if(category == 0 || category == "no")
				 {
					 e.preventDefault();
					 $("#category_error").show();
				 }else{
					 $("#category_error").hide();
				 }
		 		
		 		var classi=$("#classification").val();
		 		if(classi == "no")
		 			{
		 			e.preventDefault();
					 $("#classi_error").show();
				 }else{
					 $("#classi_error").hide();
		 			}
		 		var issue=$("#dir_issue").val();
		 		console.log("issued date in direct:"+issue);
				if(issue == ''){
					e.preventDefault();
					$("#issue_error").show();
				}else{
					$("#issue_error").hide();
				}
				var exp=$("#dir_expiry").val();
		 		console.log("issued date in direct:"+exp);
				if(issue == ''){
					e.preventDefault();
					$("#exp_error").show();
				}else{
					$("#exp_error").hide();
				}
				
				var arri=$("#quantity2").val();
				//alert("arrival:"+arri);
				var expi=$("#quantity3").val();
				//alert("expiry:"+expi);
				if(arri !="" && expi == "")
					{
					e.preventDefault();
					$("#arri_error").show();
					}
				else
					{
					$("#arri_error").hide();
					}
		 
			 })
			 
			 
	/*****Direct visa entry******/
			 $("#pre_submit1").click(function(e){
				 
					var pass_issueddate=$("#pass_issue").val();
					//alert("pass issue"+pass_issueddate);
					if(pass_issueddate ==''){
						e.preventDefault();
						$("#pass_issue_error").show();
					}else{
						$("#pass_issue_error").hide();
					}
					//pass_expiry_date
					var pass_expirydate=$("#pass_expiry").val();
					//alert("pass expiry"+pass_expirydate);
					if(pass_expirydate ==''){
						e.preventDefault();
						$("#pass_expiry_error").show();
					}else{
						$("#pass_expiry_error").hide();
					}
					var today=new Date();
					var date = moment(new Date(today)).format('DD-MMM-YYYY');
					//alert(today);
					//alert(date);
					if(pass_issueddate !='' && pass_expirydate !=''){
						//alert("inside not null");
						//var idate=Date.parse(pass_issueddate);
						//var edate=Date.parse(pass_expirydate);
						
						var date2 = moment(new Date(pass_issueddate)).format('DD-MMM-YYYY');
						var date1 = moment(new Date(pass_expirydate)).format('DD-MMM-YYYY');
/*						if(pass_issueddate == pass_expirydate || date1 < date2 || pass_expirydate == date){
*/					if(pass_issueddate == pass_expirydate ||new Date(date1).getTime()< new Date(date2).getTime() || pass_expirydate == date){	
						e.preventDefault();
							//alert("hello");
							$("#pass_expiry_invalid_error").show();
						}else{
							$("#pass_expiry_invalid_error").hide();

						}
					}
				 
				 
				 
	var req_date=$("#quantity11").val();
	if(req_date == ''){
		e.preventDefault();
		$("#req_date_error").show();
	}else{
		$("#req_date_error").hide();
	}
	
	var passno=$("#passportno1").val();
	if(passno == ''){
		e.preventDefault();
		$("#pass_error").show();
	}else{
		$("#pass_error").hide();
	}
	var vno=$("#visa_number").val();
	if(vno == ''){
		e.preventDefault();
		$("#vno_error").show();
	}else{
		$("#vno_error").hide();
	}
	
	var dateof=$("#dob").val();
    if(dateof == ''){
        e.preventDefault();
        $("#dob_error").show();
    }else{
        $("#dob_error").hide();
    }

	
	var surname=$("#sname").val();
	if(surname == ''){
		e.preventDefault();
		$("#sname_error").show();
	}else{
		$("#sname_error").hide();
	}
	
	var firstname=$("#fname").val();
		if(firstname == ''){
			e.preventDefault();
			$("#fname_error").show();
		}else{
			$("#fname_error").hide();
		}
		
	/*var address=$("#addr").val();
	if(address == ''){
		e.preventDefault();
		$("#addr_error").show();
	}else{
		$("#addr_error").hide();
	}*/
	
	var email=$("#emailid").val();
	if(!ValidateEmail(email)){
		e.preventDefault();
		$("#email_error").show();
	}else{
		$("#email_error").hide();
	}
		 		
		 		
		 		/*if(email == '')
				 {
		 			alert("Executed empty");
					// e.preventDefault();
					 $("#email_error").show();
				 }*/
		 		//alert(ValidateEmail(email));
		 		/*var emailRegex = new RegExp(/^([\w\.\-]+)@([\w\-]+)((\.(\w){2,3})+)$/i);
		 		 var valid = emailRegex.test(email);
		 		  if (!ValidateEmail(email)) {
		 			 alert("Executed error");
		 			 e.preventDefault();
		 			 $("#email_exp_error").show();
		 		    //return false;
		 		  }
		 	*/
		 		
		 		var gender=$("#gendr").val();
		 		if(gender == "no")
				 {
					 e.preventDefault();
					 $("#gender_error").show();
				 }else{
					 $("#gender_error").hide();
				 }
		 		var nation=$("#nationality").val();
		 		var natin_code=$("#nationality_code").val();
		 		if(nation == '' || natin_code == '')
				 {
					 e.preventDefault();
					 $("#nation_error").show();
				 }else{
					 $("#nation_error").hide();
				 }
		 		
		 		
		 		
		 		
		 		var visa_type=$("#visa-type").val();
		 		if(visa_type == "no")
				 {
					 e.preventDefault();
					 $("#visa_type_error").show();
				 }else{
					 $("#visa_type_error").hide();
				 }
		 		
		 		var classification=$("#classification").val();
		 		//alert("classification"+classification);
		 		if(classification =="no")
				 {
					 e.preventDefault();
					 $("#visa_classi_error").show();
				 }else{
					 $("#visa_classi_error").hide();
				 }
		 		
		 		var category=$("#categry").val();
		 		if(category == 0)
				 {
					 e.preventDefault();
					 $("#category_error").show();
				 }else{
					 $("#category_error").hide();
				 }
		 		
		 	
		 		
		 		
		 		var duration=$("#duratn1").val();
		 		if(duration == 9)
				 {
					 e.preventDefault();
					 $("#duration_error").show();
				 }else{
					 $("#duration_error").hide();
				 }
		 		
		 		if(duration == 0)
		 			{
		 				 var month=$("#mon").val();
		 				if(month == '')
		 					{
		 					e.preventDefault();
			 				$("#month_error").show();
		 					}else{
		 						$("#month_error").hide();
		 					}
		 				
		 				var year=$("#dur_type").val();
		 				if(year == 9)
		 					{
		 					e.preventDefault();
			 				$("#year_error").show();
		 					}else{
		 						$("#year_error").hide();
		 					}
		 				
		 			}
		 		
		 		var sponsr=$("#client-sponsr").val();
		 		//alert(sponsr);
		 		if(sponsr == "Other"){
		 			
		 			var sponsr_othr=$("#sponsor_other").val();
		 			//alert("ddd"+sponsr_othr);
		 			if(sponsr_othr == '')
		 				{
		 				//alert("ddd"+sponsr_othr);
		 				e.preventDefault();
		 				$("#sothr_error").show();
		 				}
		 			else
		 				{
		 				$("#sothr_error").hide();
		 				}
		 		}
		 		
		 		
		 		var issue=$("#dir_issue").val();
		 		console.log("issued date in direct:"+issue);
				if(issue == ''){
					e.preventDefault();
					$("#issue_error").show();
				}else{
					$("#issue_error").hide();
				}
				
				var exp=$("#dir_expiry").val();
				//alert(exp);
		 		console.log("issued date in direct:"+exp);
				if(exp == ''){
					e.preventDefault();
					$("#exp_error").show();
				}else{
					$("#exp_error").hide();
				}
				
				 if(issue != '' && exp != ''  ){
						bigger = compareDates(issue,exp);
						if(bigger)
							{
							e.preventDefault();
							$("#exp_iss_error").show();
							}
							else
							{
							$("#exp_iss_error").hide();
							}
					}else{
						$("#exp_iss_error").hide();
					}
		 
			 })
	 // to compare issued and expiry date
			  function compareDates(issue,exp) {
				var d1 = Date.parse(issue.replace(/-/g," ")),
				d2 = Date.parse(exp.replace(/-/g," "));
				if(d2<d1 || d2 == d1)
				{
					return true;
				}	
				else
					{
					return false;
					}
				
			}
	 
 //Renewal validation
			 
 $("#pre_renewal").click(function(e){
	 
	 var birthdate=$("#dob").val();

     if(birthdate == '')
         {
    	 e.preventDefault();
         $("#dob_error").show();
         }
     else{
         $("#dob_error").hide();
     }

     var email=$("#emailid").val();

     if(email == '')
         {
    	 e.preventDefault();
         $("#email_error").show();
         }
     else{
         $("#email_error").hide();
     }

	 
	var renew_date=$("#renewal_req_date").val();
	 if(renew_date == ''){
		 e.preventDefault();
		$("#request_error").show();
	 	}
	 else{
			$("#request_error").hide();
		}
		
	 var duration=$("#duratn1").val();
	 if(duration == 9){
		 e.preventDefault();
		 $("#duration_error").show();
		 }else{
			 $("#duration_error").hide();
		 }
	 		
	 	if(duration == 0){
	 		 var month=$("#mon").val();
	 		if(month == ''){
	 			e.preventDefault();
		 		$("#month_error").show();
	 			}else{
	 				$("#month_error").hide();
	 			}
	 				
	 			var year=$("#dur_type").val();
	 			if(year == 9){
	 				e.preventDefault();
		 			$("#year_error").show();
	 				}else{
	 					$("#year_error").hide();
	 				}
	 				
	 			}
	 var classi=$("#classification").val();
	 //alert("classi:"+classi);
	 if(classi == "no" || classi == "")
		 {
		 e.preventDefault();
			$("#classi_error").show();
			}else{
				$("#classi_error").hide();
			}
	 var catgry=$("#categry").val();
	 //alert("catgry:"+catgry);
	 if(catgry == 'no')
		 {
		 e.preventDefault();
			$("#category_error").show();
			}else{
				$("#category_error").hide();
			}
	 })
	 
	 
	 //Re-evidencing validation
			 
 $("#pre_reevidence").click(function(e){
	 
	// alert("clicked");
	 
		//pass_issued_date
		
		var pass_issueddate=$("#pass_issue").val();
		//alert("pass issue"+pass_issueddate);
		if(pass_issueddate ==''){
			e.preventDefault();
			$("#pass_issue_error").show();
		}else{
			$("#pass_issue_error").hide();
		}
		//pass_expiry_date
		var pass_expirydate=$("#pass_expiry").val();
		//alert("pass expiry"+pass_expirydate);
		if(pass_expirydate ==''){
			e.preventDefault();
			$("#pass_expiry_error").show();
		}else{
			$("#pass_expiry_error").hide();
		}
		var today=new Date();
		var date = moment(new Date(today)).format('DD-MMM-YYYY');
		var date2 = moment(new Date(pass_issueddate)).format('DD-MMM-YYYY');
		var date1 = moment(new Date(pass_expirydate)).format('DD-MMM-YYYY');
		
		if(pass_issueddate !='' && pass_expirydate !=''){
			//alert("inside not null");

			if(pass_issueddate == pass_expirydate ||new Date(date1).getTime()< new Date(date2).getTime() || pass_expirydate == date){	

			//if(pass_issueddate == pass_expirydate || date1 < date2 || pass_expirydate == date){
				e.preventDefault();
				$("#pass_expiry_invalid_error").show();
			}else{
				$("#pass_expiry_invalid_error").hide();

			}
		}
	 
	 
	 var emailid=$("#emailid").val();
	 if(emailid == ''){
		 e.preventDefault();
		 $("#email_error").show();
	 }
	 else{
		 $("#email_error").hide();
	 }
	 
	var re_date=$("#quanti").val();
	 if(re_date == ''){
			e.preventDefault();

		$("#request_error").show();
	 	}
	 else{
			$("#request_error").hide();
		}
	 var newpass=$("#newpassportno").val();
	 if(newpass == ''){
			e.preventDefault();

		$("#pass_error").show();
	 	}
	 else{
			$("#pass_error").hide();
		}
	 
	 var email=$("#emailid").val();
	 if(!ValidateEmail(email)){
		 e.preventDefault();
	 $("#email_error").show();
	 }
	 else{
		 $("#email_error").hide();
		 }
	 
	 
	 var dob=$("#dob").val();
		if(dob == ''){
			e.preventDefault();
			$("#dob_error").show();
		}else{
			$("#dob_error").hide();
		}
	 var surname=$("#rsname").val();
		if(surname == ''){
			e.preventDefault();
			$("#sname_error").show();
		}else{
			$("#sname_error").hide();
		}
		
		var firstname=$("#rfname").val();
			if(firstname == ''){
				e.preventDefault();
				$("#fname_error").show();
			}else{
				$("#fname_error").hide();
			}
			
		/*var address=$("#raddr").val();
		if(address == ''){
			e.preventDefault();
			$("#addr_error").show();
		}else{
			$("#addr_error").hide();
		}*/
	 
		
		
		/*var gender=$("#rgendr").val();
 		if(gender == "no")
		 {
			 e.preventDefault();
			 $("#gender_error").show();
		 }else{
			 $("#gender_error").hide();
		 }*/
 		var nation=$("#nationality").val();
 		if(nation == '')
		 {
			 e.preventDefault();
			 $("#nation_error").show();
		 }else{
			 $("#nation_error").hide();
		 }
	 var address=$("#raddr").val();
	 
	$("#newaddr").val(address);
		
	 })
//Cancel validation
	 
	 $("#pre_cancel").click(function(e){
	var re_date=$("#can_date").val();
	 if(re_date == ''){
			e.preventDefault();
		$("#cancel_error").show();
	 	}
	 else{
			$("#cancel_error").hide();
		}
	 var re_date=$("#can_reason").val();
	 if(re_date == ''){
			e.preventDefault();
		$("#reason_error").show();
	 	}
	 else{
			$("#reason_error").hide();
		}
	 var status=$("#director_approval").val();
		if( status == 1)
			{
				var aboutme = $("#resn").val();
				if (aboutme == "") 
				{
					var reson="Reason cannot be empty"
						$("#err").empty().append(reson);
					return false;
				}
			}
	 })
	 
	 $("#director_approval").change(function(){
			$("#err").empty();
		})
	 
	 
	//direct visa entry validation
	 
/*	  $("#direct").click(function(e){
	 
	// alert("clicked");
		  var req_date=$("#quantity11").val();
			if(req_date == ''){
				e.preventDefault();
				$("#req_date_error").show();
			}else{
				$("#req_date_error").hide();
			}
			
			var passno=$("#passportno").val();
			if(passno == ''){
				e.preventDefault();
				$("#pass_error").show();
			}else{
				$("#pass_error").hide();
			}
			
			var surname=$("#sname").val();
			if(surname == ''){
				e.preventDefault();
				$("#sname_error").show();
			}else{
				$("#sname_error").hide();
			}
			
			var firstname=$("#fname").val();
				if(firstname == ''){
					e.preventDefault();
					$("#fname_error").show();
				}else{
					$("#fname_error").hide();
				}
				
			var address=$("#addr").val();
			if(address == ''){
				e.preventDefault();
				$("#addr_error").show();
			}else{
				$("#addr_error").hide();
			}
			
			var email=$("#emailid").val();
			if(!ValidateEmail(email)){
				e.preventDefault();
				$("#email_error").show();
			}else{
				$("#email_error").hide();
			}
				 		
				 		
				 		if(email == '')
						 {
				 			alert("Executed empty");
							// e.preventDefault();
							 $("#email_error").show();
						 }
				 		//alert(ValidateEmail(email));
				 		var emailRegex = new RegExp(/^([\w\.\-]+)@([\w\-]+)((\.(\w){2,3})+)$/i);
				 		 var valid = emailRegex.test(email);
				 		  if (!ValidateEmail(email)) {
				 			 alert("Executed error");
				 			 e.preventDefault();
				 			 $("#email_exp_error").show();
				 		    //return false;
				 		  }
				 	
				 		
				 		var gender=$("#gendr").val();
				 		if(gender == "no")
						 {
							 e.preventDefault();
							 $("#gender_error").show();
						 }else{
							 $("#gender_error").hide();
						 }
				 		var nation=$("#nationality").val();
				 		if(nation == '')
						 {
							 e.preventDefault();
							 $("#nation_error").show();
						 }else{
							 $("#nation_error").hide();
						 }
				 		
				 		var visa_type=$("#visa-type").val();
				 		if(visa_type == "no")
						 {
							 e.preventDefault();
							 $("#visa_type_error").show();
						 }else{
							 $("#visa_type_error").hide();
						 }
				 		var category=$("#categry").val();
				 		if(category == 0)
						 {
							 e.preventDefault();
							 $("#category_error").show();
						 }else{
							 $("#category_error").hide();
						 }
				 		
					 })
	 
	 */
	 
	 var spo="hello";
//	 alert("spo----"+spo);
	 $.ajax({
		  type: "post",
		  url: "/visa/admin/getSponsors",
		  cache: false,
		  cache: false, 
		  data:{"visa_type":spo},
		  success: function(response){
			  console.log("urekaa"+response);
			  $.each(response, function(index, key) {
				 
				  $("#client-sponsr").append("<option value='"+ key.sponsor_name +"' >"+ key.sponsor_name +"</option>");
				 console.log(key.sponsor_name );
			  })
			 
			  },
			  error: function(){      
			  // alert('Error while request..');
			  }
	})
	 
	/* var doc = new jsPDF();
var specialElementHandlers = {
    '#editor': function (element, renderer) {
        return true;
    }
};
*/
	
	 $("#print_pdf").click(function(event){
		 event.preventDefault();
			 var contents = $(".visa_letter_append").html();
			 console.log(contents);
		        var frame1 = $('<iframe />');
		        frame1[0].name = "frame1";
		        frame1.css({ "position": "absolute", "top": "-1000000px" });
		        $("body").append(frame1);
		        var frameDoc = frame1[0].contentWindow ? frame1[0].contentWindow : frame1[0].contentDocument.document ? frame1[0].contentDocument.document : frame1[0].contentDocument;
		        frameDoc.document.open();
		        
		      //Create a new HTML document.
		        frameDoc.document.write('<html><head><title></title>');
		        frameDoc.document.write('<style> p {'		  
		        	    +'font-size: 1px !important;'
		        	    +'line-height:0.5;'
		        	    +'}'
		        	    +'table tr td {'		       
		        	    +'font-size:11px;'
		        	    +'}'
		        	 // for remove header and footer                        
                    +'@media print {'
                    +' @page { margin: 0; }'
                    +' body { margin: 1.6cm; }}'
		        	+'</style>');
		        frameDoc.document.write('</head><body>');
		        
		        //Append the external CSS file.
		        frameDoc.document.write('<link rel="stylesheet" type="text/css" href="/visa/resources/css/print.css">');
		        //Append the DIV contents.
		        frameDoc.document.write(contents);
		        frameDoc.document.write('</body></html>');
		        frameDoc.document.close();
		        setTimeout(function () {
		            window.frames["frame1"].focus();
		            window.frames["frame1"].print();
		            frame1.remove();
		        }, 500);
		        
		        //$(this).parents('form').submit()
		 });
	 
	 var type1="hello";
		 
	
/**** FLIGHT REPORT *****/	 
	 
	 $('.reportform').click(function(){
		 var id = $(this).attr('id');
		// alert(id);
		 
		 if(id=="i1")
			 {
			 //alert("incoming");
			  var type="hello";
		        
		       $.ajax({
					  type: "post",
					  url: "/visa/visa/getFlightListIncoming",
					  cache: false,
					  cache: false, 
					  data:{"visa_type":type},
					  success: function(response){
						  console.log("urekaa"+response);
						  //$("#flight_date").html("");
						  $('#flight_date').find('option').remove();
							 $("#flight_date").append("<option value='' >Select Flight Code</form:option> ");
						  $.each(response, function(index, key) {
							  $("#flight_date").append("<option value='"+ key.flight_no +"' >"+ key.flight_no +"</option>");
							 console.log(key.flight_no );
						  })
						  },
						  error: function(){      
						  // alert('Error while request..');
						  }
				})
			 }
		 
		 if(id=="i2")
		 {
		 //alert("outgoing");
		  var type="hello";
	        
	       $.ajax({
				  type: "post",
				  url: "/visa/visa/getFlightListOutgoing",
				  cache: false,
				  cache: false, 
				  data:{"visa_type":type},
				  success: function(response){
					  console.log("urekaa"+response);
					  //$("#flight_date").html("");
					  $('#flight_date').find('option').remove();
						 $("#flight_date").append("<option value='' >Select Flight Code</form:option> ");
					  $.each(response, function(index, key) {
						 
						  $("#flight_date").append("<option value='"+ key.flight_no +"' >"+ key.flight_no +"</option>");
						 console.log(key.flight_no );
					  })
					  },
					  error: function(){      
					  // alert('Error while request..');
					  }
			})
		 }
	 
		 if(id=="i3")
		 {
		 //alert("onhold");
		  var type="hello";
	        
	       $.ajax({
				  type: "post",
				  url: "/visa/visa/getFlightListAll",
				  cache: false,
				  cache: false, 
				  data:{"visa_type":type},
				  success: function(response){
					  console.log("urekaa"+response);
					  //$("#flight_date").html("");
					  $('#flight_date').find('option').remove();
						 $("#flight_date").append("<option value='' >Select Flight Code</form:option> ");
					  $.each(response, function(index, key) {
						  $("#flight_date").append("<option value='"+ key.flight_no +"' >"+ key.flight_no +"</option>");
						 console.log(key.flight_no );
					  })
					 
					  },
					  error: function(){      
					  // alert('Error while request..');
					  }
			})
		 }
	 

		 if(id=="i4")
		 {
		 //alert("rejected");
		  var type="hello";
	        
	       $.ajax({
				  type: "post",
				  url: "/visa/visa/getFlightListAll",
				  cache: false,
				  cache: false, 
				  data:{"visa_type":type},
				  success: function(response){
					  console.log("urekaa"+response);
					  //$("#flight_date").html("");
					  $('#flight_date').find('option').remove();
						 $("#flight_date").append("<option value='' >Select Flight Code</form:option> ");
					  $.each(response, function(index, key) {
						  $("#flight_date").append("<option value='"+ key.flight_no +"' >"+ key.flight_no +"</option>");
						 console.log(key.flight_no );
					  })
					  },
					  error: function(){      
					  // alert('Error while request..');
					  }
			})
		 }
	 })
	 $(".error_cus").hide();
	 
	 $( "#flight_name" ).change(function(){
		 var flight_num  = $("#flight_no").val();
		 var flight_name = $("#flight_name").val();
	 
	 if(flight_num!='' && flight_name!=''){
		// e.preventDefault();
		// alert("inside if");
		 
	$.ajax({
		type:"POST",
		url:"/visa/admin/CheckFlightExists",      
		data:{fname:flight_name,fnum:flight_num},
		success:function(data){
			//alert(data);
			console.log("RETURNED DATA IS"+data);
			if(data){
				 swal({
					  title: "Flight Number Already Exists!",
					  type: "info",
					  showCancelButton: false,
					  confirmButtonColor: "#DD6B55",
					  confirmButtonText: "Close",
					  cancelButtonText: "",
					  closeOnConfirm: false,
					  closeOnCancel: false
					},
					function(isConfirm){
					  if (isConfirm) {
						 // e.preventDefault();
						  window.location.href="/visa/admin/flights";
					  } 
					});

			}else{
		console.log("inside else flight");
			}
		}
	});
	 }
	 });
	 
	 $("#flight_submit").click(function(e){
		 console.log("Under Flight Submit")
		 
		 var flight_num  = $("#flight_no").val();
		 var flight_name = $("#flight_name").val();
		 var flight_type = $("#flight_type").val();
		 console.log(flight_num.length);
		 console.log(flight_name.length);
		 if(flight_num.length == ""){
			 e.preventDefault();
			 $("#flightnum_error").show();
		 }
		 if(flight_name.length == ""){
			 e.preventDefault();
			 $("#flightname_error").show();
		 }
		//alert("flight number:"+flight_num);
		//alert("flight_name:"+flight_name);
		 if(flight_type == "no"){
			 e.preventDefault();
			 $("#flighttype_error").show();
		 }
	 })
	 
	 
	 $(".checkout").click(function(e)
			 {
		 		var flight_num=$("#flight_no").val();
		 		if(flight_num == "no")
		 		{
		 			e.preventDefault();
		 			$("#flight_select_error").show();
		 		}
			 })
	 
	 $(".eligible").click(function(e)
			 {
		 		var flight_num=$("#flight_no").val();
		 		if(flight_num == "no")
		 		{
		 			e.preventDefault();
		 			$("#flight_select_error").show();
		 		}
			 })
	 
	 $('.onhold').click(function(e){
		 //e.preventDefault();
		 var flight_num=$("#flight_no").val();
	 		if(flight_num == "no")
	 		{
	 			e.preventDefault();
	 			$("#flight_select_error").show();
	 		}
		 var passport_num = $("#arrival_passportno").val();
		 if(passport_num == ""){
			 e.preventDefault();
			 $("#passport_num_error").show();
		 }
		 var nationality = $("#arrival_nationality").val();
		 if(nationality == ""){
			 e.preventDefault();
			 $("#country_code_error").show();
		 }
		 
		 var surname = $("#sname").val();
		 if(surname == ""){
			 e.preventDefault();
			 $("#surname_error").show();
		 }
		 
		 var fname = $("#fname").val();
		 if(surname == ""){
			 e.preventDefault();
			 $("#fname_error").show();
		 }
		 
		 
	 });
	 
	 
	 
	 
	 
	 
	 
	 
	 $('.rejected').click(function(e){
		 //e.preventDefault();
		 var flight_num=$("#flight_no").val();
	 		if(flight_num == "no")
	 		{
	 			e.preventDefault();
	 			$("#flight_select_error").show();
	 		}
		 
		 var passport_num = $("#arrival_passportno").val();
		 if(passport_num == ""){
			 e.preventDefault();
			 $("#passport_num_error").show();
		 }
		 var nationality = $("#arrival_nationality").val();
		 if(nationality == ""){
			 e.preventDefault();
			 $("#country_code_error").show();
		 }
		 
		 var surname = $("#sname").val();
		 if(surname == ""){
			 e.preventDefault();
			 $("#surname_error").show();
		 }
		 
		 var fname = $("#fname").val();
		 if(surname == ""){
			 e.preventDefault();
			 $("#fname_error").show();
		 }
		 
		 
	 });
	 
	 /*
	 $( "#bk_passport_num" ).autocomplete({
	      source: function( request, response ) {
	        $.ajax({
	        	type: "post",
	      		  url: "/visa/admin/passportnumber",
	      		  cache: false,    
	      		  data:'search_val=' + request.term,
	          success: function( data ) {
	        	  console.log("dataas"+data);
	        	  response( data );
	          }
	        });
	      },
	     
	    });*/
	 
	 /*$("#bk_passport_num").change(function(){
		 console.log("chnaged");
		 var value = $(this).val();
		 console.log(value);
	 });*/
	 
	/* $('#save').click(function(e){
		 //alert("clecked")
		 var passport_num = $("#bk_passport_num").val();
		 if(passport_num == ""){
			 e.preventDefault();
			 $("#passport_num_error").show();
		 }else{
			 
				var k;
				 $.ajax({
			        	type: "post",
			      		  url: "/visa/admin/checkblacklisteligible",
			      		  cache: false,   
			      		  async: false,
			      		  data:'search_val=' + passport_num,
			          success: function( data ) {
			        	  console.log("emty");
			        	  console.log("dataas"+data);
			        	   k = data;
			          }
			        });
				 
				 	if(k){
				 		$("#duplication_error").show();
				 		e.preventDefault();
				 	}
		 }
		 var name = $("#name").val();
		 if(name == ""){
			 e.preventDefault();
			 $("#name_error").show();
		 }
		 var dat = $("#quantity11").val();
		 if(dat == ""){
			 e.preventDefault();
			 $("#date_error").show();
		 }
		 //var reason = $("#blacklisted_date").val();
		 var reason = $("#remarks").val();
		 if(reason == ""){
			 e.preventDefault();
			 $("#reason_error").show();
		 }
	
	 })*/
	 
	 
	 $("#onarrival_submit").click(function(e){
	var visatype=$("#visa-type").val();
	if(visatype == "no"){
		e.preventDefault();
		$("#on_type_error").show();
	}else{
		$("#on_type_error").hide();
	}
	var category=$("#categry").val();
	console.log("category value in on arrival:"+category);
	if(category == "no" || category == null){
		e.preventDefault();
		$("#on_categry_error").show();
	}else{
		$("#on_categry_error").hide();
	}
	var issued_date=$("#quantity2").val();
	if(issued_date == ''){
		e.preventDefault();
		$("#issued_date_error").show();
	}else{
		$("#issued_date_error").hide();
	}
	
	 var duration=$("#duratn1").val();
	 if(duration == 9){
		 e.preventDefault();
		 $("#duration_error").show();
		 }else{
			 $("#duration_error").hide();
		 }
	 		
	 	if(duration == 0){
	 		 var month=$("#mon").val();
	 		if(month == ''){
	 			e.preventDefault();
		 		$("#month_error").show();
	 			}else{
	 				$("#month_error").hide();
	 			}
	 				
	 			var year=$("#dur_type").val();
	 			if(year == 9){
	 				e.preventDefault();
		 			$("#year_error").show();
	 				}else{
	 					$("#year_error").hide();
	 				}
	 				
	 			}
	 	
	 	var classification = $("#classification").val();
	 	if(classification == 'no'){
	 		e.preventDefault();
	 		$("#classification_error").show();
	 	}else{
	 		$("#classification_error").hide();
	 	}
	
 })
/****************************************************************************************/
	 
 
 /******************************On hold validation*********************************/
 
 $('#up_hold').click(function(e){
	 var reason=$("#ban_reason").val();
	// alert(reason);
	 if(reason == "")
		 {
		// alert("inside if");
		 e.preventDefault();
		 $('#reason_error').show();
		 }
	 else
		 {
		 $('#reason_error').hide();
		 }
 })
 
	 /********************* Visa type validation *************************/
	 $('#save_type').click(function(e){
		 var type = $("#visa_type").val();
		 if(type == ""){e.preventDefault();
		 $("#type_error").show();
		 }
		 var cat = $("#category").val();
		 if(cat == "no")
		 {
			 e.preventDefault();
			 $("#cat_error").show();
			 }
		 /*var visafee = $("#fees").val();
		 if(visafee == 0.00)
		 {
			 e.preventDefault();
			 $("#visa_error").show();
			 }
		 var proc = $("#processing_fees").val();
	 if(proc == 0.00)
	 {
		 e.preventDefault();
		 $("#proc_error").show();
	 }*/
	 })
	 
	 
	  $('#add_con').click(function(e){
		 var type = $("#country_name").val();
		 if(type == "")
		 {
			 e.preventDefault();
		 $("#name_error").show();
		 }
		 var cat = $("#country_code").val();
		 if(cat == "")
		 {
			 e.preventDefault();
			 $("#code_error").show();
			 }
		 
	 
	 })
	 
	 
	 
	 $('.summernote').summernote({
		  height: 300,                 // set editor height
		  minHeight: null,             // set minimum height of editor
		  maxHeight: null,             // set maximum height of editor
		  focus: true                  // set focus to editable area after initializing summernote
		});
		  
	 $(".templates_first_div").show();
	 $('.accordion_templates').click( function(){
		   var target = $(this).attr('data-rel');
		   //alert(target);
		   $("#"+target).show().fadeIn('slow').siblings("div").hide().fadeOut('slow');
		});
	 

		  $(".templ_save").hide();
		  
		  
		  var templates = ["visa_letter", "invoice_template"];
		  
		  templates.forEach(function(entry) {
		      console.log(entry);
		      $.ajax({
				  type: "post",
				  url: "/visa/admin/template/getTemplate",
				  cache: false,
				  async: false,  
				  data:{"template_name":entry},
				  success: function(response){
					  console.log("Response is working");
					  $('#'+entry+' .summernote').summernote('code', response.template);
					  },
					  error: function(){      
					 //  alert('Error while request on BlackListed');
					  }
			})
		  });
		  
		  var formats = ["visa_number_format", "invoice_number_format"];
		  formats.forEach(function(entry) {
		      console.log(entry);
		      $.ajax({
				  type: "post",
				  url: "/visa/admin/template/getTemplate",
				  cache: false,
				  async: false,  
				  data:{"template_name":entry},
				  success: function(response){
					  console.log("Response is working");
					  $('#'+entry+' .formats').val(response.template);
					  },
					  error: function(){      
					 //  alert('Error while request on BlackListed');
					  }
			})
		  });
		  
		  
		  $(".format_note_submit").click(function(e){
			 // alert("save");
			  e.preventDefault();
			  var template_name = $(this).attr('id');
			  var markupStr = $('#'+template_name+' .formats').val();
			  $.ajax({
				  type: "post",
				  url: "/visa/admin/template/saveorupdate",
				  cache: false,
				  async: false,  
				  data:{"template_name":template_name,"template":markupStr},
				  success: function(response){
					  console.log("Response is working");
					  $('#'+template_name+' .templ_save').show().delay(5000).fadeOut();
					 
					  },
					  error: function(){      
					 //  alert('Error while request on BlackListed');
					  }
			})
		  });
		  
		  
				  
		  
		  
		  
		  $(".summer_note_submit").click(function(e){
			//  alert("called");
			  e.preventDefault();
			  var template_name = $(this).attr('id');
			  var markupStr = $('#'+template_name+' .summernote').summernote('code');
//			  alert(markupStr);
			  console.log(markupStr);
			  
			  $.ajax({
				  type: "post",
				  url: "/visa/admin/template/saveorupdate",
				  cache: false,
				  async: false,  
				  data:{"template_name":template_name,"template":markupStr},
				  success: function(response){
					  console.log("Response is working");
					  $('#'+template_name+' .templ_save').show().delay(5000).fadeOut();
					 
					  },
					  error: function(){      
					 //  alert('Error while request on BlackListed');
					  }
			})
		  })
	 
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
	 
		  //extended date
		  $(".datepicker_all").datepicker({
				changeMonth: true,
		        changeYear: true,
		        yearRange: "+0:+100",
		        dateFormat: 'dd-M-yy',
		        minDate: new Date(),
		   	});
		  
		  
		  
		  
		  
		 $('#myForm').on('submit', function(e){
				 
			        var len = $('#extended_visa_date').val();
			        console.log("extend value:"+len);
			        if (len == "")
			        {
			        	e.preventDefault();
			        	$("#extend_error").show();
			        }
			    });
		  
	 
	//visa request received
		
		$(".datepicker_max").datepicker({
			changeMonth: true,
	        changeYear: true,
	        dateFormat: 'dd-M-yy',
	        clickInput:true,
	        maxDate: new Date(),

		});
		
		$(".datepicker_dob").datepicker({
            changeMonth: true,
            changeYear: true,
            yearRange: "-150:+0",
            dateFormat: 'dd-M-yy',
            clickInput:true,
            maxDate: new Date(),

        });
		
		
	 $('#sample').attr('readonly', 'true');
	 
	 
	 $("#date1").keypress(function(e)  {   
			//if the letter is not digit then display error and don't type anything    
			if (e.which != 8 && e.which != 0 &&(e.which>=97 || e.which<=122 || e.which>=65 || e.which<=90))
			{        //display error message            
				return false;    
			} 
			});
	 $("#date2").keypress(function(e)  {   
			//if the letter is not digit then display error and don't type anything    
			if (e.which != 8 && e.which != 0 &&(e.which>=97 || e.which<=122 || e.which>=65 || e.which<=90))
			{        //display error message            
				return false;    
			} 
			});
	 
/*********************************************REPORT********************************/	 
	 $("#generate").click(function(event){
			
		  var d1=$('#date1').val();
	     //  alert(d1);
	       var d2=$('#date2').val();
	      // alert(d2);
	       
	       var r1=document.getElementById('r1').checked;
	       var r2=document.getElementById('r2').checked;
	       var r3=document.getElementById('r3').checked;
	       var r4=document.getElementById('r4').checked;
	       var r5=document.getElementById('r5').checked;
	       var r6=document.getElementById('r6').checked;
	       var r7=document.getElementById('r7').checked;
	       var r8=document.getElementById('r8').checked;
	       var r9=document.getElementById('r9').checked;

	       /*if(d1 =='' || d2 == ''){
	    	   event.preventDefault();
	    	   $("#from_error").show();
	       }else{
	    	   $("#from_error").hide();

	       }*/
	       
	       if(r1==false && r2==false && r3==false && r4==false && r5==false && r6==false && r7==false && r8==false&& r9==false){
	    	   event.preventDefault();
	    	   $("#category_error").show();
	       }else{
	    	   $("#category_error").hide();

	       }
	       if((d1 !='' && d1 !== undefined )||( d2 != ''&&  d2 !== undefined)){
	    	   if(r1==false && r2==false && r3==false && r4==false && r5==false && r6==false && r7==false && r8==false){
		    	   event.preventDefault();
		    	   $("#category_error").show();
		       }else{
		    	   $("#category_error").hide();

		       }
	    	   
	       }
	       //for issunace
		if (document.getElementById('r1').checked) {
            //alert("isuance");
              //alert("d1"+d1);
              if(d1 =='' || d2 == ''){
   	    	   event.preventDefault();
   	    	   $("#from_error").show();
   	       }else{
   	    	   $("#from_error").hide();
   	    	   
   	   	 
   			var url="/visa/reports/list_report?param1="+d1+"&param2="+d2; 
   			window.location.href = url;

   	       }

   
		}
		
		
		else if(document.getElementById('r2').checked) {
		       
		     /*working*/  //var url="/visa/renewal/renewal_list_report?param1="+d1+"&param2="+d2;
			  
			 if(d1 =='' || d2 == ''){
	   	    	   event.preventDefault();
	   	    	   $("#from_error").show();
	   	       }else{
	   	    	   $("#from_error").hide();
			       var url="/visa/reports/renewal_list_report?param1="+d1+"&param2="+d2; 
			       window.location.href = url;
	   	            }
		
		}
		
		
		else if(document.getElementById('r3').checked) {
		    //  alert("cancel");
		       
		       
			//var url="/visa/cancel/cancel_list_report?param1="+d1+"&param2="+d2;
			 if(d1 =='' || d2 == ''){
	   	    	   event.preventDefault();
	   	    	   $("#from_error").show();
	   	       }else{
	   	    	   $("#from_error").hide();
			 var url="/visa/reports/cancel_list_report?param1="+d1+"&param2="+d2;
		       window.location.href = url;
	   	       		}
		}
		
		else if(document.getElementById('r4').checked) {
		    //  alert("cancel");
			 if(d1 =='' || d2 == ''){
	   	    	   event.preventDefault();
	   	    	   $("#from_error").show();
	   	       }else{
	   	    	   $("#from_error").hide();
		       var url="/visa/reports/reevidence_list_report?param1="+d1+"&param2="+d2;
				window.location.href = url;
	   	            }
	
		}
		else if(document.getElementById('r5').checked) {
		    //  alert("cancel");
			 if(d1 =='' || d2 == ''){
	   	    	   event.preventDefault();
	   	    	   $("#from_error").show();
	   	       }else{
	   	    	   $("#from_error").hide();
		       var url="/visa/reports/blacklisted_list_report?param1="+d1+"&param2="+d2;
				window.location.href = url;
	
	   	       }
		}
		else if(document.getElementById('r6').checked) {
		    //  alert("cancel");
			 if(d1 =='' || d2 == ''){
	   	    	   event.preventDefault();
	   	    	   $("#from_error").show();
	   	       }else{
	   	    	   $("#from_error").hide();
		       var url="/visa/reports/deported_list_report?param1="+d1+"&param2="+d2;
				window.location.href = url;
	   	       }    
		}
		else if(document.getElementById('r7').checked) {
		    //  alert("cancel");
			 if(d1 =='' || d2 == ''){
	   	    	   event.preventDefault();
	   	    	   $("#from_error").show();
	   	       }else{
	   	    	   $("#from_error").hide();
		       var url="/visa/reports/travelbaned_list_report?param1="+d1+"&param2="+d2;
				window.location.href = url;
	   	       }
		}
		else if(document.getElementById('r8').checked) {
		    //  alert("cancel");
			 if(d1 =='' || d2 == ''){
	   	    	   event.preventDefault();
	   	    	   $("#from_error").show();
	   	       }else{
	   	    	   $("#from_error").hide();
		       var url="/visa/reports/overstayer_list_report?param1="+d1+"&param2="+d2;
				window.location.href = url;
	   	       }
		}
		else if(document.getElementById('r9').checked) {
		     // alert("POTTEN");
			 /*if(d1 =='' || d2 == ''){
	   	    	   event.preventDefault();
	   	    	   $("#from_error").show();
	   	       }else{
	   	    	   $("#from_error").hide();*/
		      // var url="/visa/reports/potential_overstayer_list_report?param1="+d1+"&param2="+d2;
		       var url="/visa/reports/potential_overstayer_list_report";
				window.location.href = url;
	   	       //}
		}
		
		})
		
		$(".radiobutton_center input:radio").click(function(){
			//alert("called");
			var value = $(this).val();
			if(parseInt(value) == 8){
				$("#category_error").hide();
				$("#date1").val("");
				$("#date2").val("");
				$("#date1").datepicker('disable');
				$("#date2").datepicker('disable');
				$('#date1').attr('readonly', true);
			    $('#date2').attr('readonly', true);
				
			}else{
				$("#date1").datepicker('enable');
				$("#date2").datepicker('enable');
				$('#date1').attr('readonly', false);
			    $('#date2').attr('readonly', false);
				
				
			}
			
			
		})
		
		/*********************REPORT OVERALL***********************************/
		$("#generateOverall").click(function(event){
			
			
		  var d1=$('#date1').val();
	     //  alert(d1);
	       var d2=$('#date2').val();
	      // alert(d2);
	       
	       var r1=document.getElementById('r12').checked;
	       var r2=document.getElementById('r22').checked;
	      

	       /*if(d1 =='' || d2 == ''){
	    	   event.preventDefault();
	    	   $("#from_error").show();
	       }else{
	    	   $("#from_error").hide();

	       }*/
	       
	       if(r1==false && r2==false){
	    	   event.preventDefault();
	    	   $("#category_error").show();
	       }else{
	    	   $("#category_error").hide();

	       }
	       if((d1 !='' && d1 !== undefined )||( d2 != ''&&  d2 !== undefined)){
	    	   if(r1==false && r2==false){
		    	   event.preventDefault();
		    	   $("#category_error").show();
		       }else{
		    	   $("#category_error").hide();

		       }
	    	   
	       }
	       //for issunace
		if (document.getElementById('r12').checked) {
            //alert("isuance");
              //alert("d1"+d1);
              if(d1 =='' || d2 == ''){
   	    	   event.preventDefault();
   	    	   $("#from_error").show();
   	       }else{
   	    	   $("#from_error").hide();
   	    	   
   	   	 
   			var url="/visa/reports/list_report_overall?param1="+d1+"&param2="+d2; 
   			window.location.href = url;

   	       }

   
		}
		
		
		else if(document.getElementById('r22').checked) {
		       
		     /*working*/  //var url="/visa/renewal/renewal_list_report?param1="+d1+"&param2="+d2;
			  
			 if(d1 =='' || d2 == ''){
	   	    	   event.preventDefault();
	   	    	   $("#from_error").show();
	   	       }else{
	   	    	   $("#from_error").hide();
			       var url="/visa/reports/list_report_overallRenew?param1="+d1+"&param2="+d2; 
			       window.location.href = url;
	   	            }
		
		}
		
		
		else if(document.getElementById('r3').checked) {
		    //  alert("cancel");
		       
		       
			//var url="/visa/cancel/cancel_list_report?param1="+d1+"&param2="+d2;
			 if(d1 =='' || d2 == ''){
	   	    	   event.preventDefault();
	   	    	   $("#from_error").show();
	   	       }else{
	   	    	   $("#from_error").hide();
			 var url="/visa/reports/cancel_list_report?param1="+d1+"&param2="+d2;
		       window.location.href = url;
	   	       		}
		}
		
		else if(document.getElementById('r4').checked) {
		    // alert("cancel");
			 if(d1 =='' || d2 == ''){
	   	    	   event.preventDefault();
	   	    	   $("#from_error").show();
	   	       }else{
	   	    	   $("#from_error").hide();
		       var url="/visa/reports/reevidence_list_report?param1="+d1+"&param2="+d2;
				window.location.href = url;
	   	            }
	
		}
		else if(document.getElementById('r5').checked) {
		    //  alert("cancel");
			 if(d1 =='' || d2 == ''){
	   	    	   event.preventDefault();
	   	    	   $("#from_error").show();
	   	       }else{
	   	    	   $("#from_error").hide();
		       var url="/visa/reports/blacklisted_list_report?param1="+d1+"&param2="+d2;
				window.location.href = url;
	
	   	       }
		}
		else if(document.getElementById('r6').checked) {
		    //  alert("cancel");
			 if(d1 =='' || d2 == ''){
	   	    	   event.preventDefault();
	   	    	   $("#from_error").show();
	   	       }else{
	   	    	   $("#from_error").hide();
		       var url="/visa/reports/deported_list_report?param1="+d1+"&param2="+d2;
				window.location.href = url;
	   	       }    
		}
		else if(document.getElementById('r7').checked) {
		    //  alert("cancel");
			 if(d1 =='' || d2 == ''){
	   	    	   event.preventDefault();
	   	    	   $("#from_error").show();
	   	       }else{
	   	    	   $("#from_error").hide();
		       var url="/visa/reports/travelbaned_list_report?param1="+d1+"&param2="+d2;
				window.location.href = url;
	   	       }
		}
		else if(document.getElementById('r8').checked) {
		    //  alert("cancel");
			 if(d1 =='' || d2 == ''){
	   	    	   event.preventDefault();
	   	    	   $("#from_error").show();
	   	       }else{
	   	    	   $("#from_error").hide();
		       var url="/visa/reports/overstayer_list_report?param1="+d1+"&param2="+d2;
				window.location.href = url;
	   	       }
		}
		else if(document.getElementById('r9').checked) {
		     // alert("POTTEN");
			 /*if(d1 =='' || d2 == ''){
	   	    	   event.preventDefault();
	   	    	   $("#from_error").show();
	   	       }else{
	   	    	   $("#from_error").hide();*/
		      // var url="/visa/reports/potential_overstayer_list_report?param1="+d1+"&param2="+d2;
		       var url="/visa/reports/potential_overstayer_list_report";
				window.location.href = url;
	   	       //}
		}
		
		})
		
		$(".radiobutton_center input:radio").click(function(){
			//alert("called");
			var value = $(this).val();
			if(parseInt(value) == 8){
				$("#category_error").hide();
				$("#date1").val("");
				$("#date2").val("");
				$("#date1").datepicker('disable');
				$("#date2").datepicker('disable');
				$('#date1').attr('readonly', true);
			    $('#date2').attr('readonly', true);
				
			}else{
				$("#date1").datepicker('enable');
				$("#date2").datepicker('enable');
				$('#date1').attr('readonly', false);
			    $('#date2').attr('readonly', false);
				
				
			}
			
			
		})
		
		/*******************Report - immmigration**************************/	
		
	/*	window.onload = function() {
		 
	       if (document.getElementById('i1').checked) {
	    	   
				alert("for auto incoming");
	    	   
	       
	       $.ajax({
				  type: "post",
				  url: "/visa/visa/getvisacategory1",
				  cache: false,
				  cache: false, 
				  data:{"visa_type":type},
				  success: function(response){
					  console.log(response);
					//  $('#categry').find('option').remove()
					// $("#categry").append("<option value='no' >select</form:option> ");
					  
					  $.each(response, function(index, key) {
						  $("#flight_date").append("<option value='"+ key.id +"' >"+ key.category +"</option>");
						  console.log(key.category);
						  
					  })
					 
					  },
					  error: function(){      
					  // alert('Error while request..');
					  }
			})
			
	       
	       }
		
		}*/
		
		 $("#generate_immi").click(function(event){
//			 alert("generate_immi");
			event.preventDefault();
		  var d1=$('#date1').val();
	    
	       var d2=$('#date2').val();
	    
	       var flight_no=$('#flight_date').val();
	       
	       var r1=document.getElementById('i1').checked;
	       var r2=document.getElementById('i2').checked;
	       var r5=document.getElementById('i5').checked;

	       
	       if(r1 == false && r2 == false && r5 == false && flight_no == ''){
	    	   event.preventDefault();
	    	   $("#message_error").show();
	       }else{
	    	   $("#message_error").hide();

	       }
	       
	      
	    	   
	       
	    
		if (document.getElementById('i1').checked) {
//			alert("if condition 111")
			 
			if(d1=="" && d2=="" && flight_no ==""){
				 event.preventDefault();
		    	 $("#flight_error").show();
			}else{
			 $("#flight_error").hide();
			}
			
			if((d1=='' && d2!='') || d2=='' && d1!='' ){
				$("#from_error").show();
			    }
				else{
					$("#from_error").hide();
				}
				
			
			//when only flight no is selected
			if(d1=="" && d2=="" && flight_no!==""){
				
//				alert("aler1")
		    	  
				//var url="/visa/reports/incoming_list_report_byflight?param1="+d1+"&param2="+d2+"&param3="+flight_no;
				window.location.href ="/visa/reports/incoming_list_reportby_flight?param3="+flight_no;
				//window.location.href =url;
			    	  
			}
			
				
			
             // when d1,d2,flightno is selected
			  if(flight_no!=="" && d1!="" && d2!="")
	    	   {
//				  alert("alert22");
		      // window.location.href = "/visa/arrival/incoming_list_report?param1="+d1+"&param2="+d2+"&param3="+flight_no;
		       window.location.href = "/visa/reports/incoming_list_report?param1="+d1+"&param2="+d2+"&param3="+flight_no;

	    	   }
			  
			  // with out flight no
			  if(flight_no=="" && d1!="" && d2!="")
				  {
				  
//				  alert("alert3");
			    //window.location.href = "/visa/arrival/incoming_list_report_without_flightno?param1="+d1+"&param2="+d2+"&param3="+flight_no;
				    window.location.href = "/visa/reports/incoming_list_report_without_flightno?param1="+d1+"&param2="+d2+"&param3="+flight_no;

				  }
			 
		}
		
		
		
		//OUT GOING CONDITION
		else if (document.getElementById('i2').checked) {
//		     alert("outgoing");
		      
			if(d1=="" && d2=="" && flight_no ==""){
				 event.preventDefault();
		    	 $("#flight_error").show();
			}else{
			 $("#flight_error").hide();
			}
			
			if((d1=='' && d2!='') || d2=='' && d1!='' ){
				$("#from_error").show();
			    }
				else{
					$("#from_error").hide();
				}
			
			if(d1=="" && d2=="" && flight_no ==""){
				 event.preventDefault();
		    	 $("#flight_error").show();
			}else{
			 $("#flight_error").hide();
			}
			
			
			//when only flight no is selected
			if(d1=="" && d2=="" && flight_no!==""){
				
				//alert("out going d1 d2 null and flight not null"+flight_no);
				
				//var url="/visa/arrival/outgoing_list_report_byflight?param1="+d1+"&param2="+d2+"&param3="+flight_no+"";
				//window.location.href = "/visa/arrival/outgoing_list_report_byflight?param1="+d1+"&param2="+d2+"&param3="+flight_no;
				window.location.href = "/visa/reports/outgoing_list_report_byflight?param1="+d1+"&param2="+d2+"&param3="+flight_no;

			    	   }
				

			
			
			
			// when all d1,d2,flight no is given
			 if(flight_no!=="" && d1!="" && d2!="")
	    	   {
	    	  
			//var url="/visa/arrival/outgoing_list_report?param1="+d1+"&param2="+d2+"&param3="+flight_no+"";
		    // window.location.href = "/visa/arrival/outgoing_list_report?param1="+d1+"&param2="+d2+"&param3="+flight_no;	    	 
		     window.location.href = "/visa/reports/outgoing_list_report?param1="+d1+"&param2="+d2+"&param3="+flight_no;
	    	   }
			 
			 //when flightno null and d1,d2 given
			  if(flight_no=="" && d1!="" && d2!="")
				  {
					//var url="/visa/arrival/outgoing_list_report_without_flightno?param1="+d1+"&param2="+d2+"&param3="+flight_no+"";
/*			     window.location.href = "/visa/arrival/outgoing_list_report_without_flightno?param1="+d1+"&param2="+d2+"&param3="+flight_no;
*/		    	 
				     window.location.href = "/visa/reports/outgoing_list_report_without_flightno?param1="+d1+"&param2="+d2+"&param3="+flight_no;

				  }
			
			
			
			
			/*original
		      var url="/visa/arrival/outgoing_list_report?param1="+d1+"&param2="+d2;
				window.location.href = url;*/
				}
		
		
		//ON HOLD CONDITION
		else if(document.getElementById('i5').checked) {
//		      alert("renewal");
		       
			//current date
			
			if(d1=="" && d2==""){
//				alert("currenr date");
				window.location.href = "/visa/reports/all_incoming_and_outgoing_list_currentdate?param1="+d1+"&param2="+d2+"&param3="+flight_no;
			}
			
			//with date
           if(d1!="" && d2!=""){
				window.location.href = "/visa/reports/all_incoming_and_outgoing_list_report?param1="+d1+"&param2="+d2;
			}
			
			
			
			
			
			
		
		
		}
	
		else if(document.getElementById('i4').checked) {
//		      alert("x1");
		     
			
			//when d1,d2,flight no is given
			 if(d1!="" && d2!="" && flight_no!=="")
	    	   {
				// var url="/visa/visa/rejected_report_all?param1="+d1+"&param2="+d2+"&param3="+flight_no;
				 window.location.href ="/visa/visa/rejected_report_all?param1="+d1+"&param2="+d2+"&param3="+flight_no;
	    	 
	    	   }
			 
			 //when d1,d2 is given
			 if(d1!="" && d2!="" && flight_no=="")
			  {
				//var url="/visa/visa/rejected_report_without_flightno?param1="+d1+"&param2="+d2+"&param3="+flight_no+"";
				window.location.href = "/visa/visa/rejected_report_without_flightno?param1="+d1+"&param2="+d2+"&param3="+flight_no;
		    	 
			  }
			 
			 //only flight no
			 if(flight_no!= "" && d1=="" && d2=="")
			 {
				 //var url="/visa/visa/rejected_report_withonly_flightno?param1="+flight_no;
				window.location.href ="/visa/visa/rejected_report_withonly_flightno?param1="+flight_no;
			 }
			
			
			
		/*	

			 if(flight_no!=="")
	    	   {
	    	   //alert("not null");
	    	  
	    	   
			
			
			var url="/visa/visa/blacklisted_report?param1="+d1+"&param2="+d2+"&param3="+flight_no+"";
		window.location.href = url;
	    	 
	    	   }
			  else
				  {
					var url="/visa/visa/blacklisted_report_without_flightno?param1="+d1+"&param2="+d2+"&param3="+flight_no+"";
			window.location.href = url;
		    	 
				  }
			
			
			*/
			
			
			
			
			
			
		      /* var url="/visa/visa/blacklisted_report?param1="+d1+"&param2="+d2;
				window.location.href = url;
		*/
		
		}
		 })
		
		
		 //processed visa
		 
		 $("#generate_processed").click(function(event){
			   event.preventDefault();
			   var d1=$('#date1').val();
		       var d2=$('#date2').val();
		       var filter_id=$('#filter_id').val();
		     
			       if(d1 =='' || d2 == ''){
			    	   event.preventDefault();
			    	   $("#from_error").show();
			       }else{
			    	   $("#from_error").hide();
			    	   
			    	   
			    	   if(filter_id==0){
			    		  // alert("filter"+filter_id+"all");
			    		   if(d1 =='' || d2 == ''){
					    	   event.preventDefault();
					    	   $("#from_error").show();
			    		   }else{
			    			   $("#from_error").hide();
							window.location.href ="/visa/reports/all_processed_visa?param1="+d1+"&param2="+d2;
			    		   }
			    	   }else if(filter_id==1){
			    		   
			    		  // alert("filter"+filter_id+"active");
			    		   if(d1 =='' || d2 == ''){
					    	   event.preventDefault();
					    	   $("#from_error").show();
			    		   }else{
			    			  // alert("not null");
			    			   $("#from_error").hide();
			    			  // alert("calling actice")
							window.location.href ="/visa/reports/active_processed_visa?param1="+d1+"&param2="+d2;
			    		   }
			    		   }
			    	   
			    	   
			    	   
			       }
			    	  /* if(filter_id==0){
			    		   //alert("filter"+filter_id);
			    		   if(d1 =='' || d2 == ''){
					    	   event.preventDefault();
					    	   $("#from_error").show();
			    		   }else{
			    			   $("#from_error").hide();
			    			   alert("not null");
							window.location.href ="/visa/reports/all_processed_visa?param1="+d1+"&param2="+d2;
			    		   }
			    	   }else if(filter_id==1){
			    		   
			    		   
			    		  // alert("filter"+filter_id);
			    		   if(d1 =='' || d2 == ''){
					    	   event.preventDefault();
					    	   $("#from_error").show();
			    		   }else{
			    			  // alert("not null");
			    			   $("#from_error").hide();
							window.location.href ="/visa/reports/active_processed_visa?param1="+d1+"&param2="+d2;
			    		   }
			    		   }
*/
			       

			   
					
			 })
		
		

	$("#generate_pay").click(function(event){			//08/07/2017
		var d1=$('#date1').val();
	      // alert(d1);
	       var d2=$('#date2').val();
	       //alert(d2);
	       
	       var r1=document.getElementById('visafee').checked;
	       var r2=document.getElementById('processfee').checked;
	       var r3=document.getElementById('reevidencefee').checked;
	      
	       
	       if(r1==false && r2==false && r3==false){
	    	   event.preventDefault();
	    	   $("#category_error").show();
	       }else{
	    	   $("#category_error").hide();

	       }
	       
	       
	       
	     
		       if(d1 =='' || d2 == ''){
		    	   event.preventDefault();
		    	   $("#from_error").show();
		       }else{
		    	   $("#from_error").hide();

		       }
		
			if(document.getElementById('visafee').checked){

			       if(d1 =='' || d2 == ''){
			    	   event.preventDefault();
			    	   $("#from_error").show();
			       }else{
			    	   $("#from_error").hide();
				
				var url="/visa/reports/list_fee_report?param1="+d1+"&param2="+d2;
				window.location.href = url;
			       }
			}
			
			if(document.getElementById('processfee').checked){

			       if(d1 =='' || d2 == ''){
			    	   event.preventDefault();
			    	   $("#from_error").show();
			       }else{
			    	   $("#from_error").hide();
				//var url="/visa/renewal/renewal_fee_report?param1="+d1+"&param2="+d2;
				var url="/visa/reports/renewal_fee_report?param1="+d1+"&param2="+d2;

				window.location.href = url;
			       }
			}
			
			if(document.getElementById('reevidencefee').checked){

			       if(d1 =='' || d2 == ''){
			    	   event.preventDefault();
			    	   $("#from_error").show();
			       }else{
			    	   $("#from_error").hide();
				//var url="/visa/renewal/reevidencefee_fee_report?param1="+d1+"&param2="+d2;
				var url="/visa/reports/reevidencefee_fee_report?param1="+d1+"&param2="+d2;

			    	   window.location.href = url;
			       }
			}
			
		})
		
		
	
		
		
	
	
	 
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
					 //  alert('Error while request on BlackListed');
					  }
			})
		}
	 
	 
	 
	 
	 $("#tab").hide();
	 
	 
		console.log("Executed ");	
		$("#overstayed").hide();
		$(".blacklisted-div").hide();
		$(".checkout").hide();
		$(".eligible").hide();
		$("#live_cancel").hide();
		
		
		var type=$("#visa-type").val();
		console.log("VISA TYPE:"+type);
		
		if(type.length>0)
			{
			
			
			
		$.ajax({
			  type: "post",
			  url: "/visa/visa/getvisacategory",
			  cache: false,
			  cache: false, 
			  data:{"visa_type":type},
			  success: function(response){
				  console.log(response);
				//  $('#categry').find('option').remove()
				// $("#categry").append("<option value='no' >select</form:option> ");
				  
				  $.each(response, function(index, key) {
					  $("#categry").append("<option value='"+ key.id +"' >"+ key.category +"</option>");
					  console.log(key.category);
					  
				  })
				 
				  },
				  error: function(){      
				  // alert('Error while request..');
				  }
		})
		
			}
		
		/*$("#myForm").load(function(){
			alert("type");
			var type=$("#visa-type").val();
			console.log("VISA TYPE:"+type);
		})	*/
		
		//CATEGORY AJAX
		
		$('#visa-type').on('change', function() {
			//alert( this.value );
			$.ajax({
				  type: "post",
				//  url: "/visa/visa/getvisacategory",
				  url: "/visa/visa/getvisaclassification",
				  cache: false,
				  cache: false, 
				  data:{"visa_type":this.value},
				  success: function(response){
					  console.log("visa"+response);
					 $('#classification').find('option').remove()
					 $("#classification").append("<option value='no' >select</form:option> ");
					  
					  $.each(response, function(index, key) {
						  $("#classification").append("<option value='"+ key +"' >"+ key +"</option>");
						 // console.log(key.classification);
						  
					  })
					 
					  },
					  error: function(){      
					  // alert('Error while request..');
					  }
			})
		})
		
		$('#classification').on('change', function() {
			//alert( this.value );
			var vis_type=$("#visa-type").val();
			$.ajax({
				  type: "post",
				  url: "/visa/visa/getvisacategory",
				  //url: "/visa/visa/getvisaclassification",
				  cache: false,
				  cache: false, 
				  data:{"classification":this.value,"visa_type":vis_type},
				  success: function(response){
					  console.log("visa"+response);
					 $('#categry').find('option').remove()
					 $("#categry").append("<option value='no' >select</form:option> ");
					  
					  $.each(response, function(index, key) {
						  $("#categry").append("<option value='"+ key.id +"' >"+ key.category +"</option>");
						 // console.log(key.classification);
						  
					  })
					 
					  },
					  error: function(){      
					  // alert('Error while request..');
					  }
			})
		})
		
		
		
	
//report
		
		
		
		
		
		
		
		
		
		
/*		
	$('#categry').on('change', function() {
			//alert( this.value );
			$.ajax({
				  type: "post",
				  url: "/visa/visa/getvisacategory",
				  cache: false,
				  cache: false, 
				  data:{"visa_type":this.value},
				  success: function(response){
					  console.log(response);
					  $('#categry').find('option').remove()
					 $("#categry").append("<option value='no' >select</form:option> ");
					  
					  $.each(response, function(index, key) {
						  $("#categry").append("<option value='"+ key.id +"' >"+ key.category +"</option>");
						  console.log(key.category);
						  
					  })
					 
					  },
					  error: function(){      
					   alert('Error while request..');
					  }
			})
		})
		*/
		
		
		
		
		
	 $("#cancelcan1,#cancelcan3,#cancelcan2").click(function(){
			//	alert("clicked sav");
				window.location.href = "/visa/visa/cancel/listapplications";
				return false;
				
			});
	 
		
		$("#re_cancelbtn,#renew_cancelbtn,#can_cancelbtn,#cancel_dir").click(function(){
			//	alert("clicked sav");
				window.location.href = "/visa/visa/search";
				return false;
				
			});
		
 
	
	  $("#cancelcan").click(function(e){
			
			
			console.log("clicked cancelled");
	e.preventDefault();
	var env = "test";
	if(env == "test"){
		var hostName = "/visa";
	}else{
		var hostName = "";
	}
	window.location.href = hostName+"/visa/cancel/listapplications";
	})
	 
	 
	 
        $('#myCarousel').carousel({
                interval:0
        });
 
       
        $('[id^=carousel-selector-]').click(function () {
        var id_selector = $(this).attr("id");
        try {
            var id = /-(\d+)$/.exec(id_selector)[1];
            console.log(id_selector, id);
            jQuery('#myCarousel').carousel(parseInt(id));

        } catch (e) {
            console.log('Regex failed!', e);
        }
    });
       // When the carousel slides, auto update the text
        // $('#myCarousel').on('slid.bs.carousel', function (e) {
        //          var id = $('.item.active').data('slide-number');
        //         $('#carousel-text').html($('#slide-content-'+id).html());
        // });
});
 
 
 
 //display message on top
 $(document).ready(function(){
	    $('[data-toggle="tooltip"]').tooltip();   
	});

 
 /***************REPORT DATA*********************/
 
 
 
 
 
 
 
 
/***************scanned-image thumbnail--ends*********************/


 
 
 /*************************AJAX FILE SUBMIT***********************/
 
 
 
 jQuery(document).ready(function($) {
		
	 
		console.log("add more ajax ready");
		
		 $("#btnSubmit").click(function (event) {
			 
			/* $('#fileUploadForm').on('submit',function (e) {
		        	*/

//alert("inside addmore")

				console.log("add more click ready");
				
		 //stop submit the form, we will post it manually.
			 event.preventDefault();

			 // Get form
		        var form = $('#fileUploadForm')[0];

				// Create an FormData object
		        var data = new FormData(form);

			 
		   // disabled the submit button
		     //  $("#btnSubmit").prop("disabled", true);
		       
			
			var no=$('#idd').val();
			
				 console.log("ID in ajax:"+no);
			if(!no=='')
			{
				 $.ajax({
			            type: "POST",
			            enctype: 'multipart/form-data',
			            url: " /visa/visa/addmore1/"+no,
			            data:new FormData(document.getElementById("form")),
			            processData: false,
			            contentType: false,
			            cache: false,
			            success: function (data) {
			            	
						//console.log("url"+data);
						// var url="/visa/visa/checkavailability/directorapproval/26/pending_approval1";
						//window.location.href = url;
						/*imgContainer.html('');
			              var img = '<img src="data:' + data. + ';base64,'
			                  + data.base64 + '"/>';
			    
			              imgContainer.append(img);*/
			            	 $('#form')[0].reset();
			            	 $("#chose-file2").hide();
			            	 $("#upload-cat2").hide();
			            	 $("#chose-file3").hide();
			            	 $("#upload-cat3").hide();
			            	$('#imagemodal').modal('hide');
			            	
						showajax(data);
						
						
						//$("#imagemodal").hide();
						//$("#form2").show();
						//response( data );
						
						
					
					}
			})
			}
		//	location.reload();
		

		})
		
	//------------------------------file upload new application list ARUN	 
		
		 $("#fileUplodNewapp").click(function (event) {
			 
			

				console.log("add more click ready");
				
		 //stop submit the form, we will post it manually.
			 event.preventDefault();

			 // Get form
		        var form = $('#fileUploadForm')[0];

				// Create an FormData object
		        var data = new FormData(form);

			 
		   // disabled the submit button
		     //  $("#btnSubmit").prop("disabled", true);
		       
			
			var no=$('#idd').val();
				 console.log("ID in ajax:"+no);
			if(!no=='')
			{
				 $.ajax({
			            type: "POST",
			            enctype: 'multipart/form-data',
			            url: "/visa/visa/newappAddmore1/"+no,
			            data:new FormData(document.getElementById("form")),
			            processData: false,
			            contentType: false,
			            cache: false,
			            success: function (data) {
			            	
						//console.log("url"+data);
						// var url="/visa/visa/checkavailability/directorapproval/26/pending_approval1";
						//window.location.href = url;
						/*imgContainer.html('');
			              var img = '<img src="data:' + data. + ';base64,'
			                  + data.base64 + '"/>';
			    
			              imgContainer.append(img);*/
//			            	 $('#form')[0].reset();
//			            	 $("#chose-file2").hide();
//			            	 $("#upload-cat2").hide();
//			            	 $("#chose-file3").hide();
//			            	 $("#upload-cat3").hide();
	//		            	$('#imagemodal_Upload').modal('hide');
			            	//showajax(data);
			            	location.reload();
						
						//$("#imagemodal").hide();
						//$("#form2").show();
						//response( data );
						
						
					
					}
			})
			}
		//	location.reload();
		

		})
		
		
		
//------------------------------------file upload Renewl apllication list ARUN
		
		
		 $("#renewalFileUP").click(function (event) {
			 
			/* $('#fileUploadForm').on('submit',function (e) {
		        	*/

//alert("inside addmore")
			

				console.log("add more click ready");
				
		 //stop submit the form, we will post it manually.
			 event.preventDefault();

			 // Get form
		        var form = $('#fileUploadForm')[0];

				// Create an FormData object
		        var data = new FormData(form);

			 
		   // disabled the submit button
		     //  $("#btnSubmit").prop("disabled", true);
		       
			
			var no=$('#idd').val();
			
				 console.log("ID in ajax:"+no);
			if(!no=='')
			{
				 $.ajax({
			            type: "POST",
			            enctype: 'multipart/form-data',
			            url: "/visa/renewal/renewalAddmore1/"+no,
			            data:new FormData(document.getElementById("form")),
			            processData: false,
			            contentType: false,
			            cache: false,
			            success: function (data) {
			            	
						//console.log("url"+data);
						// var url="/visa/visa/checkavailability/directorapproval/26/pending_approval1";
						//window.location.href = url;
						/*imgContainer.html('');
			              var img = '<img src="data:' + data. + ';base64,'
			                  + data.base64 + '"/>';
			    
			              imgContainer.append(img);*/
//			            	 $('#form')[0].reset();
//			            	 $("#chose-file2").hide();
//			            	 $("#upload-cat2").hide();
//			            	 $("#chose-file3").hide();
//			            	 $("#upload-cat3").hide();
//			            	$('#imagemodal').modal('hide');
			            	//showajax(data);
			            	location.reload();
						
						//$("#imagemodal").hide();
						//$("#form2").show();
						//response( data );
						
						
					
					}
			})
			}
		//	location.reload();
		

		})
		
		

		 $(document).on('click', '.pop_class', function(e) {
			 	var full_id = $(this).attr("id");
			 	var id = full_id.split("_");
				e.preventDefault();
				$('#imagepreview_'+id[1]).attr('src', $('#imageresource').attr('src')); // here asign the image to the modal when the user click the enlarge link
				$('#imagemodal_'+id[1]).modal('show'); // imagemodal is the id attribute assigned to the bootstrap modal, then i use the show function
			 	

			});
		
		/* $(document).on('click', '.pop_class', function(e) {
			 	//var full_id = $(this).attr("id");
			 	//var id = full_id.split("_");
				e.preventDefault();
				$('#imagepreview').attr('src', $('#imageresource').attr('src')); // here asign the image to the modal when the user click the enlarge link
				$('#imagemodal').modal('show'); // imagemodal is the id attribute assigned to the bootstrap modal, then i use the show function
			 	

			}); 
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
		
		
		

	})
 
 /*function showajax(data)
{
	 
	 
	 
	//alert("inside showajax");
	 
	var string="";
	
	console.log("inside show ajax data");
	 for ( var i = 0, len=data.length; i < len; ++i) {
	
		 var user = data[i];
		
         //alert("file name"+user.file_name);
         
         ////  alert("file name"+user.doc_type);
         
        // //  alert("file name"+user.file_name);
		 
		 
         
		 string=string+'<div class="form-group" id="hide_'+user.id+'">'
		 +'<label class="col-sm-4 col-xs-12" for="pay-receipt"> '+user.doc_type+'</label><div class="col-sm-5 col-xs-10"><input id="pay-receipt" value="'+user.file_name+'" class="form-control" readonly="readonly" type="text">'
		 +'</div><!-- Icon --><div class="col-sm-2 col-xs-2"><a href="#" id="pop_'+i+'"> <img src="/visa/resources/images/view.png" class="img-thumbnail" alt="" style="max-width: inherit;" width="30" height="30"></a>'
		 +'<img src="/visa/resources/images/delete_icon.png" class="img-thumbnail doc_delete" id="'+user.id+'" alt="" style="max-width: inherit;" width="30" height="30"></div></div>'
		 +'<div class="modal fade" id="imagemodal_'+i+'" tabindex="-1" role="dialog" aria-labelledby="myModalLabel" aria-hidden="true">'
        +' <div class="modal-dialog">'
        +' <div class="modal-content">'
           +'<div class="modal-header">'
            +' <button type="button" class="close" data-dismiss="modal"><span aria-hidden="true">&times;</span><span class="sr-only">Close</span></button> '           
          +' </div>'
         +'<div class="modal-body">'
           
				+'<object style="width:100%;height:300px;"  id="imagepreview_'+i+'" data="http://localhost:8080/visa/resources/images/"'+user.file_name+'" >'
				+'</object>'
				+'<a href="http://localhost:8080/visa/resources/images/"'+user.file_name+'" target="_blank">Download</a>'
          +' </div>'
          +'</div>'
        +'</div>'
      +' </div>';
		 
		 string=string+'<div class="form-group" id="hide_'+user.id+'">'
		 					+'<label class="col-sm-4 col-xs-12" for="pay-receipt"></label> '
		 					+'<div class="col-sm-5 col-xs-10">'
		 						+'<input id="pay-receipt" type="text" value="'+user.file_name+'" class="form-control" readonly="readonly"> '
		 					+'</div> '
		 					+'<div class="col-sm-2 col-xs-2">'
		 						+'<a href="#" class="pop_class" id="pop_'+i+'">'
		 							+'<img src="/visa/resources/images/view.png" class="img-thumbnail" alt="" width="30" height="30" style="max-width: inherit;">'
		 						+'</a>'
		 						+'<img src="/visa/resources/images/delete_icon.png" class="img-thumbnail doc_delete" id="'+user.id+'" alt="" width="30" height="30" style="max-width: inherit;">'
		 						+'</div>'
		 				+'</div>'
		 		+'<div class="modal fade" id="imagemodal_'+i+'" tabindex="-1" role="dialog" aria-labelledby="myModalLabel" aria-hidden="true" style="display: none;">'
		 		+'<div class="modal-dialog">'
		 		+'<div class="modal-content">'
		 		+'<div class="modal-header">'
		 		+'<button type="button" class="close" data-dismiss="modal"><span aria-hidden="true">X</span><span class="sr-only">Close</span></button>'            
		 		+'</div>'
		 		+'<div class="modal-body">'
		 		+'<object style="width:100%;height:300px;" id="imagepreview_'+i+'" data="/visa/resources/images/'+user.file_name+'">'
		 		+'</object>'
		 		+'<a href="/visa/resources/images/'+user.file_name+'" target="_blank">Download</a>'
		 		+'</div>'
		 		+'</div>'
		 		+'</div>'
		 		+'</div>';
   

		       
		
		       
		 
		 
		 
		 
		$('#doc_append').html("").append(string);
		
		//localStorage.setItem('doc_append', string);
		
		
		  
        
        $("#pay-receipt").val(user.file_name);
 
 
	 }
}
 */
	
	 function showajax(data){
	var string="";
	////  alert("inside addmore ");
	console.log("inside show ajax data");
	console.log(data[0]);
	 for ( var i = 0, len=data.length; i < len; ++i) {
		 var user = data[i];
		 var file_name=user.file_name;
		 var file= file_name.split(".");
		 var format=file[1];
		 if(format == 'doc' || format == 'docx') {
			 string=string+'<div class="form-group" id="hide_'+user.id+'">'
				+'<label class="col-sm-4 col-xs-12" for="pay-receipt">'+user.doc_type+'</label> '
				+'<div class="col-sm-5 col-xs-10">'
					+'<input id="pay-receipt" type="text" value="'+file_name+'" class="form-control" readonly="readonly"> '
				+'</div> '
				+'<div class="col-sm-2 col-xs-2">'
					+'<a href="#" class="pop_class" id="pop_'+i+'">'
						+'<img src="/visa/resources/images/download.png" class="img-thumbnail" alt="" width="30" height="30" style="max-width: inherit;">'
					+'</a>'
					+'<img src="/visa/resources/images/delete_icon.png" class="img-thumbnail dialog_delete" id="'+user.id+'" alt="" width="30" height="30" style="max-width: inherit;">'
					+'</div>'
			+'</div>'
	+'<div class="modal fade" id="imagemodal_'+i+'" tabindex="-1" role="dialog" aria-labelledby="myModalLabel" aria-hidden="true" style="display: none;">'
	+'<div class="modal-dialog" style="width:75%;height:90%;">'
	+'<div class="modal-content" style="width:100%;height:100%;>'
	+'<div class="modal-header">'
	+'<button type="button" class="close" data-dismiss="modal"><span aria-hidden="true">X</span><span class="sr-only">Close</span></button>'            
	+'</div>'
	+'<div class="modal-body" style="height:100%;">'
	
	+'<a href="/visa/resources/images/'+user.file_name+'" target="_blank">'
    
	+'<object style="width:100%;height:75%;"  id="imagepreview_'+i+'" data="/visa/resources/images/download3.png" >'
	+'</object>'
	+'</a>'
	+'<a href="/visa/resources/images/'+user.file_name+'" target="_blank">Download</a>'
	+'</div>'
	+'</div>'
	+'</div>'
	+'</div>';
			 //$('#doc_append').html("").append(string).fadeIn(1000);
			 
			 }
		 else
			 {
			 string=string+'<div class="form-group" id="hide_'+user.id+'">'
				+'<label class="col-sm-4 col-xs-12" for="pay-receipt">'+user.doc_type+'</label> '
				+'<div class="col-sm-5 col-xs-10">'
					+'<input id="pay-receipt" type="text" value="'+file_name+'" class="form-control" readonly="readonly"> '
				+'</div> '
				+'<div class="col-sm-2 col-xs-2">'
					+'<a href="#" class="pop_class" id="pop_'+i+'">'
						+'<img src="/visa/resources/images/view.png" class="img-thumbnail" alt="" width="30" height="30" style="max-width: inherit;">'
					+'</a>'
					+'<img src="/visa/resources/images/delete_icon.png" class="img-thumbnail dialog_delete" id="'+user.id+'" alt="" width="30" height="30" style="max-width: inherit;">'
					+'</div>'
			+'</div>'
	+'<div class="modal fade" id="imagemodal_'+i+'" tabindex="-1" role="dialog" aria-labelledby="myModalLabel" aria-hidden="true" style="display: none;">'
	+'<div class="modal-dialog" style="width:75%;height:90%;">'
	+'<div class="modal-content" style:"width:100%;height:100%;">'
	+'<div class="modal-header">'
	+'<button type="button" class="close" data-dismiss="modal"><span aria-hidden="true">X</span><span class="sr-only">Close</span></button>'            
	+'</div>'
	+'<div class="modal-body" style="height:100%;">'
	+'<object style="width:100%;height:75%;" id="imagepreview_'+i+'" data="/visa/resources/images/'+user.file_name+'">'
	+'</object>'
	+'<a href="/visa/resources/images/'+user.file_name+'" target="_blank">Download</a>'
	+'</div>'
	+'</div>'
	+'</div>'
	+'</div>';


//$('#doc_append').html("").append(string).fadeIn(1000);

			 
			 }
		 
		//localStorage.setItem('doc_append', string);
		 var form_html = $("#form2").html()
			//localStorage.setItem('doc_append', string);
			localStorage.setItem('append_fromstorage',form_html);localStorage.setItem('append_fromstorage',form_html);
		
		
		  
        
        $("#pay-receipt").val(user.file_name);
 
 
	 }
	 $('#doc_append').html("").append(string).fadeIn(1000);
}
 
	
	
	
 
 /***************visa-passport_num autopopulate*********************/
 
 jQuery(document).ready(function($){
		console.log("Ready of visa_no");
		
		//Autocomplete visa_number List
		$( "#in" ).autocomplete({
		      source: function( request, response ) {
		    	  console.log("search"+request);
		    	 console.log(request.term);
		        $.ajax({
		        	type: "post",
		      		  url: "/visa/visa_pass_no",
		      		  cache: false,    
		      		  data:'search_val=' + request.term,
		          success: function( data ) {
		        	  console.log("emty");
		        	  console.log("dataas"+data);
		            response( data );
		          }
		        });
		      },
		     
		    });
		
	});
 
 /***************visa-passport_num autopopulate*********************/
 
 
 
 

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
	$(".datepicker_min_arr").datepicker({
		changeMonth: true,
        changeYear: true,
        dateFormat: 'dd-M-yy',
        yearRange: "-1:+100",
        clickInput:true,
        //minDate: -1,

	});
	
	$(".datepicker_min").datepicker({
		changeMonth: true,
        changeYear: true,
        dateFormat: 'dd-M-yy',
        yearRange: "+0:+30",
        clickInput:true,
        //minDate: 0,

	});
	
	
	$(".datepicker_pexp").datepicker({
		changeMonth: true,
        changeYear: true,
        dateFormat: 'dd-M-yy',
        yearRange: "+0:+30",
        clickInput:true,
        //minDate: 0,
        minDate: new Date()
	});
	

	
	
	$("#current_datepicker").datepicker('setDate', new Date());
	// $("#quantity2").datepicker('setDate', new Date());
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
	
	$("#quantity11").keypress(function(e)  {   
		//if the letter is not digit then display error and don't type anything    
		if (e.which != 8 && e.which != 0 &&(e.which>=97 || e.which<=122 || e.which>=65 || e.which<=90))
		{        //display error message            
			return false;    
		} 
		});
	
	$("#pass_issue_f").keypress(function(e)  {   
		//if the letter is not digit then display error and don't type anything    
		if (e.which != 8 && e.which != 0 &&(e.which>=97 || e.which<=122 || e.which>=65 || e.which<=90))
		{        //display error message            
			return false;    
		} 
		});
	
	$("#pass_expiry_f").keypress(function(e)  {   
		//if the letter is not digit then display error and don't type anything    
		if (e.which != 8 && e.which != 0 &&(e.which>=97 || e.which<=122 || e.which>=65 || e.which<=90))
		{        //display error message            
			return false;    
		} 
		});
	
	
	$("#pass_issue").keypress(function(e)  {   
		//if the letter is not digit then display error and don't type anything    
		if (e.which != 8 && e.which != 0 &&(e.which>=97 || e.which<=122 || e.which>=65 || e.which<=90))
		{        //display error message            
			return false;    
		} 
		});
	
	$("#pass_expiry").keypress(function(e)  {   
		//if the letter is not digit then display error and don't type anything    
		if (e.which != 8 && e.which != 0 &&(e.which>=97 || e.which<=122 || e.which>=65 || e.which<=90))
		{        //display error message            
			return false;    
		} 
		});
	
	
	$("#renewal_req_date").keypress(function(e)  {   
		//if the letter is not digit then display error and don't type anything    
		if (e.which != 8 && e.which != 0 &&(e.which>=97 || e.which<=122 || e.which>=65 || e.which<=90))
		{        //display error message            
			return false;    
		} 
		});

		$("#can_date").keypress(function(e)  {   
			//if the letter is not digit then display error and don't type anything    
			if (e.which != 8 && e.which != 0 &&(e.which>=97 || e.which<=122 || e.which>=65 || e.which<=90))
			{        //display error message            
				return false;    
			} 
			});
		
		$("#dir_issue").keypress(function(e)  {   
			//if the letter is not digit then display error and don't type anything    
			if (e.which != 8 && e.which != 0 &&(e.which>=97 || e.which<=122 || e.which>=65 || e.which<=90))
			{        //display error message            
				return false;    
			} 
			});
		$("#dir_expiry").keypress(function(e)  {   
			//if the letter is not digit then display error and don't type anything    
			if (e.which != 8 && e.which != 0 &&(e.which>=97 || e.which<=122 || e.which>=65 || e.which<=90))
			{        //display error message            
				return false;    
			} 
			});
		$("#quanti").keypress(function(e)  {   
			//if the letter is not digit then display error and don't type anything    
			if (e.which != 8 && e.which != 0 &&(e.which>=97 || e.which<=122 || e.which>=65 || e.which<=90))
			{        //display error message            
				return false;    
			} 
			});
		$("#quantit").keypress(function(e)  {   
			//if the letter is not digit then display error and don't type anything    
			if (e.which != 8 && e.which != 0 &&(e.which>=97 || e.which<=122 || e.which>=65 || e.which<=90))
			{        //display error message            
				return false;    
			} 
			});
	
	$("#quantity2").keypress(function(e)  {   
		//if the letter is not digit then display error and don't type anything    
		if (e.which != 8 && e.which != 0 &&(e.which>=97 || e.which<=122 || e.which>=65 || e.which<=90))
		{        //display error message            
			return false;    
		} 
		});
	$("#dob").keypress(function(e)  {
        //if the letter is not digit then display error and don't type anything
        if (e.which != 8 && e.which != 0 &&(e.which>=97 || e.which<=122 || e.which>=65 || e.which<=90))
        {        //display error message
            return false;
        }
        });

	
	
	$("#quantity3").keypress(function(e)  {   
		//if the letter is not digit then display error and don't type anything    
		if (e.which != 8 && e.which != 0 &&(e.which>=97 || e.which<=122 || e.which>=65 || e.which<=90))
		{        //display error message            
			return false;    
		} 
		});
	
	$("#sname").keypress(function(e)  {   
		//if the letter is not digit then display error and don't type anything  
		
		if (e.which != 8 && e.which != 0  && ( e.which >=48 && e.which <= 57))
		{        //display error message            
			return false;    
		} 
		
		});
	
	$("#fname").keypress(function(e)  {   
		//if the letter is not digit then display error and don't type anything  
		
		if (e.which != 8 && e.which != 0  && ( e.which >=48 && e.which <= 57))
		{        //display error message            
			return false;    
		} 
		
		});

	$("#mname").keypress(function(e)  {   
		//if the letter is not digit then display error and don't type anything  
		
		if (e.which != 8 && e.which != 0  && ( e.which >=48 && e.which <= 57))
		{        //display error message            
			return false;    
		} 
		
		});
	

	$("#nationality").keypress(function(e)  {   
		//if the letter is not digit then display error and don't type anything  
		
		if (e.which != 8 && e.which != 0  && ( e.which >=48 && e.which <= 57))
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
	
	$(document).on("click", '.doc_delete', function(){
		////  alert("Confirm Delete");
		var checkstr =  confirm('Are you sure you want to delete this?');
		if(checkstr==true){
		
		var id = $(this).attr('id');
		//alert(id);
		$.ajax({
			type:"POST",
			url:"/visa/visa/checkavailability/delete",
			data: { doc_id: id },
			success: function(data)
			{
				console.log("delete data"+data);
				if(data)
				{
					 $('#hide_'+id).hide();
					//show(data);
				}
				
		
		
			}
	
		})
		
	}
		
	})
	
	
	
	
	
	
	
	
	
	$("#pop").on("click", function() {
		   $('#imagepreview').attr('src', $('#imageresource').attr('src')); // here asign the image to the modal when the user click the enlarge link
		   $('#imagemodal').modal('show'); // imagemodal is the id attribute assigned to the bootstrap modal, then i use the show function
		});
	
	
	
	$("#pop_doc").on("click", function() {
		   $('#imagepreview').attr('src', $('#imageresource').attr('src')); // here asign the image to the modal when the user click the enlarge link
		   $('#imagemodal_doc').modal('show'); // imagemodal is the id attribute assigned to the bootstrap modal, then i use the show function
		});
	
	
	$("#pop_p").on("click", function() {
		   $('#imagepreview').attr('src', $('#imageresource').attr('src')); // here asign the image to the modal when the user click the enlarge link
		   $('#imagemodal_p').modal('show'); // imagemodal is the id attribute assigned to the bootstrap modal, then i use the show function
		});
	
	$("#pop_v").on("click", function() {
		//alert("clicked");
		   $('#imagepreview1').attr('src', $('#imageresource').attr('src')); // here asign the image to the modal when the user click the enlarge link
		   $('#imagemodal_v').modal('show'); // imagemodal is the id attribute assigned to the bootstrap modal, then i use the show function
		});
	$("#pop_docu").on("click", function() {
		//alert("clicked2");
		   $('#imagepreview1').attr('src', $('#imageresource').attr('src')); // here asign the image to the modal when the user click the enlarge link
		   $('#imagemodal_docu').modal('show'); // imagemodal is the id attribute assigned to the bootstrap modal, then i use the show function
		});
	 $("#pop_vr").on("click", function() {
			//alert("clicked");
			   $('#imagepreview1').attr('src', $('#imageresource').attr('src')); // here asign the image to the modal when the user click the enlarge link
			   $('#imagemodal_vr').modal('show'); // imagemodal is the id attribute assigned to the bootstrap modal, then i use the show function
			});
		$("#pop_docur").on("click", function(e) {
			//alert("clicked2");
			console.log("Clicked");
			e.preventDefault();
			   //$('#imagepreview1').attr('src', $('#imageresource').attr('src')); // here asign the image to the modal when the user click the enlarge link
			   $('#imagemodal_docur').modal('show'); // imagemodal is the id attribute assigned to the bootstrap modal, then i use the show function
			});
		$("#pop_docur1").on("click", function(e) {
			//alert("clicked2");
			console.log("Clicked");
			e.preventDefault();
			   //$('#imagepreview1').attr('src', $('#imageresource').attr('src')); // here asign the image to the modal when the user click the enlarge link
			   $('#imagemodal_docur1').modal('show'); // imagemodal is the id attribute assigned to the bootstrap modal, then i use the show function
			});
	
	
	
	//pop
	/*
	$("#pop_0").on("click", function() {
		   $('#imagepreview_0').attr('src', $('#imageresource').attr('src')); // here asign the image to the modal when the user click the enlarge link
		   $('#imagemodal_doc_0').modal('show'); // imagemodal is the id attribute assigned to the bootstrap modal, then i use the show function
		});
	

	$("#popu_1").on("click", function() {
		   $('#imagepreviewu_1').attr('src', $('#imageresource').attr('src')); // here asign the image to the modal when the user click the enlarge link
		   $('#imagemodalu_1').modal('show'); // imagemodal is the id attribute assigned to the bootstrap modal, then i use the show function
		});
	
	$("#popu_2").on("click", function() {
		   $('#imagepreviewu_2').attr('src', $('#imageresource').attr('src')); // here asign the image to the modal when the user click the enlarge link
		   $('#imagemodalu_2').modal('show'); // imagemodal is the id attribute assigned to the bootstrap modal, then i use the show function
		});
	
	
	$("#popu_3").on("click", function() {
		   $('#imagepreviewu_3').attr('src', $('#imageresource').attr('src')); // here asign the image to the modal when the user click the enlarge link
		   $('#imagemodalu_3').modal('show'); // imagemodal is the id attribute assigned to the bootstrap modal, then i use the show function
		});
	
	$("#popu_4").on("click", function() {
		   $('#imagepreviewu_4').attr('src', $('#imageresource').attr('src')); // here asign the image to the modal when the user click the enlarge link
		   $('#imagemodalu_4').modal('show'); // imagemodal is the id attribute assigned to the bootstrap modal, then i use the show function
		});
	
	$("#popu_5").on("click", function() {
		   $('#imagepreviewu_5').attr('src', $('#imageresource').attr('src')); // here asign the image to the modal when the user click the enlarge link
		   $('#imagemodalu_5').modal('show'); // imagemodal is the id attribute assigned to the bootstrap modal, then i use the show function
		});*/
	
	//PREVIOUS DOCUMENTS
	

	/*$("#pop_p0").on("click", function() {
		   $('#imagepreview_0').attr('src', $('#imageresource').attr('src')); // here asign the image to the modal when the user click the enlarge link
		   $('#imagemodal_p0').modal('show'); // imagemodal is the id attribute assigned to the bootstrap modal, then i use the show function
		});
	*/
	
	
	

	$("#pop_p0").on("click", function(e) {
			e.preventDefault();
		   $('#imagepreview_0').attr('src', $('#imageresource').attr('src')); // here asign the image to the modal when the user click the enlarge link
		   $('#imagemodal_p0').modal('show'); // imagemodal is the id attribute assigned to the bootstrap modal, then i use the show function
		});
	
	

	$("#pop_p1").on("click", function() {
		   $('#imagepreview_1').attr('src', $('#imageresource').attr('src')); // here asign the image to the modal when the user click the enlarge link
		   $('#imagemodal_p1').modal('show'); // imagemodal is the id attribute assigned to the bootstrap modal, then i use the show function
		});
	
	

	$("#pop_p2").on("click", function() {
		   $('#imagepreview_2').attr('src', $('#imageresource').attr('src')); // here asign the image to the modal when the user click the enlarge link
		   $('#imagemodal_p2').modal('show'); // imagemodal is the id attribute assigned to the bootstrap modal, then i use the show function
		});
	
	

	$("#pop_p3").on("click", function() {
		   $('#imagepreview_3').attr('src', $('#imageresource').attr('src')); // here asign the image to the modal when the user click the enlarge link
		   $('#imagemodal_p3').modal('show'); // imagemodal is the id attribute assigned to the bootstrap modal, then i use the show function
		});
	
	

	$("#pop_p4").on("click", function() {
		   $('#imagepreview_4').attr('src', $('#imageresource').attr('src')); // here asign the image to the modal when the user click the enlarge link
		   $('#imagemodal_p4').modal('show'); // imagemodal is the id attribute assigned to the bootstrap modal, then i use the show function
		});
	
	

	$("#pop_p5").on("click", function() {
		   $('#imagepreview_5').attr('src', $('#imageresource').attr('src')); // here asign the image to the modal when the user click the enlarge link
		   $('#imagemodal_p5').modal('show'); // imagemodal is the id attribute assigned to the bootstrap modal, then i use the show function
		});
	
	$("#pop_p6").on("click", function() {
		   $('#imagepreview_6').attr('src', $('#imageresource').attr('src')); // here asign the image to the modal when the user click the enlarge link
		   $('#imagemodal_p6').modal('show'); // imagemodal is the id attribute assigned to the bootstrap modal, then i use the show function
		});
	
	
	$("#pop_p7").on("click", function() {
		   $('#imagepreview_7').attr('src', $('#imageresource').attr('src')); // here asign the image to the modal when the user click the enlarge link
		   $('#imagemodal_p7').modal('show'); // imagemodal is the id attribute assigned to the bootstrap modal, then i use the show function
		});
	
	
	$("#pop_p8").on("click", function() {
		   $('#imagepreview_8').attr('src', $('#imageresource').attr('src')); // here asign the image to the modal when the user click the enlarge link
		   $('#imagemodal_p8').modal('show'); // imagemodal is the id attribute assigned to the bootstrap modal, then i use the show function
		});
	
	
	
/*	$("#pop_0").on("click", function() {
		   $('#imagepreview_0').attr('src', $('#imageresource').attr('src')); // here asign the image to the modal when the user click the enlarge link
		   $('#imagemodal_0').modal('show'); // imagemodal is the id attribute assigned to the bootstrap modal, then i use the show function
		});
	*/
	
	

	$("#pop_r0").on("click", function(e) {
		//alert("renewal");
			e.preventDefault();
		   $('#imagepreview_0').attr('src', $('#imageresource').attr('src')); // here asign the image to the modal when the user click the enlarge link
		   $('#imagemodal_r0').modal('show'); // imagemodal is the id attribute assigned to the bootstrap modal, then i use the show function
		});
	
	$("#pop_r1").on("click", function(e) {
		//alert("renewal");
			e.preventDefault();
		   $('#imagepreview_1').attr('src', $('#imageresource').attr('src')); // here asign the image to the modal when the user click the enlarge link
		   $('#imagemodal_r1').modal('show'); // imagemodal is the id attribute assigned to the bootstrap modal, then i use the show function
		});
	
	$("#pop_r2").on("click", function(e) {
		//alert("renewal");
			e.preventDefault();
		   $('#imagepreview_2').attr('src', $('#imageresource').attr('src')); // here asign the image to the modal when the user click the enlarge link
		   $('#imagemodal_r2').modal('show'); // imagemodal is the id attribute assigned to the bootstrap modal, then i use the show function
		});
	
	
	
	$("#pop_0").on("click", function(e) {
		
			e.preventDefault();
		   $('#imagepreview_0').attr('src', $('#imageresource').attr('src')); // here asign the image to the modal when the user click the enlarge link
		   $('#imagemodal_0').modal('show'); // imagemodal is the id attribute assigned to the bootstrap modal, then i use the show function
		});
	
	
	$("#pop_1").on("click", function() {
		//	alert("called");
		   $('#imagepreview_1').attr('src', $('#imageresource').attr('src')); // here asign the image to the modal when the user click the enlarge link
		   $('#imagemodal_1').modal('show'); // imagemodal is the id attribute assigned to the bootstrap modal, then i use the show function
		});
	
	
	$("#pop_2").on("click", function() {
		   $('#imagepreview_2').attr('src', $('#imageresource').attr('src')); // here asign the image to the modal when the user click the enlarge link
		   $('#imagemodal_2').modal('show'); // imagemodal is the id attribute assigned to the bootstrap modal, then i use the show function
		});
	
	
	$("#pop_3").on("click", function() {
		   $('#imagepreview_3').attr('src', $('#imageresource').attr('src')); // here asign the image to the modal when the user click the enlarge link
		   $('#imagemodal_3').modal('show'); // imagemodal is the id attribute assigned to the bootstrap modal, then i use the show function
		});
	
	
	$("#pop_4").on("click", function() {
		   $('#imagepreview_4').attr('src', $('#imageresource').attr('src')); // here asign the image to the modal when the user click the enlarge link
		   $('#imagemodal_4').modal('show'); // imagemodal is the id attribute assigned to the bootstrap modal, then i use the show function
		});
	
	
	$("#pop_5").on("click", function() {
		   $('#imagepreview_5').attr('src', $('#imageresource').attr('src')); // here asign the image to the modal when the user click the enlarge link
		   $('#imagemodal_5').modal('show'); // imagemodal is the id attribute assigned to the bootstrap modal, then i use the show function
		});
	
	$("#pop_6").on("click", function() {
		   $('#imagepreview_6').attr('src', $('#imageresource').attr('src')); // here asign the image to the modal when the user click the enlarge link
		   $('#imagemodal_6').modal('show'); // imagemodal is the id attribute assigned to the bootstrap modal, then i use the show function
		});
	

	$("#pop_7").on("click", function() {
		   $('#imagepreview_7').attr('src', $('#imageresource').attr('src')); // here asign the image to the modal when the user click the enlarge link
		   $('#imagemodal_7').modal('show'); // imagemodal is the id attribute assigned to the bootstrap modal, then i use the show function
		});
	
	
	$("#pop_8").on("click", function() {
		   $('#imagepreview_8').attr('src', $('#imageresource').attr('src')); // here asign the image to the modal when the user click the enlarge link
		   $('#imagemodal_8').modal('show'); // imagemodal is the id attribute assigned to the bootstrap modal, then i use the show function
		});	
	
	$("#pop_rec").on("click", function() {
		   $('#imagepreview').attr('src', $('#imageresource').attr('src')); // here asign the image to the modal when the user click the enlarge link
		   $('#imagemodal').modal('show'); // imagemodal is the id attribute assigned to the bootstrap modal, then i use the show function
		});	
	
	

	
	
	//invoice popoup
	$("#pop_modal").on("click", function() {
		   $('#mm').attr('src', $('#imageresource').attr('src')); // here asign the image to the modal when the user click the enlarge link
		   $('#myModal123').modal('show'); // imagemodal is the id attribute assigned to the bootstrap modal, then i use the show function
		});
	
	
	//file upload --ARUN
	$("#fileButtonaa").on("click", function() {
		 //  $('#imagepreview').attr('src', $('#imageresource').attr('src')); // here asign the image to the modal when the user click the enlarge link
		   $('#imagemodal_Upload').modal('show'); // imagemodal is the id attribute assigned to the bootstrap modal, then i use the show function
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
	/*$('#eligible_fee_waiver').on('change', function() {
	    //alert( $(this).find(":selected").val() );
		var value = $(this).find(":selected").val();
		if(value == 1){
			$("#invoice").val("0").prop('readonly', true);
		}else{
			$("#invoice").val("").prop('readonly', false);
		}
	});*/

	
	/**
	 * Auto populate Issued Date and Expiry date
	 */
	
	
	
	
	
	//$("#date-arrival").datepicker('setDate', new Date());
	$("#date-visa-issued").datepicker('setDate', new Date());
	
	$("#cancel_date").datepicker('setDate', new Date());
	
	
	//var duration = $("#duratn1").find(":selected").val();
	var duration = $("#du").val();
	if(duration !=null)
		{
		var res = duration.split(" ");
		var visa_dur = res[0];
		}
	
	var d = new Date();
	
	//var dat='<input type="text" value="' + d+'" path="visainfo.issued_date" />';
	console.log(d);
	//$("#date_issue").append(dat);
	
	
	var expiry_date = d.setMonth( d.getMonth( ) + parseInt(visa_dur) );
	
	var newdate = new Date(expiry_date);
	newdate.setDate(newdate.getDate() - 1)
	var nd = new Date(newdate);
	console.log("subtracted date is"+nd);
	console.log(new Date(nd));
	$("#visa-exp-date").datepicker('setDate', new Date(nd));
	
	if($("#arr_date").val()=='')
		{
		//alert("null value");
		$("#dep-exp-date").datepicker('setDate', new Date(nd));
		}
	
	
	//$("#visa-exp-date").datepicker('setDate', new Date(expiry_date));
	
	//var duration = $("duratn1").find(":selected").val();
    //var result1 = new Date().addMonths(1);
    //alert(result1);

	
	//var div1 = $("#date-visa-issued").val();


	$("#issue").click(function(){
		console.log("Clicked");
		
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
	
	//To Prepare Visa Letter from Template
	
	$(".final_issue_button").click(function(){
		//alert("template");
		var id = $(this).attr('id');
		var issued=$("#date-visa-issued").val();
		var expiry;
		console.log("ISSUED DATE:"+issued);
		var expiry1=$("#visa-exp-date").val();
		//alert(expiry1);
		console.log("EXPIRY DATE:"+expiry1);
		
		var expiry2=$("#dep-exp-date").val();
		//alert("arrivalexpiry"+expiry2);
		var expiry3=$("#visa-expiry-date").val();
		//alert("new expiry date:"+expiry3);
		console.log("new expiry date:"+expiry3);
		if(expiry2==''){
			//alert("inside expiry2 null:");
			expiry=expiry1;
			//alert("expiry value of 1:"+expiry);
		}
		else if(expiry1==''){
			//alert("inside expiry1  null"+expiry2);
			expiry=expiry2;
			//alert("expiry value of 2:"+expiry);
		}
		else
			{
			//alert("inside else"+expiry3);
			expiry=expiry3;
			//alert("assigned value of 3:"+expiry);
			}
		var visa_number=$("#visa_number_id").val();
		console.log("value of visa  number:"+visa_number);
		var splitted_id = id.split("_");
		var sponsor=$("#client-dept-sponsr").val();
		//alert(sponsor);
		if(sponsor=='Other'){
			sponsor=$("#sponsor_other").val();
			//alert("inside"+sponsor);
		}
		
		//alert("spilted"+splitted_id);
		console.log("splitted"+splitted_id[1]);
		$.ajax({
        	type: "post",
      		  url: "/visa/visa/getvisaLetter",
      		  cache: false,    
      		 /* data:'app_id=' + splitted_id[1],*/
      		data:{app_id : splitted_id[1], visa_no :visa_number, issued_date : issued , expiry_date :expiry,sponsor:sponsor},
          success: function( data ) {
        	  $('.print_class_issue').attr('disabled','disabled');
        	  $('.email_class_issue').attr('disabled','disabled');
        	  $(".visa_letter_append").html("").append(data);
        	  console.log(data);
          }
        });
	})
	
	
	$("#submit_visaLetter_pop_renewal").click(function(event){
		event.preventDefault();
		var renewed_date=$("#date-visa-issued").val();
		console.log("ISSUED DATE:"+renewed_date);
		var expiry=$("#visa-exp-date").val();
		console.log("EXPIRY DATE:"+expiry);
		var sponsor=$("#client-dept-sponsr").val();
		var visa_number = $("#visa_number_id").val();
		//alert(visa_number);
		//alert(sponsor);
		var generatedTemplate = $(".visa_letter_append").html();
		var id = $(this).attr('data-id');
		$.ajax({
        	type: "post",
      		  url: "/visa/visa/issueRenewalAjax",
      		  cache: false,    
      		  data:{app_id : id,issued_date : renewed_date ,sponsor:sponsor, visa_number:visa_number,generatedTemplate:generatedTemplate},
          success: function( data ) {
        	  
        	  console.log(data.status_code);
        	  console.log(data.status_message);
        	  console.log(data.updated);
        	  if(parseInt(data.status_code) == 0){
        		  swal({
        			  title: "Visa Number Exists",
        			  text: "Please Re-Generate Visa",
        			  type: "warning",
        			  //showCancelButton: true,
        			  confirmButtonClass: "btn-danger",
        			  confirmButtonText: "Re-Generate",
        			  closeOnConfirm: false
        			},
        			function(){
        				location.reload();
        			});
        	  }
        	  
        	  if(parseInt(data.status_code) == 1){
        		  $('.print_class_renew').removeAttr('disabled');
            	  $('.email_class_renew').removeAttr('disabled');
            	  $("#submit_visaLetter_pop_renewal").attr('disabled','disabled');
        	  }
        	  console.log(data);
          }
        });
	})
	
	$("#submit_visaLetter_pop").click(function(event){
		event.preventDefault();
		var id = $(this).attr('data-id');
		var issued=$("#date-visa-issued").val();
		var expiry1=$("#visa-exp-date").val();
		var expiry2=$("#dep-exp-date").val();
		var expiry3=$("#visa-expiry-date").val();
		if(expiry2==''){
			expiry=expiry1;
		}else if(expiry1==''){
			expiry=expiry2;
		}
		else
			{
			expiry=expiry3;
			}
		var visa_number=$("#visa_number_id").val();
		//var visa_number = "NRU-BEV-GOV-17-0013";
		var sponsor=$("#client-dept-sponsr").val();
		var generatedTemplate = $(".visa_letter_append").html();
		console.log(generatedTemplate);
		event.preventDefault();
		$.ajax({
        	type: "post",
      		  url: "/visa/visa/issueAjax",
      		  cache: false,    
      		 /* data:'app_id=' + splitted_id[1],*/
      		data:{app_id : id, visa_no :visa_number, issued_date : issued , expiry_date :expiry,sponsor:sponsor,generatedTemplate:generatedTemplate},
          success: function( data ) {
        	  console.log(data.status_code);
        	  console.log(data.status_message);
        	  console.log(data.updated);
        	  if(parseInt(data.status_code) == 0){
        		  swal({
        			  title: "Visa Number Exists",
        			  text: "Please Re-Generate Visa",
        			  type: "warning",
        			  //showCancelButton: true,
        			  confirmButtonClass: "btn-danger",
        			  confirmButtonText: "Re-Generate",
        			  closeOnConfirm: false
        			},
        			function(){
        				location.reload();
        			});
        	  }
        	 // $(".visa_letter_append").html("").append(data);
        	  if(parseInt(data.status_code) == 1){
        		  $('#submit_visaLetter_pop').attr('disabled','disabled');
        		  $('.print_class_issue').removeAttr('disabled');
            	  $('.email_class_issue').removeAttr('disabled');
        	  }
        	  
        	  console.log(data);
          }
        });
		
	})
	
	//To Prepare Invoice from Template
	$(".show_invoice_template").click(function(e){
		e.preventDefault();
		var in_type = "old";
		var id = $(this).attr('id');
		//alert(id);
		var splitted_id = id.split("_");
		//alert(splitted_id[0]);
		if(splitted_id[0] == "new"){
			in_type = "new";
		}
				$.ajax({
					type: "post",
					url: "/visa/visa/getInvoicetemplate",
					cache: false,    
					data:{app_id: splitted_id[1],in_type:in_type},
          success: function( data ) {
        	  $(".invoice_template_append").html("").append(data);
        	  $('.inv_print_pop').attr('disabled','disabled');
        	  $('#inv_email').attr('disabled','disabled');
        	  console.log(data);
          }
        });
		
	})
	
	
	$(".show_revevedence_invoice_template").click(function(e){
		//alert("rev");
		e.preventDefault();
		var id = $(this).attr('id');
		//alert(id);
		var splitted_id = id.split("_");
		//alert(splitted_id);
		//console.log("splitted"+splitted_id[1]);
		$.ajax({
        	type: "post",
      		  url: "/visa/visa/getReevidenceInvoicetemplate",
      		  cache: false,    
      		  data:'app_id=' + splitted_id[1],
          success: function( data ) {
        	  $(".invoice_template_append").html("").append(data);
        	  console.log(data);
        	  $(".inv_print_pop").attr('disabled','disabled');
        	  $("#rev_email").attr('disabled','disabled');
          }
        });
		
	});
	
	
	//show_invoice_template
	
	$(".final_renew_button").click(function(){
		var renewed_date=$("#date-visa-issued").val();
		console.log("ISSUED DATE:"+renewed_date);
		var expiry=$("#visa-exp-date").val();
		console.log("EXPIRY DATE:"+expiry);
		var sponsor=$("#client-dept-sponsr").val();
		var visa_num=$("#visa_number_id").val();
		//alert(visa_num);
		var id = $(this).attr('id');
		var splitted_id = id.split("_");
		console.log("splitted"+splitted_id[1]);
		$.ajax({
        	type: "post",
      		  url: "/visa/visa/getRenewalvisaLetter",
      		  cache: false,    
      		  data:{app_id : splitted_id[1],issued_date : renewed_date , expiry_date :expiry,sponsor:sponsor,visa_num:visa_num},
          success: function( data ) {
        	  $('.print_class_renew').attr('disabled','disabled');
        	  $('.email_class_renew').attr('disabled','disabled');
        	  $(".visa_letter_append").html("").append(data);
        	  console.log(data);
          }
        });
	})
	
	
	
	$(".show_invoice_template_renewal").click(function(e){
		e.preventDefault();
		//alert("called");
		var id = $(this).attr('id');
		//alert(id);
		var splitted_id = id.split("_");
		//alert(splitted_id);
		//console.log("splitted"+splitted_id[1]);
		$.ajax({
        	type: "post",
      		  url: "/visa/renewal/getInvoicetemplate",
      		  cache: false,    
      		  data:'app_id=' + splitted_id[1],
          success: function( data ) {
        	  $(".invoice_template_append").html("").append(data);
        	  $('.inv_rev_print').attr('disabled','disabled');
        	  $('.inv_rev_email').attr('disabled','disabled');
        	  console.log(data);
          }
        });
		
	})
	//show_invoice_template
	
	
/*
    $("#duratn1").dblclick(function(){
      
        $("#duratn2").css({display:"block"});
        $("#duratn1").css({display:"none"});
        $("#duratn2").focus();
    });
     $("#duratn2").dblclick(function(){
      
        $("#duratn1").css({display:"block"});
         $("#duratn2").css({display:"none"});
    });*/
     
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
    return name.match(/mp4$/i)
};


    
var isPng = function(name) {
    return name.match(/mp3$/i)
    
};


    
$(document).ready(function() {
	
	 $("#doc").hide();
	 $("#other").show();
	
	//console.log("ready");
    var file = $('[name="file"]');
    var imgContainer = $('#imgContainer');
    
    
   // alert(file);
    $('#btnUpload').on('click', function(e) {
    	
    	
   	
    	var filename = $("#upload-pay-receipt").val();
        data = new FormData();
        data.append( 'file', $( '#upload-pay-receipt' )[0].files[0] );
        
        //console.log(new FormData(document.getElementById("fileForm")));
        var res=isJpg(filename);
        console.log("result"+res);
    /*  if (!(isJpg(filename) || isPng(filename))) {
            alert('Incorrect file format...');
            return;
        }*/
        
        
        if ((/\.(gif|mp4|mp3|flv|avi|wmv|mov|movie)$/i).test(filename)) {      
        	//alert('Invalid file format'); 
        	swal("Invalid file format!")
        	e.preventDefault();
        	return true;                    
        	}
        
        $.ajax({
            url: '/visa/echofile',                            
            type: "POST",
            data:data,
            enctype: 'multipart/form-data',
            processData: false,
            contentType: false
          }).done(function(data) {
        	  
        	  console.log("FILE NAME:"+data.filename);
        	  if(!data){
        	  swal("", "File upload failed...", "error");
        		  }
        	  else
        		{
        		  
        		  console.log("inside"+data.filename);
              imgContainer.html('');
              var file=data.filename;
              var split=file.split(".");
              var extension=split[1];
              console.log("extension"+extension);
               if(extension=='doc'|| extension=='docx')
            	   {
            	   $("#other").hide();
            	   $("#doc").show();
            	   }
             
               else{
            	    $("#other").show();
                    $("#doc").hide();

                    }
             var file='<input type="text" value="' +data.filename +'" path="paymentinfo.receipt"  />';
             imgContainer.append(file);   
            
              $("#uploadReceipt").val(data.filename);
              $("#uploadReceipts").val(data.filename);
              
              console.log("inside1"+data.filename);
               var pdfObj = document.getElementById('imagepreview1');
             
              var src = "/visa/resources/images/"+data.filename;
              console.log("url"+src);
              $("#imagepreview1").attr('data', src); 
              $("#imagepreview").attr('src', src); 
              var a = document.getElementById('hh');
              var aa = document.getElementById('hhh');
              console.log("value of hhh:"+aa);
              var aaa = document.getElementById('hhhh');
              console.log("linkof"+a);
              a.href = "/visa/resources/images/"+data.filename;
              aa.href = "/visa/resources/images/"+data.filename;
              aaa.href = "/visa/resources/images/"+data.filename;
              
              console.log("appended link"+a.href);

              
              swal("", "Succesfully uploaded File...", "success");
              
        		}
             // alert('Succesfully uploaded File...');
          }).fail(function(jqXHR, textStatus) {
              //alert(jqXHR.responseText);
              
        	  swal("","File upload failed ...", "error");
        	 //alert('File upload failed ...');
          });
        
    });
   
    
    $('#btnClear').on('click', function() {
        imgContainer.html('');
        
        file.val('');
        swal("Cancelled!")
   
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
    	
    	
   	 $("#docr").hide();
   	 $("#otherr").show();
   	
       var file = $('[name="file"]');
       var imgContainer = $('#imgContainer');
       
       
      // alert(file);
       $('#btnUploadr').on('click', function(e) {
    	   
       	var filename = $("#upload-pay-receiptr").val();
           data = new FormData();
           data.append( 'file', $( '#upload-pay-receiptr' )[0].files[0] );
         
           
           if ((/\.(gif|mp4|mp3|flv|avi|wmv|mov|movie)$/i).test(filename)) {      
           	//alert('Invalid file format');   
           	swal("Invalid file format!")
           	e.preventDefault();
           	return true;                    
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
           	  
           	  if(!data){
               	  //alert("NULL");
               	  swal("", "File upload failed...", "error");
               		  }
           	  
           	  else{
           		  
                 imgContainer.html('');
                 
                 var file=data.filename;
                 var split=file.split(".");
                 var extension=split[1];
                 console.log("extension"+extension);
                  if(extension=='doc'|| extension=='docx')
               	   {
               	   $("#otherr").hide();
               	   $("#docr").show();
               	   }
                
                  else{
               	    $("#otherr").show();
                       $("#docr").hide();

                       }
                 
                 
                 var img = '<img src="data:' + data.contenttype + ';base64,'
                 + data.base64 + '"/>';
                var file='<input type="text" value="' +data.filename +'" path="paymentinfo.receipt"  />';
               imgContainer.append(file);        
                 $("#uploadReceiptr").val(data.filename);
                 //imagepreview
                 var src = "/visa/resources/images/"+data.filename;
                 $("#imagepreviewr").attr('src', src);  
                 
                 $("#imagepreview1").attr('data', src); 
               
                 var a = document.getElementById('hh');
                 var aa = document.getElementById('hhh');
                 var aaa = document.getElementById('hhhh');
                 console.log("linkof"+a);
                 a.href = "/visa/resources/images/"+data.filename;
                 aa.href = "/visa/resources/images/"+data.filename;
                 aaa.href = "/visa/resources/images/"+data.filename;
                 
                 console.log("appended link"+a.href);

                 //alert('Succesfully uploaded File...');
                 swal("", "Succesfully uploaded File...", "success");
                 
                 
           	  }
             }).fail(function(jqXHR, textStatus) {
                 //alert(jqXHR.responseText);
                 //alert('File upload failed ...');
           	  
           	  swal("","File upload failed ...", "error");
             });
            
       });
         
      
       $('#btnClearr').on('click', function() {
           imgContainer.html('');
           
           file.val('');
           swal("Cancelled!")
      
   });
        
    });
    
  
    
    
	/*});*/



jQuery(document).ready(function($){
	console.log("Ready");
	
	//Autocomplete Country List
	$( "#nationality").autocomplete({
		
	      source: function( request, response ) {
	    	  console.log(request);
	    	 console.log(request.term);
	        $.ajax({
	        	type: "post",
	      		  url: "/visa/getCountrylist",
	      		  cache: false,    
	      		  data:'search_val=' + request.term,
	          success: function( data ) {
	        	  console.log("emty");
	        	  console.log(data);
	            response( data );
	          }
	        });
	      },
	      select: function (event, ui) {
	    	  $.ajax({
		        	type: "post",
		      		  url: "/visa/getCountryCode",
		      		  cache: false,    
		      		  data:'search_val=' + ui.item.label,
		          success: function( data ) {
		        	  console.log("emty");
		        	  console.log(data);
		            $("#nationality_code").val(data.country_code);
		          }
		        });
	      },
	     
	    });
	
	$( "#nationality" ).keyup(function(){
		if (!$(this).val()) {
			$('input#nationality_code').val('');
		}
	});
//Departure date hiding
	
	$( "#quantity2" ).keyup(function(){
		if (!$(this).val()) {
			$('input#quantity3').val('');
		}
	});
//Arrival date hiding
	
	$( "#quantity3" ).keyup(function(){
		if (!$(this).val()) {
			$('input#quantity2').val('');
		}
	});
	
	$( "#nationality" ).change(function(){
		if (!$(this).val()) {
			$('input#nationality_code').val('');
		}
		if($(this).val().length > 0){
			var value = $(this).val()
			$.ajax({
	        	type: "post",
	      		  url: "/visa/getCountryCode",
	      		  cache: false,    
	      		  data:'search_val=' + value,
	          success: function( data ) {
	        	  console.log("emty");
	        	  console.log(data);
	            $("#nationality_code").val(data.country_code);
	          }
	        });
			
		}
	
	})

});


/*check_eligibility_preivious_history*/
	//alert("READY");
jQuery(document).ready(function($){
	console.log("Ready");


	$("#view-hist").one("click",function(){
		var no=$("#passportno").val();
		console.log("yes");
		console.log(no);
		$.ajax({
			type:"POST",
			url:"/visa/visa/checkavailability/viewhist",
			data: { passport_num: no },
			success: function(data){
			
				console.log(data);
				if(data.length > 0)
				{
					
					show(data);
				}
				else{
					
					 $('#results').append("<tr><td style='text-align:center;color:red;' colspan='10'>No Records Found</td></tr>");
					/* $('#results').append("<tr><td>No Records Found</td></tr>");*/
					
					//alert("No Record found");
				}
			}
		})	
	})
});
function show(data)
{
	
	console.log("inside show data");
	 for ( var i = 0, len=data.length; i < len; ++i) {
	
         var user = data[i];
          
          /*var renewed=user.is_renewed;
          if(renewed == 0)
        	  {
        	  var active="Active";
        	  }
          else{
        	  var active="Inactive";
          }
          var expired=user.is_expired;
          if(expired == 0)
        	  {
        	  var active="Active";
        	  }
          else{
        	  var active="Inactive";
          }*/
         var renewed=user.is_renewed;
         var expired=user.is_expired;
         var cancelled=user.is_cancelled;
         if(renewed==1 || expired==1 || cancelled == 1 || user.status == "Rejected" || user.status == "cancelled")
         {
        	 var active="Inactive";
        	 }
         else{
        	 var active="Active";
        	 }
         
         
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
         else if (user.visa_type==5)
        	 var type="Other";
        else 
        	 var type=user.visa_type;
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
         
        /* var exp_date=user.expiry_date;
        // alert(exp_date);
         var expiry_date = moment(new Date(exp_date)).format('DD-MMM-YYYY');
     
         console.log("expiry date in renewal:"+expiry_date);*/
         var exp_date=user.expiry_date;
         if(exp_date == "" || exp_date == null ){
        	 var expiry_date="None";}
         else 
         {
        	 var expiry_date = moment(new Date(exp_date)).format('DD-MMM-YYYY');
        	 }
         
         
         var duration=user.duration;
         //alert(duration);
        var durtype=user.duration_type;
       // alert(durtype);
        if(durtype==2){
            $('#results').append("<tr><td>"+visa+"</td><td>"+user.passport_num+"</td><td>"+ user.first_name+"</td><td>"+user.nationality+"</td><td>"+user.gender+"</td><td>"+duration+ " Days</td><td>"+type+"</td><td>"+expiry_date+"</td><td>"+status+"</td><td>"+active+"</td></tr>");

        }
        else
        	{
        	
        	
         if(user.duration==1)
        	 {
        	 
                 $('#results').append("<tr><td>"+visa+"</td><td>"+user.passport_num+"</td><td>"+ user.first_name+"</td><td>"+user.nationality+"</td><td>"+user.gender+"</td><td>"+duration+ " Month</td><td>"+type+"</td><td>"+expiry_date+"</td><td>"+status+"</td><td>"+active+"</td></tr>");
        	 }
         else if(user.duration == null)
    	 {
         $('#results').append("<tr><td>"+visa+"</td><td>"+user.passport_num+"</td><td>"+ user.first_name+"</td><td>"+user.nationality+"</td><td>"+user.gender+"</td><td>Nil(direct entry)</td><td>"+type+"</td><td>"+expiry_date+"</td><td>"+status+"</td><td>"+active+"</td></tr>");

    	 
    	 }
         else 
        	 {
             $('#results').append("<tr><td>"+visa+"</td><td>"+user.passport_num+"</td><td>"+ user.first_name+"</td><td>"+user.nationality+"</td><td>"+user.gender+"</td><td>"+duration+" Months</td><td>"+type+"</td><td>"+expiry_date+"</td><td>"+status+"</td><td>"+active+"</td></tr>");

        	 
        	 }}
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
				if(data.length > 0)
				{
					
					showp(data);
				}else{
					//$("#demo1").show();
					 $('#results_preview').append("<tr><td style='text-align:center;color:red;' colspan='10'>No Records Found</td></tr>");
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
         
         /*var renewed=user.is_renewed;
         if(renewed == 0 )
       	  {
       	  var active="Active";
       	  }
         else{
       	  var active="Inactive";
         }
         var expired=user.is_expired;
         if(expired == 0)
       	  {
       	  var active="Active";
       	  }
         else{
       	  var active="Inactive";
         }*/
         
         var renewed=user.is_renewed;
         var expired=user.is_expired;
         var cancelled=user.is_cancelled;
         if(renewed==1 || expired==1 || cancelled == 1 || user.status == "Rejected" || user.status == "cancelled")
         {
        	 var active="Inactive";
        	 }
         else
         {
        	 var active="Active";
        	 }
         
         
         var visa=user.visa_number;
         if(user.visa_number==null)
        	 var visa="None";
         else
        	 var visa=user.visa_number;
         
         var type=user.visa_type;
        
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
         else 
        	 var type=user.visa_type;
         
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
         
         /*var exp_date=user.expiry_date;
         var expiry_date = moment(new Date(exp_date)).format('DD-MMM-YYYY');
     
         console.log("expiry date in renewal:"+expiry_date);*/
         
         var exp_date=user.expiry_date;
         if(exp_date == "" || exp_date == null )
         {
        	 var expiry_date="None";
        	 }
         else {
        	 var expiry_date = moment(new Date(exp_date)).format('DD-MMM-YYYY');
        	 }
         
         
         var duration=user.duration;
         if(user.duration==1)
        	 {
        	 $('#results_preview').append("<tr><td>"+visa +"</td><td>"+user.passport_num+"</td><td>"+ user.first_name+"</td><td>"+user.nationality+"</td><td>"+user.gender+"</td><td>"+duration+ " Month </td><td>"+type+"</td><td>"+expiry_date+"</td><td>"+status+"</td><td>"+active+"</td></tr>");
             }
         else if(user.duration == null)
    	 {
         $('#results_preview').append("<tr><td>"+visa +"</td><td>"+user.passport_num+"</td><td>"+ user.first_name+"</td><td>"+user.nationality+"</td><td>"+user.gender+"</td><td>Nil(direct entry)</td><td>"+type+"</td><td>"+expiry_date+"</td><td>"+status+"</td><td>"+active+"</td></tr>");

    	 
    	 }
         else
        	 {
        	 
             $('#results_preview').append("<tr><td>"+visa +"</td><td>"+user.passport_num+"</td><td>"+ user.first_name+"</td><td>"+user.nationality+"</td><td>"+user.gender+"</td><td>"+duration+ " Months </td><td>"+type+"</td><td>"+expiry_date+"</td><td>"+status+"</td><td>"+active+"</td></tr>");

        	 }
         
	 }       
	
	
}
	
/*check_eligibility_passport_details*/

jQuery(document).ready(function($){
	console.log("Ready passport");
	
	$("#pass-details").one("click",function(){
		//alert("READY");
		var prepassid=$("#revidd").val();
		var revid=$("#revid").val();
		console.log("revid in console"+revid);
		var id=$("#aid").val();
		console.log("id in pass check:"+id);
		var no=$("#passportno").val();
		//var no=$("#passportno_old").val();

		console.log(no);
		$.ajax({
			type:"POST",
			url:"/visa/visa/checkavailability/passdetails",
			data: { passport_num: no,rev_id:prepassid },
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
         
       // alert(user.country_name);
         $('#results1').append("<tr><td>"+user.passport_num+"</td><td>"+user.country_name+"</td><td>"+ user.sur_name+"</td><td>"+ user.first_name+"</td></tr>");
 }
	}

/*old pass details*/

jQuery(document).ready(function($){
	console.log("Ready");
	//alert("READY");
	$("#opass-details").one("click",function(){
		
		var revid=$("#revid").val();
		console.log("revid in console"+revid);
		var id=$("#aid").val();
		console.log("id in pass check:"+id);
		var no=$("#passportno").val();
		console.log(no);
		$.ajax({
			type:"POST",
			url:"/visa/visa/checkavailability/passdetailso",
			data: {rev_id:revid },
			success: function(data)
			{
				
				console.log(data);
				show1(data);
			}
		
		})
	
	})
});
function show2(data)
{
	 for ( var i = 0, len = data.length; i < len; ++i) {
         var user = data[i];
         
         
         $('#results2').append("<tr><td>"+user.passport_num+"</td><td>"+ user.nationality+"</td><td>Texas</td><td>30-jan-2010</td><td>30-jan-2020</td><td>Diplomatic</td></tr>");
 }
	}



/*check_eligibility_passport_details_preview*/
jQuery(document).ready(function($){
	console.log("Ready");
/**/
	//alert("READY");
	
		
		var no=$("#passportno").val();
		console.log(no);
		var revid=$("#revid").val();
		console.log("revid in preview"+revid);
		$.ajax({
			type:"POST",
			url:"/visa/visa/checkavailability/passdetails/preview",
			data: { passport_num: no,rev_id:revid  },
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
         
        
         
         $('#results1_preview').append("<tr><td>"+user.passport_num+"</td><td>"+user.country_name+"</td><td>"+ user.sur_name+"</td><td>"+ user.first_name+"</td></tr>");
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
				if(data.length > 0)
				{
					
					showrh(data);
				}else{
					
					 $('#renewal_his').append("<tr><td style='text-align:center;color:red;' colspan='10'>No Records Found</td></tr>");
					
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
         
         var renewed=user.is_renewed;
         var expired=user.is_expired;
         var cancelled=user.is_cancelled;
         if(renewed==1 || expired==1 || cancelled == 1){
         	
         	var active="Inactive";
         }
         else{
         	
         	var active="Active";
             }
         
         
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
        else 
       	 var type=user.visa_type;
        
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
        if(user.status=="issued")
        var status="Issued";
        var duration=user.duration;
        var exp_date=user.expiry_date;
        var expiry_date = moment(new Date(exp_date)).format('DD-MMM-YYYY');
    
        console.log("expiry date in renewal:"+expiry_date);
       // alert(expiry_date);
        
        if(user.duration==1)
      {
         $('#renewal_his').append("<tr><td>"+visa+"</td><td>"+user.passport_num+"</td><td>"+user.first_name+"</td><td>"+ user.nationality+"</td><td>"+user.gender+"</td><td>"+duration+" Month</td><td>"+type+"</td><td>"+expiry_date+"</td><td>"+status+"</td><td>"+active+"</td></tr>");
	  }
        
        if(user.duration >12)
        	{
        	var yr=user.duration/12;
        	console.log("YEAR VALUE:"+yr);
        	
            $('#renewal_his').append("<tr><td>"+visa+"</td><td>"+user.passport_num+"</td><td>"+user.first_name+"</td><td>"+ user.nationality+"</td><td>"+user.gender+"</td><td>"+yr+" Years</td><td>"+type+"</td><td>"+expiry_date+"</td><td>"+status+"</td><td>"+active+"</td></tr>");

        	}
        if(user.duration>1 && user.duration<=12)
        	{
            $('#renewal_his').append("<tr><td>"+visa+"</td><td>"+user.passport_num+"</td><td>"+user.first_name+"</td><td>"+ user.nationality+"</td><td>"+user.gender+"</td><td>"+duration+" Months</td><td>"+type+"</td><td>"+expiry_date+"</td><td>"+status+"</td><td>"+active+"</td></tr>");

        	}
        if(user.duration== null)
        	{
            $('#renewal_his').append("<tr><td>"+visa+"</td><td>"+user.passport_num+"</td><td>"+user.first_name+"</td><td>"+ user.nationality+"</td><td>"+user.gender+"</td><td>Nil(direct entry)</td><td>"+type+"</td><td>"+expiry_date+"</td><td>"+status+"</td><td>"+active+"</td></tr>");

        	}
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
				if(data.length > 0)
				{
					
					showrhp(data);
				}else{
					//$("#demo1").show();
					 $('#renewal_history_preview').append("<tr><td style='text-align:center;color:red;' colspan='10'>No Records Found</td></tr>");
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
         
         var expired=user.is_expired;
         var renewed=user.is_renewed;
         var cancelled=user.is_cancelled;
         if(renewed==1 || expired==1 || cancelled == 1){
         
        	//alert("f");
        	var active="Inactive";
        }
        else{
        	//alert("s");
        	var active="Active";

        	
        }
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
         else 
        	 var type=user.visa_type;
         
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
         if(user.status=="issued")var status="Issued";
         
         var exp_date=user.expiry_date;
         var expiry_date = moment(new Date(exp_date)).format('DD-MMM-YYYY');
         var duration=user.duration;
         if(user.duration==1)
        {
         $('#renewal_history_preview').append("<tr><td>"+visa+"</td><td>"+user.passport_num+"</td><td>"+user.first_name+"</td><td>"+ user.nationality+"</td><td>"+user.gender+"</td><td>"+duration+" Month</td><td>"+type+"</td><td>"+expiry_date+"</td><td>"+status+"</td><td>"+active+"</td></tr>");
	 }
         if(user.duration >12)
     	{
     	var yr=user.duration/12;
     	console.log("YEAR VALUE:"+yr);
     	
         $('#renewal_history_preview').append("<tr><td>"+visa+"</td><td>"+user.passport_num+"</td><td>"+user.first_name+"</td><td>"+ user.nationality+"</td><td>"+user.gender+"</td><td>"+yr+" Years</td><td>"+type+"</td><td>"+expiry_date+"</td><td>"+status+"</td><td>"+active+"</td></tr>");

     	}
         if(user.duration>1 && user.duration<=12)
     	{
         $('#renewal_history_preview').append("<tr><td>"+visa+"</td><td>"+user.passport_num+"</td><td>"+user.first_name+"</td><td>"+ user.nationality+"</td><td>"+user.gender+"</td><td>"+duration+" Months</td><td>"+type+"</td><td>"+expiry_date+"</td><td>"+status+"</td><td>"+active+"</td></tr>");

     	}
         
         if(user.duration== null)
     	{
         $('#renewal_history_preview').append("<tr><td>"+visa+"</td><td>"+user.passport_num+"</td><td>"+user.first_name+"</td><td>"+ user.nationality+"</td><td>"+user.gender+"</td><td>Nil(direct entry)</td><td>"+type+"</td><td>"+expiry_date+"</td><td>"+status+"</td><td>"+active+"</td></tr>");

     	} 
     	
       
	 }
	 
	}



/*visa renewal dirapproval passport details*/
jQuery(document).ready(function($){
	console.log("Ready");
	//alert("READY");
	$("#pass-details2").one("click",function(){
		//alert("READY");
		//var no=$("#passportno_old").val();
		
		var no=$("#passportno").val();
		
		var revid=$("#re_revid").val();
		
		console.log("revid in renewal"+revid);
		console.log(no);
		$.ajax({
			type:"POST",
			url:"/visa/renewal/checkavailability/renewal_passdetails",
			data: { passport_num: no,rev_id:revid  },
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
         $('#renewal_pass').append("<tr><td>"+user.passport_num+"</td><td>"+user.country_name+"</td><td>"+ user.sur_name+"</td><td>"+user.first_name+"</td></tr>");
 }
	}


/*visa renewal dirapproval passport details_preview*/

jQuery(document).ready(function($){
	console.log("Ready");
	//alert("READY");

		var no=$("#passportno").val();
		console.log(no);
		
var revid=$("#re_revid").val();
		
		console.log("revid in renewal preview"+revid);
		
		$.ajax({
			type:"POST",
			url:"/visa/renewal/checkavailability/renewal_passdetails/preview",
			data: { passport_num: no,rev_id:revid },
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
         
         $('#renewal_pass_preview').append("<tr><td>"+user.passport_num+"</td><td>"+user.country_name+"</td><td>"+ user.sur_name+"</td><td>"+user.first_name+"</td></tr>");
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
	
	
	/***new serch****/
	var visa_no=$('#in').val();
	var visaid=$('#search_visaid').val();
	var passid=$('#search_passid').val();
	
	
	
	$('#search_back').click(function() {
		//alert("clicked");
		$("#in").val(visa_no);
		
		//alert("visaid when clicked"+visaid);

		//alert("Inside Search Back");
		window.location.href = "/visa/visa/search_back/"+visa_no+"?visaid="+visaid+"&passid="+passid;
		//$("#tab_search1").show();
		
	});
	
	/***************/
	$("#tab_search").hide();
	//$('#search').one("click",(function() {
	$('#search').click(function() {
		$("#tab_search1").hide();
		//event.preventDefault();
		//$("#tab").hide();
		console.log("Serach ready");
		
		var no=$('#in').val();
		var role=$("#role").val();
		
			 console.log("dfffdf");
		if(!no=='')
		{
		notification(no);
		$.ajax({
			type:"POST",
				url:"/visa/visa/search",
				data:{visa_no:no},
				success:function(data){
					console.log(data);
					if(data.length > 0)
					{
						
						$("#new").hide();
						search(data);
					}else{
						document.getElementById('notificationStatus').innerHTML=" ";
						//$("#new").show();
						$("#tab_search").show();
						$('#tab2').empty().append("<tr><td></td><td></td><td></td><td></td><td></td><td style='text-align:center;color:red;'>No Records Found</td><td></td><td></td><td></td><td></td></tr>");
						 
						// $('#tab2').empty();
						//alert("No Record found");
					}
					
			
				}
		})
		}
	//	location.reload();
	})
	
	$("#in").keypress(function(event){			//Enter key press
		if(event.which == 13)
			{ 
			$('#search').click();
			
			}
	})
	
	

	
});


/*function myFunction(id,event){
	// alert("renew clicked"+id);
	 event.preventDefault();
	 var visaid=id;
	 $.ajax({
			type:"POST",
			url:"/visa/renewal/CheckingRenewalInprogress",      check_passnumber    CheckPassNoandAppending
			data:{visaid:visaid},
			success: function(response){
				  console.log("Eligible Response is :"+response);
				isVisaInProcess = response;
				alert("isVisaInProcess"+isVisaInProcess);
				if(isVisaInProcess==0){
					 alert("000");
					 window.location.reload();
				}
				 // console.log("Eligible Response after assign :"+eligible);
			
				  },
				  error: function(){      
				 //  alert('Error while request.. eligible check');
				  }
		})
	 
	 
	 }
*/
function search(data){
	

	
	var no=$('#in').val();
	var role=$("#role").val();
	//alert(no);
	//alert("inside"+role);
	 $('#tab2').empty();
	 for ( var i = 0, len = data.length; i < len; ++i) {
         var user = data[i];
         console.log(user);
         var expiry=user.is_expired;
        // alert("applicant id"+user.aid);
         var visaid=user.visaid;
         var passid=user.passid;
         var renewed=user.is_renewed;
        // alert("renewed"+renewed);
         
         
         var ex_date= user.expiry_date;
         //alert("expiry_date"+ex_date);
         if(ex_date == "" || ex_date == null ){
        	   var expiry_date="None";
           }
         else {
         //var expiry_date = moment(ex_date*1000).format('DD-MMM-YYYY');
         var expiry_date = moment(new Date(ex_date)).format('DD-MMM-YYYY');
         }
         
         
         var visanum=user.visa_number;
         console.log("Visa number:"+visanum);
         if(visanum == ""|| visanum == null)
        	 var visanum="None";
        //alert(visanum);
         var is_cancelled=user.is_cancelled;
         var status=user.status;
        // alert(user.status);
         var rev_id=user.rev_id;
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
         if( user.status=="renewed")
        	 var status="Renewed";
         if( user.status=="check_eligibility")
        	 var status="Check Elgibility";
         if( user.status=="re_dirapproval1")
        	 var status="Pending Initial Approval";
         if( user.status=="need_dtl_initial")
        	 var status="Need Further Details";
         if( user.status=="need_dtl_final")
        	 var status="Need Further Details";
         if( user.status=="re_geninvoice")
        	 var status="Generate Invoice";
         if( user.status=="re_invoiced")
        	 var status="Invoiced";
         if( user.status=="re_dirapproval2")
        	 var status="Pending Final approval";
         if( user.status=="re_renew_visa")
        	 var status="Renew Visa";
         if( user.status=="reevidenced")
        	 var status="Re-evidenced";
         if(user.status=="reevidence_check_eligibility")
        	 var status ="Check Eligibility";
         if(user.status=="reevidence")
        	 var status="Issue Re-evidence";
         
         if(user.status=="rev_geninvoice")
			 var status="Generate invoice";
		if(user.status=="rev_invoiced")
			 var status="Invoiced";
		if(user.status=="rev_pending_approval1")
			 var status="Pending Approval";
		if(user.status=="rev_reevidence")
			 var status="Issue Re-evidence";
		if(user.status=="rev_reevidence_check_eligibility")
			 var status="Check Eligibility";
		if(user.status=="rev_reevidenced")
			 var status="Reevidenced";
		if(user.status=="rev_rejected")
        	 var status="Rejected";
         
         if(expiry==1)
		     var status="Expired";
         if(renewed==1)
        	 var status="Inactive";
        
         
         var rrid=user.rid;
         var apppid=user.aid;
          var reevId=user.id;
     
         var stringArrayreevidance = ["rev_geninvoice","rev_invoiced","rev_pending_approval1","rev_reevidence","rev_reevidence_check_eligibility","rev_reevidenced","rev_rejected"];
        var stringArray = ["Rejected","pending_approval2","pending_approval1","need_dtl_initial","need_dtl_final","issued","issue_visa","invoiced","geninvoice","check","cancelled"];
         
         var arraycontainsturtles = (stringArray.indexOf(user.status) > -1);
       
         var arraycontainsturtlesreevi = (stringArrayreevidance.indexOf(user.status) > -1);
		 if(user.status=="ren_rejected")
        	 var status="Rejected";
         if(arraycontainsturtles && rrid !=null){
			var view = '/visa/visa/view_search/'+user.aid+'?param='+no+'&visaid='+visaid+'&passid='+passid;
        	 
         }else if(arraycontainsturtlesreevi && rrid !=null){
        	 var view = '/visa/reevidence/checkavailability/view/'+user.aid+'/'+reevId+'?visaid='+visaid+'&passid='+passid;
      
         }
        else{
			var view = '/visa/visa/view_search/renewal/'+user.rid+'?param='+no+'&visaid='+visaid+'&passid='+passid;
       
         }
         console.log("String Array:"+stringArray);
      
     
        console.log("renewalid :::"+user.rid);
        console.log("RRID::"+rrid);
        //alert(rrid);
        var j=data.length-1;
        //alert(status +' #' +i+" #"+ is_cancelled+' #'+expiry+' #'+renewed+' #'+role);
       if( status=="Issued" && i==0 && is_cancelled == 0 && renewed==0 
	   && role !=7 && role !=8 && role!=9 )
        {console.log("renewal id in if::"+rrid);
        	
    	 $("#tab_search").show();
         // $('#tab2').empty();
          $('#tab2').append("<tr><td>"+visanum+
         		 "</td><td>"+ user.passport_num+
         		 "</td><td>"+user.first_name+
         		 "</td><td>"+user.sur_name+
         		 "</td><td>"+user.nationality+
         		 "</td><td>"+status+
         		/* "</td><td>"+expiry_date+*/
         		 
         		 //var url="/visa/visa/list_report?param1="+d1+"&param2="+d2; 
         		 //onClick='myFunction("+visaid+",event);'
         		 "</td><td><a id='canccel' href='/visa/cancel/application/"+user.aid+"?param="+no+"&visaid="+visaid+"&passid="+passid+"'><img onclick='return checkkcancel("+apppid+")' src='/visa/resources/images/cancel-visa.png' width='25' height='25'></a></td>" +
         		 "<td><a id='reneewal' href='/visa/renewal/application/"+user.aid+"?param="+no+"&visaid="+visaid+"&passid="+passid+"'><img onclick='return checkk("+apppid+")' src='/visa/resources/images/visarenew.png' width='25' height='25' id='renew_search'></a></td>" +
         		 "<td><a href='/visa/renewal/re-evidensing/"+user.aid+"?param="+no+"&visaid="+visaid+"&passid="+passid+"'><img onclick='return checkreevidence("+apppid+")' src='/visa/resources/images/reevidensing.png' width='25' height='25'></a></td>"+
         		 "</td><td>"+expiry_date+
         		 "<td><a href='"+ view +"'><img  src='/visa/resources/images/view.png' width='25' height='25'></a></td></tr>");
         		
    	 }
                 
         else if(status=="Renewed" && is_cancelled == 0 && expiry == 0 && role !=7 && role !=8 && role!=9)
        	 {
        	 
        	 $("#tab_search").show();
             // $('#tab2').empty();
              $('#tab2').append("<tr><td>"+visanum+
             		 "</td><td>"+ user.passport_num+
             		 "</td><td>"+user.first_name+
             		 "</td><td>"+user.sur_name+
             		 "</td><td>"+user.nationality+
             		 "</td><td>"+status+
             		/* "</td><td>"+expiry_date+*/
             		 
             		// var url="/visa/visa/list_report?param1="+d1+"&param2="+d2;
             		 
             		 
             		 ///visa/renewal/application/"+user.aid+"?param="+no+"
             		 
             		 "</td><td><a id='canccel' href='/visa/cancel/application/"+user.aid+"?param="+no+"&visaid="+visaid+"&passid="+passid+"'><img onclick='return checkkcancel("+apppid+")' src='/visa/resources/images/cancel-visa.png' width='25' height='25'></a></td>" +
             		 "<td><a href='#'><img  src='/visa/resources/images/disabled.png' width='25' height='25'></a></td>" +
             		 "<td><a href='/visa/renewal/re-evidensing/"+user.aid+"?param="+no+"&visaid="+visaid+"&passid="+passid+"'><img onclick='return checkreevidence("+apppid+")' src='/visa/resources/images/reevidensing.png' width='25' height='25'></a></td>"+
             		 "</td><td>"+expiry_date+
             		 "<td><a href='"+ view +"'><img  src='/visa/resources/images/view.png' width='25' height='25'></a></td></tr>");
             		 
           
        	 }
     
    else if(status=="Issued" && is_cancelled ==1 && expiry == 0 && role !=7 && role !=8 && role!=9)
     {
   	 var status="Cancelled";

    	 
    	 $("#tab_search").show();
    	 // $('#tab2').empty();
    	 $('#tab2').append("<tr><td>"+visanum+
    		 "</td><td>"+ user.passport_num+
    		 "</td><td>"+user.first_name+
    		 "</td><td>"+user.sur_name+
    		 "</td><td>"+user.nationality+
    		 "</td><td>"+status+
    		 "</td><td><a href='#"+user.aid+"'><img  src='/visa/resources/images/disabled.png' width='25' height='25'></a></td>" +
    		 "<td><a href='#"+user.aid+"'><img  src='/visa/resources/images/disabled.png' width='25' height='25'></a></td>" +
     		 "<td><a href='#"+user.aid+"'><img  src='/visa/resources/images/disabled.png' width='25' height='25'></a></td>"+
     		 "</td><td>"+expiry_date+
     		 "<td><a href='"+ view +"'><img  src='/visa/resources/images/view.png' width='25' height='25'></a></td></tr>");

    	 
     }
     
        /* '/visa/renewal/re-evidensing/"+user.aid+"?param="+no+"&visaid="+visaid+"&passid="+passid+"'><img  src='/visa/resources/images/reevidensing.png' width='25' height='25'></a></td>"+
          && is_cancelled == 0 && expiry == 0 && renewed==0  */ 
    else if(status=="Reevidenced" && is_cancelled == 0 && expiry == 0 && renewed==0  )
         {
        	// alert("inside");
        	 $("#tab_search").show();
        	 // $('#tab2').empty();
        	 $('#tab2').append("<tr><td>"+visanum+
            		 "</td><td>"+ user.passport_num+
            		 "</td><td>"+user.first_name+
            		 "</td><td>"+user.sur_name+
            		 "</td><td>"+user.nationality+
            		 "</td><td>"+status+
            		 "</td><td><a id='canccel' href='/visa/cancel/application/"+user.aid+"?param="+no+"&visaid="+visaid+"&passid="+rrid+"'><img onclick='return checkkcancel("+apppid+")' src='/visa/resources/images/cancel-visa.png' width='25' height='25'></a></td>" +
					"<td><a id='reneewal' href='/visa/renewal/application/"+user.aid+"?param="+no+"&visaid="+visaid+"&passid="+rrid+"'><img onclick='return checkk("+apppid+")' src='/visa/resources/images/visarenew.png' width='25' height='25' id='renew_search'></a></td>" +
					"<td><a href='/visa/renewal/re-evidensing/"+user.aid+"?param="+no+"&visaid="+visaid+"&passid="+rrid+"'><img onclick='return checkreevidence("+apppid+")' src='/visa/resources/images/reevidensing.png' width='25' height='25'></a></td>"+
             		 "</td><td>"+expiry_date+
             		 "<td><a href='"+ view +"'><img  src='/visa/resources/images/view.png' width='25' height='25'></a></td></tr>");
             		 
            	 
        	 
         }
         
         
    else if(status=="Reevidenced" && is_cancelled ==1 && expiry == 0)
    {
  	 var status="Cancelled";

    	// alert("inside");
   	 $("#tab_search").show();
   	 // $('#tab2').empty();
   	 $('#tab2').append("<tr><td>"+visanum+
   		 "</td><td>"+ user.passport_num+
   		 "</td><td>"+user.first_name+
   		 "</td><td>"+user.sur_name+
   		 "</td><td>"+user.nationality+
   		 "</td><td>"+status+
   		 "</td><td><a href='#"+user.aid+"'><img  src='/visa/resources/images/disabled.png' width='25' height='25'></a></td>" +
   		 "<td><a href='#"+user.aid+"'><img  src='/visa/resources/images/disabled.png' width='25' height='25'></a></td>" +
    		 "<td><a href='#"+user.aid+"'><img  src='/visa/resources/images/disabled.png' width='25' height='25'></a></td>"+
    		 "</td><td>"+expiry_date+
    		 "<td><a href='"+ view +"'><img  src='/visa/resources/images/view.png' width='25' height='25'></a></td></tr>");

   	 
    }
    

         else
        	 {
        	 //alert("else");
        	 
        	 if(is_cancelled ==1){
        	   	 var status="Cancelled";
        	 }
        	 $("#tab_search").show();
        	 // $('#tab2').empty();
        	 $('#tab2').append("<tr><td>"+visanum+
        		 "</td><td>"+ user.passport_num+
        		 "</td><td>"+user.first_name+
        		 "</td><td>"+user.sur_name+
        		 "</td><td>"+user.nationality+
        		 "</td><td>"+status+
        		 "</td><td><a href='#"+user.aid+"'><img  src='/visa/resources/images/disabled.png' width='25' height='25'></a></td>" +
        		 "<td><a href='#"+user.aid+"'><img  src='/visa/resources/images/disabled.png' width='25' height='25'></a></td>" +
        		 "<td><a href='#"+user.aid+"'><img  src='/visa/resources/images/disabled.png' width='25' height='25'></a></td>"+
        		 "</td><td>"+expiry_date+
        		 "<td><a href='"+ view +"'><img  src='/visa/resources/images/view.png' width='25' height='25'></a></td></tr>");
   
        	 }  
         
 }
}
function checkk(apppid){
	//alert(apppid);
	//return false;
	var ststus;
	$.ajax({
		  type: "get",
		  url: "/visa/visa/renewal/checkstatus",
		  cache: false,
		  async: false,  
		  data:{vissnum:apppid},
		  success: function(response){
			  console.log("Checking status is:"+response)
			  if(response.status=="exists"){
				  swal({
					  title: "Visa Already in Renewal Processing",
					  text: "",
					  type: "error",
					});
				  ststus= false;
			  }
			  else{
				  ststus =true;
			  }
			  },
			  error: function(){      
			 // alert('Error while request on BlackListed');
			  }
	})
	return ststus;
	//alert("haiiii");
		console.log("ggiihh");
}
function checkkcancel(apppid){
//	alert(apppid);
	  console.log("JeeN-----")
	//return false;
	var ststus11;
	$.ajax({
		  type: "get",
		  url: "/visa/visa/renewal/checkcancelstatus",
		  cache: false,
		  async: false,  
		  data:{id:apppid},
		  success: function(response){
			  console.log("Checking status is:"+response)
			  if(response.status=="exists"){
				  swal({
					  title: "Visa Already in Cancel Processing",
					  text: "",
					  type: "error",
					});
				  ststus11= false;
			  }
			  else{
				  ststus11 =true;
			  }
			  },
			  error: function(){      
			 // alert('Error while request on BlackListed');
			  }
	})
	return ststus11;
	//alert("haiiii");
		console.log("ggiihh");
}

function checkreevidence(apppid){
	//alert(apppid);
	//return false;
	var ststsus11;
	$.ajax({
		  type: "get",
		  url: "/visa/visa/renewal/checkreevidencestatus",
		  cache: false,
		  async: false,  
		  data:{id:apppid},
		  success: function(response){
			  console.log("Checking status is:"+response)
			  if(response.status=="exists"){
				  swal({
					  title: "Visa Already in Re-evidence Processing",
					  text: "",
					  type: "error",
					});
				  ststsus11= false;
			  }
			  else{
				  ststsus11 =true;
			  }
			  },
			  error: function(){      
			 // alert('Error while request on BlackListed');
			  }
	})
	return ststsus11;
	//alert("haiiii");
		//console.log("ggiihh");
}


/*
PREVIEW*/
/*$('.preview_disable').find('input, textarea, select').attr('disabled','disabled');*/
jQuery(document).ready(function($) {
	//console.log("ggiihgtgth");
$("#renew_search").click(function(e){
	e.preventDefault();
	/*$.ajax({
		  type: "get",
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
			  // alert('Error while request on BlackListed');
			  }
	})*/
	//return false;
//	alert("haiiii");
		console.log("ggiihh");
		
		//var visnumm=('#visnumm').text();
		//console.log(visnumm);
	})
	
	
	$('.preview_disable').find('input, textarea, select').attr("disabled", true);
	
	$(".visa-detail-table").hide();
	
	$("#cancel,#cancel1").click(function(e){
		e.preventDefault();
		var env = "test";
		if(env == "test"){
			var hostName = "/visa";
		}else{
			var hostName = "";
		}
		window.location.href = hostName+"/visa/listapplications";
		})
		
		
		$("#edit_previewv").click(function(){
			
			parent.history.back();
			//history.go(-1);
			return false;
		})
		
		
		$("#edit_preview").click(function(){
			
			parent.history.back();
			return false;
		})
		
		//cancel in visa-renewal
		
		$("#cancelr,#cancelre").click(function(e){
			console.log("inside renewal");
		e.preventDefault();
		var env = "test";
		if(env == "test"){
			var hostName = "/visa";
		}else{
			var hostName = "";
		}
		window.location.href = hostName+"/visa/renewal/listapplications";
		})
		
		$("#edit_preview").click(function(){
			parent.history.back();
			return false;
		})
		
		
		//cancel in visa-cancel
	 /*  $("#cancelc").click(function(e){
				
				
				console.log("clicked cancelled");
		e.preventDefault();
		var env = "test";
		if(env == "test"){
			var hostName = "/visa";
		}else{
			var hostName = "";
		}
		window.location.href = hostName+"/visa/cancel/listapplications";
		})*/
		
		$("#edit_preview").click(function(){
			parent.history.back();
			return false;
		})
		
		
		//popup starts
		
			$("#cancelp").click(function(e){
		e.preventDefault();
		var env = "test";
		if(env == "test"){
			var hostName = "/visa";
		}else{
			var hostName = "";
		}
		window.location.href = hostName+"/visa/listapplications";
		})
		
			$("#cancel_arr").click(function(e){
		e.preventDefault();
		var env = "test";
		if(env == "test"){
			var hostName = "/visa";
		}else{
			var hostName = "";
		}
		window.location.href = hostName+"/arrival/list";
		})
		
		
		
		
		$("#edit_preview").click(function(){
			parent.history.back();
			return false;
		})
		
		
			$("#cancelrp").click(function(e){
		e.preventDefault();
		var env = "test";
		if(env == "test"){
			var hostName = "/visa";
		}else{
			var hostName = "";
		}
		window.location.href = hostName+"/visa/renewal/listapplications";
		})
		
		$("#edit_preview").click(function(){
			parent.history.back();
			return false;
		})
		
//pop ends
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
		$("#dep_checkout").hide();
		$("#overstayed").hide();
		setInterval(function(){
			console.log("Called");
			RefershPage();
		}, 3000);
		
		var nationality = $("#arrival_nationality").val();
		var passport_num = $("#arrival_passportno").val();
		//if(nationality.)
		if(nationality.length > 0 && passport_num.length > 0){
		var data ={
				"nationality": nationality,
				"passport_num":passport_num,
		}
		today = new Date();  
		var blacklisted = isBlackListedfunc(data);
		if(blacklisted){
			//show Blacklisted div and 
			//Show onhold button
			$(".blacklisted-div").show();
			$("#dep_onhold").show();
		}else{
			//console.log(moment(today).format('DD-MMM-YYYY'));
			var getVisa = getActiveVisaDetails(data);
			console.log("active visa"+data);
			console.log(getVisa);
			if(getVisa != ""){
				visa_issued_date = moment(new Date(getVisa.issued_date)).format('DD-MMM-YYYY');
				visa_expiry_date = moment(new Date(getVisa.expiry_date)).format('DD-MMM-YYYY');
				var htm_con = "<tr><td>"+ getVisa.visa_number +"</td><td>"+ visa_issued_date +"</td><td>"+ visa_expiry_date +"</td><td>"+ getVisa.visa_type+"</td></tr>";
			}else{
				var htm_con = "No Visa Founds";
			}
			console.log(htm_con);
			$(".visa-detail-table").show();
			$("#departure_table tbody").append(htm_con);
			var today=moment(new Date()).format('DD-MMM-YYYY');
			if(today > visa_expiry_date){
				$("#dep_checkout").show();
				$("#overstayed").hide();
				//alert("todat greater");
				//$('#checkout').prop('disabled', true);
			}else{
				//	alert("today lesser");
				$("#overstayed").show();
				$("#dep_checkout").hide();
			}
		}
		}
		
	}
if(window.location.pathname == "/visa/arrival/arrivalform"){
	
	$(".visa-detail-table").hide();
	
	setInterval(function(){
		console.log("Called");
		RefershPage();
	}, 3000);
	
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
			$(".checkout").hide();
			$(".eligible").hide();
			$(".cancel").hide();
			$(".onhold").show();
			$(".rejected").show();
			$(".blacklisted-div").show();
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
				$("#visa_required_arrival").val("Yes");
				$("#visa_required_arrival").prop("readonly", true);
				if(visaDetails){
					/**
					 * Show Visa Details in 
					 * Table
					 */
					if(visaDetails != " "){
						visa_issued_date = moment(new Date(visaDetails.issued_date)).format('DD-MMM-YYYY');
							
						visa_expiry_date = moment(new Date(visaDetails.expiry_date)).format('DD-MMM-YYYY');
						var htm_con = "<tr><td>"+ visaDetails.visa_number +"</td><td>"+ visa_issued_date +"</td><td>"+ visa_expiry_date +"</td><td>"+ visaDetails.visa_type+"</td></tr>";
						var hidden_input = "<input type='hidden' value="+visaDetails.id+"/>";
					}else{
						var htm_con = "No Visa Founds";
					}
					console.log(htm_con);
					$("#arrival_table tbody").append(htm_con);
					//alert("Visa Details Available")
					$(".visa-detail-table").show();
					$(".eligible").hide();
					$(".checkout").show();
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
						//alert("Eligible");
						$(".eligible").show();
						$(".checkout").hide();
						$(".onhold").hide();
						$(".rejected").hide();
						
					}else{
						//Put the Application on Hold
						//alert("Not Eligible and put it on Onhold")
						$(".checkout").hide();
						$(".eligible").hide();
						$(".onhold").show();
						$(".rejected").show();
					}
				}
				
			}else{
				$("#visa_required_arrival").val("No");
				$("#visa_required_arrival").prop("readonly", true);
				console.log("no visa required");
				$(".checkout").show();
				$(".eligible").hide();
				$(".onhold").hide();
				$(".rejected").hide();
				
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
			  // alert('Error while request on BlackListed');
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
			  // alert('Error while request.. on visa Required');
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
			   //alert('Error while request.. getVisa');
			  }
	})
	return visadetails;
	
}




//function to check if country has OnArrival
function eligibleOnarrival(data){
	var eligible = true;
	$.ajax({
		  type: "post",
		  url: "/visa/arrival/eligibleforOnarrival",
		  cache: false,
		  async: false,
		  data:data,
		  success: function(response){
			  //console.log("Eligible Response is :"+response);
			  eligible = response;
			 // console.log("Eligible Response after assign :"+eligible);
		
			  },
			  error: function(){      
			 //  alert('Error while request.. eligible check');
			  }
	})
		  
	//console.log(eligible);
	return eligible;
	
	
}





/*//function to check if country has OnArrival
function eligibleOnarrival(data){
	var eligible = true;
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
*/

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
			  // alert('Error while request on BlackListed');
			  }
	})
}


});

//DATE

jQuery(document).ready(function($) {
	console.log("DATE READY");
	var now = new Date();
	
	var day = ("0" + now.getDate()).slice(-2);
	var month = ("0" + (now.getMonth() + 1)).slice(-2);
	//var today = now.getFullYear()+"-"+(month)+"-"+(day) ;
	var today=(day)+"-"+(month)+"-"+now.getFullYear();
	console.log(today);
	
	
	visa_invoice_date = moment(new Date(now)).format('DD-MMM-YYYY');
	
	
		
	 
	 
	$('#div1').append(visa_invoice_date);
	
	

	
	/*$("#date").datepicker('setDate', new Date());*/
})


/*Invoice popup*/
jQuery(document).ready(function(){
	
/*	var doc = new jsPDF();
	var specialElementHandlers = {
	    '#editor': function (element, renderer) {
	        return true;
	    }
	};*/
	
	
jQuery("#showmodal").click(function(){
//jQuery('#myModal123').modal('show');


var invoice_amt = $("#quantity").val();

if(invoice_amt == 0 || invoice_amt == '')
{
	$("#err").empty().append("Visa Fee cannot be empty");
}
else
{

$('#myModal123').modal('show');



/*$("#amt").empty().append("AUD "+ invoice_amt);
$("#amt1").empty().append("AUD "+invoice_amt);
var pro_fee=$("#quantity1").val();
console.log(pro_fee);
$("#amtp1").empty().append("AUD "+pro_fee);
$("#amtp2").empty().append("AUD "+pro_fee);
var x= parseInt(invoice_amt) + parseInt(pro_fee);
console.log("sum:"+x);
$("#amt3").empty().append("AUD "+x);
$("#amt4").empty().append("AUD "+x);
*/
}



/*doc.fromHTML($('#myModal').html(), 15, 15, {
    'width': 170,
        'elementHandlers': specialElementHandlers
});
doc.save('sample-file.pdf');
*/



});
});


/********************Reason field director approval************************/



jQuery(document).ready(function($){
	
	
	/*var sideBar = localStorage.getItem('item1');
	
	if (localStorage.getItem("item1") !== null)
		{
		
		console.log("local value is "+localStorage.getItem("item1"));
		
	  document.getElementById("director_approval").value = localStorage.getItem("item1");
	  document.getElementById("resn").value = localStorage.getItem("item2");

	  document.getElementById("director_approval1").value = localStorage.getItem("item3");
	  document.getElementById("resn").value = localStorage.getItem("item4");
	  
        console.log("local value"+localStorage.getItem("item1"));
        console.log("local reason value"+localStorage.getItem("item2"));
        
        
        console.log("local value p"+localStorage.getItem("item3"));
        console.log("local reason value p"+localStorage.getItem("item4"));

     
		}
        	
        if(localStorage.getItem("item1")==1 || localStorage.getItem("item1")==2)
        	{
        	
        	$("#reason").show();
        	$("#resn").append(localStorage.getItem("item2"));
        	
        	}
        
        
        
     	
        if(localStorage.getItem("item3")=="Reject" || localStorage.getItem("item4")=="Need Further Details")
        	{
        	
        	$("#reason").show();
        	$("#resn").append(localStorage.getItem("item4"));
        	
        	}
     
     
	*/
	
	
});



/*$(window).on('beforeunload', function() {
	

	
			
	localStorage.setItem("item1",document.getElementById("director_approval").value);
	localStorage.setItem("item2",document.getElementById("resn").value);
	
	localStorage.setItem("item3",document.getElementById("director_approval1").value);
	localStorage.setItem("item4",document.getElementById("resn").value);


	});
*/


jQuery(document).ready(function($){

	console.log("document redy");

   
     //   document.getElementById("director_approval").value = localStorage.getItem("item1");
       
      /*  console.log("local value"+localStorage.getItem("item1"));
        console.log("local reason value"+localStorage.getItem("item2"));*/

     
       
        	
       /* if(localStorage.getItem("item1")==1 || localStorage.getItem("item1")==2)
        	{
        	
        	$("#reason").show();
        	$("#resn").append(localStorage.getItem("item2"));
        	
        	}
       */
	
        
     
        
	var d=$("#director_approval").val();
	console.log("before change"+d);
	if(d==0)
		{
		$("#reason").hide();
		}
	
	
	
	$("#director_approval").change(function(){
		var status=$(this).val();
		console.log(status);
		if(status == 1|| status == 2)
			{
			//alert("in");
			$("#reason").show();
			}
		if(status ==0)
			{
			$("#reason").hide();
			}
		
		
	})
	
	
	
	
	
/************************Reason Validation***********************/	
		$("#pre").click(function(){
			var status=$("#director_approval").val();
			if(status == 2 || status == 1)
				{
		
					var aboutme = $("#resn").val();
					if (aboutme == "") 
					{
						var reson="Reason cannot be empty"
							$("#err").empty().append(reson);
						return false;
					}
				}
				
		})
		$("#director_approval").change(function(){
				$("#err").empty();
			})
			
			
			
			
	
	
	
/********************Director approval preview*********************/
	
	var dir=$("#director_approval1").val();
		
	console.log("final approval:"+dir);
	if(dir == "Reject" || dir == "Need Further Details")
		{
		$("#reason1").show();
		}
	if(dir == "Approve")
		{
		$("#reason1").hide();
		}
	
	
	
	/********************Receipt number && Receipt upload************************/

	/*$("#pay").click(function()
			{
				console.log("clicked receipt");
				var fi=$("#upload-pay-receipt").val();
				var no=$("#receiptno").val();
				if(no == '')
					{
					$("#paymnt").empty().append("Enter Reciept Number");
					return false;
					}
				$("#paymnt").empty();
				if(fi == "")
					{
					$("#paymnt1").empty().append("Upload Receipt");
					return false;
					}
				$("#paymnt1").empty();
				var fi=$("#upload-pay-receiptr").val();
				if(fi == "")
				{
				$("#paymnt1").empty().append("Upload Receipt");
				return false;
				}
			$("#paymnt1").empty();
			})
		*/
/**********************Other in Duration without arrival date**************************/	
	
	
	
	
	
	
/**********************Other in Duration**************************/	
var q=$("#quantity2").val();
	
	
		//alert("not empty");
	
	$("#mon").keypress(function(e)  {   
		//if the letter is not digit then display error and don't type anything    
		if (e.which != 8 && e.which != 0 && !(e.which >=48 && e.which<=57) && (e.which>=97 || e.which<=122 || e.which>=65 || e.which<=90))
		{        //display error message            
			return false;    
		} 
		});
	
	console.log("outside keypress mon:")
	//hiding div of duration
	
	$("#dur").hide();
	var d=$("#duratn1").val();
	if(d==0)
		{
			$("#dur").show();
		}
	
		
	
	
	//ARRIVAL-VALUE
	
	
	
	$("#quantity2").change(function(){		//arrival date
		console.log("Work change function");
		
		var arrival = $(this).val();
		var duration = $("#duratn1").val();
		console.log("duration is"+duration);
		
		var arrival_todate = toDate(arrival);
		var arr = new Date(arrival_todate);
		//var r = Today.toLocaleDateString();
		console.log("arr:"+arr);
		
		
			
	}); //closing of  onchange
	
	
	function toDate(from) {
		console.log("From Date is :"+from);
		var splitted_date = from.split("-");
		var new_date = splitted_date[0]+"/"+splitted_date[1]+"/"+splitted_date[2];
		//return new Date(from[2], from[1] - 1, from[0]);
		return new_date;
                          }
	

	
	$("#duratn1").change(function()
	{
		console.log("duration changing inside");
		
		function toDate(from) {
			console.log("From Date inside is :"+from);
			var splitted_date = from.split("-");
			var new_date = splitted_date[0]+"/"+splitted_date[1]+"/"+splitted_date[2];
			//return new Date(from[2], from[1] - 1, from[0]);
			return new_date;
	                          }
		
		var duratn=$("#duratn1").val();
		console.log("DURATION VALUE inside change:"+duratn)
		if(duratn!=0)
			{
			$("#dur").hide();
			}
		
		$("#mon").val('');
		var durtype=	$("#dur_type").val();
		//console.log("TYPE:"+durtype);
		
		if(durtype == 0 || durtype == 1)
			{
			//$("#dur_type").empty();
			 $('#dur_type').prop('selectedIndex',0);
			
			}
		var quantity2=$("#quantity2").val();
		console.log("quantity2 without changing arrival"+quantity2);
		var formatdate=toDate(quantity2);
		console.log("format inside date"+formatdate);
		
		
		var final=new Date(formatdate);
		console.log("final  date"+final);
		
		
		if(duratn == 1 || duratn == 3 || duratn == 6 || duratn == 12)
		{
			$("#dur").hide();
			console.log("DURATION:"+duratn);
			
		
			
			// APPENDING IF FIRST CONDITION
			
			
			
			
              console.log("INSIDE NEW EXPIRY DATE:"+final);
              
              if($("#quantity2").val()!='')    //arrival checking
              {
		
                // alert("inside");
			
				var departure_date = final.setMonth( final.getMonth( ) + parseInt(duratn) );
              
             // var departure_date = arr.setMonth( arr.getMonth( ) + parseInt(duratn) );
				
				console.log(" nnnnew departure_date:"+new Date(departure_date));
				
				var newdate = new Date(departure_date);
				newdate.setDate(newdate.getDate() - 1)
				var nd = new Date(newdate);
				console.log("subtracted date is"+nd);
				console.log(new Date(nd));
				$("#quantity3").datepicker('setDate', new Date(nd));
				
              }
				
				//$("#quantity3").datepicker('setDate', new Date(departure_date));
				
				
				
				console.log(new Date(departure_date));
						
					
					
			
		}
		
		
		if(duratn == 0) //other selected
		{
			console.log("inside duration other");
			$("#dur").show();
			
			$("#mon").keyup(function(){	
				console.log("inside keyup other");// value of first field
		
				var mont=$("#mon").val();		//textfield value
				console.log("MONTH:"+mont);
				
				var yr=$("#dur_type").val();
				
				if(yr == 0 )							// year selected
				{
					
					
					var quantity2=$("#quantity2").val();
					console.log("quantity2 inside if"+quantity2);
					
					var formatdate=toDate(quantity2);
					console.log("format inside if date"+formatdate);
					
					
					var final1=new Date(formatdate);
					
					
					var totalmonths=mont*12;

				 console.log("INSIDE YEAR BEFORE CHANGE:"+final1);
					
				 if($("#quantity2").val()!='')    //arrival checking
	              {
				 
					var departure_date = final1.setMonth( final1.getMonth( ) + parseInt(totalmonths) );
					
					console.log(" nnnew departure_date:"+new Date(departure_date));
					
					//$("#quantity3").datepicker('setDate', new Date(departure_date));
				
					var newdate = new Date(departure_date);
					newdate.setDate(newdate.getDate() - 1)
					var nd = new Date(newdate);
					console.log("subtracted date is"+nd);
					console.log(new Date(nd));
					$("#quantity3").datepicker('setDate', new Date(nd));
					
					}
				
				}
				
				
				
				
				if(yr==1)
					{
					console.log("INSIDE MONTH");
					
					var mont1=$("#mon").val();
					
					console.log("months inside else:"+mont1);
					
					
					var quantity2=$("#quantity2").val();
					console.log("quantity2 inside if"+quantity2);
					
					var formatdate=toDate(quantity2);
					console.log("format inside if date"+formatdate);
					
					
					var final2=new Date(formatdate);
					
					
					

				 console.log("INSIDE YEAR BEFORE CHANGE:"+final2);
					
				 
				 if($("#quantity2").val()!='')    //arrival checking
	              {
				 
					var departure_date = final2.setMonth( final2.getMonth( ) + parseInt(mont1) );
					
					console.log(" new departure_date:"+new Date(departure_date));
					
					//$("#quantity3").datepicker('setDate', new Date(departure_date));
					var newdate = new Date(departure_date);
					newdate.setDate(newdate.getDate() - 1)
					var nd = new Date(newdate);
					console.log("subtracted date is"+nd);
					console.log(new Date(nd));
					$("#quantity3").datepicker('setDate', new Date(nd));
				
	              }
					
					}
				
				
				
				
				$("#dur_type").change(function(){			// year or month selection		
						
					var yr=$("#dur_type").val();
					console.log("YEAR:"+yr);
					
					if(yr == 0 )							// year selected
					{
						
						
						
						var quantity2=$("#quantity2").val();
						console.log("quantity2 inside if"+quantity2);
						
						var formatdate=toDate(quantity2);
						console.log("format inside onchange year date"+formatdate);
						
						
						var final3=new Date(formatdate);
						
						
						
						console.log("Year in months:"+mont);
						var totalmonths=mont*12;						//year to months	
						console.log("total months:"+totalmonths);
						
						 console.log("INSIDE YEAR NEW EXPIRY DATE:"+final3);
							
						 
						 if($("#quantity2").val()!='')    //arrival checking
			              {
						 
							var departure_date = final3.setMonth( final3.getMonth( ) + parseInt(totalmonths) );
							
							console.log(" new departure_date:"+new Date(departure_date));
							
							//$("#quantity3").datepicker('setDate', new Date(departure_date));
							
							var newdate = new Date(departure_date);
							newdate.setDate(newdate.getDate() - 1)
							var nd = new Date(newdate);
							console.log("subtracted date is"+nd);
							console.log(new Date(nd));
							$("#quantity3").datepicker('setDate', new Date(nd));
							
							console.log(new Date(departure_date));
			              }	
								
								
							function toDate(from) {
								console.log("From Date is :"+from);
								var splitted_date = from.split("-");
								var new_date = splitted_date[0]+"/"+splitted_date[1]+"/"+splitted_date[2];
								//return new Date(from[2], from[1] - 1, from[0]);
								return new_date;
					}
								
								
					}
					if(yr == 1)				// month selected
					{
						console.log("month selected");
									
						console.log("MONT"+mont);
						
						
						var quantity2=$("#quantity2").val();
						console.log("quantity2 inside if"+quantity2);
						
						var formatdate=toDate(quantity2);
						console.log("format inside onchange month date"+formatdate);
						
						
						var final4=new Date(formatdate);
											
						

						 console.log("INSIDE MOTH NEW EXPIRY DATE:"+final);
							
						 
						 if($("#quantity2").val()!='')    //arrival checking
			              {
						 
	                      var departure_date = final4.setMonth( final4.getMonth( ) + parseInt(mont) );
							
							console.log(" new departure_date:"+new Date(departure_date));
							
							//$("#quantity3").datepicker('setDate', new Date(departure_date));
							
							var newdate = new Date(departure_date);
							newdate.setDate(newdate.getDate() - 1)
							var nd = new Date(newdate);
							console.log("subtracted date is"+nd);
							console.log(new Date(nd));
							$("#quantity3").datepicker('setDate', new Date(nd));
							
							console.log(new Date(departure_date));
									
			              }
								
							function toDate(from) {
								console.log("From Date is :"+from);
								var splitted_date = from.split("-");
								var new_date = splitted_date[0]+"/"+splitted_date[1]+"/"+splitted_date[2];
								//return new Date(from[2], from[1] - 1, from[0]);
								return new_date;
					}
								
					}
						
				})
				
			})
			
		
		}
		//})
	})
	
	
	
	


	
	
	
	
	
	// closing of on change
	
	
	/***************other without duration change****************/
	
	
	
	
	function toDate(from) {
			console.log("From Date inside is :"+from);
			var splitted_date = from.split("-");
			var new_date = splitted_date[0]+"/"+splitted_date[1]+"/"+splitted_date[2];
			//return new Date(from[2], from[1] - 1, from[0]);
			return new_date;
	                          }
		
		var duratn=$("#duratn1").val();
		console.log("DURATION VALUE inside change:"+duratn)
		if(duratn!=0)
			{
			$("#dur").hide();
			}
		
	
		var quantity2=$("#quantity2").val();
		console.log("quantity2 without changing arrival"+quantity2);
		var formatdate=toDate(quantity2);
		console.log("format inside date"+formatdate);
		
		
		var final=new Date(formatdate);
		console.log("final  date"+final);
		
		
		if(duratn == 1 || duratn == 3 || duratn == 6 || duratn == 12)
		{
			$("#dur").hide();
			console.log("DURATION:"+duratn);
			
		
			
			// APPENDING IF FIRST CONDITION
			
			
			
			
              console.log("INSIDE NEW EXPIRY DATE:"+final);
			
              
              
              if($("#quantity2").val()!='')    //arrival checking
              {
              
              
				var departure_date = final.setMonth( final.getMonth( ) + parseInt(duratn) );
              
             // var departure_date = arr.setMonth( arr.getMonth( ) + parseInt(duratn) );
				
				console.log(" new departure_date:"+new Date(departure_date));
				
				//$("#quantity3").datepicker('setDate', new Date(departure_date));
				var newdate = new Date(departure_date);
				newdate.setDate(newdate.getDate() - 1)
				var nd = new Date(newdate);
				console.log("subtracted date is"+nd);
				console.log(new Date(nd));
				$("#quantity3").datepicker('setDate', new Date(nd));
				
				console.log(new Date(departure_date));
						
              }	
					
				/*function toDate(from) {
					console.log("From Date is :"+from);
					var splitted_date = from.split("-");
					var new_date = splitted_date[0]+"/"+splitted_date[1]+"/"+splitted_date[2];
					//return new Date(from[2], from[1] - 1, from[0]);
					return new_date;
		}*/
		
		}
		
		
		if(duratn == 0) //other selected
		{
			console.log("inside duration other");
			$("#dur").show();
			
			$("#mon").keyup(function(){	
				console.log("inside keyup other");// value of first field
		
				var mont=$("#mon").val();		//textfield value
				console.log("MONTH:"+mont);
				
				var yr=$("#dur_type").val();
				
				if(yr == 0 )							// year selected
				{
					
					
					var quantity2=$("#quantity2").val();
					console.log("quantity2 inside if"+quantity2);
					
					var formatdate=toDate(quantity2);
					console.log("format inside if date"+formatdate);
					
					
					var final1=new Date(formatdate);
					
					
					var totalmonths=mont*12;

				 console.log("INSIDE YEAR BEFORE CHANGE:"+final1);
				 
				 
				 if($("#quantity2").val()!='')    //arrival checking
	              {
				 
					
					var departure_date = final1.setMonth( final1.getMonth( ) + parseInt(totalmonths) );
					
					console.log(" new departure_date:"+new Date(departure_date));
					
					//$("#quantity3").datepicker('setDate', new Date(departure_date));
					
					var newdate = new Date(departure_date);
					newdate.setDate(newdate.getDate() - 1)
					var nd = new Date(newdate);
					console.log("subtracted date is"+nd);
					console.log(new Date(nd));
					$("#quantity3").datepicker('setDate', new Date(nd));
				
	              }
					
				}
				
				
				
				
				if(yr==1)
					{
					console.log("INSIDE MONTH");
					
					var mont1=$("#mon").val();
					
					console.log("months inside else:"+mont1);
					
					
					var quantity2=$("#quantity2").val();
					console.log("quantity2 inside if"+quantity2);
					
					var formatdate=toDate(quantity2);
					console.log("format inside if date"+formatdate);
					
					
					var final2=new Date(formatdate);
					
					
					

				 console.log("INSIDE YEAR BEFORE CHANGE:"+final2);
				 
				 
				 if($("#quantity2").val()!='')    //arrival checking
	              {
				 
					
					var departure_date = final2.setMonth( final2.getMonth( ) + parseInt(mont1) );
					
					console.log(" new departure_date:"+new Date(departure_date));
					
					//$("#quantity3").datepicker('setDate', new Date(departure_date));
					
					var newdate = new Date(departure_date);
					newdate.setDate(newdate.getDate() - 1)
					var nd = new Date(newdate);
					console.log("subtracted date is"+nd);
					console.log(new Date(nd));
					$("#quantity3").datepicker('setDate', new Date(nd));
				
	              }
					
					}
				
				
				
				
				$("#dur_type").change(function(){			// year or month selection		
						
					var yr=$("#dur_type").val();
					console.log("YEAR:"+yr);
					
					if(yr == 0 )							// year selected
					{
						
						
						
						var quantity2=$("#quantity2").val();
						console.log("quantity2 inside if"+quantity2);
						
						var formatdate=toDate(quantity2);
						console.log("format inside onchange year date"+formatdate);
						
						
						var final3=new Date(formatdate);
						
						
						
						console.log("Year in months:"+mont);
						var totalmonths=mont*12;						//year to months	
						console.log("total months:"+totalmonths);
						
						 console.log("INSIDE YEAR NEW EXPIRY DATE:"+final3);
							
						 
						 if($("#quantity2").val()!='')    //arrival checking
			              {
						 
						 
							var departure_date = final3.setMonth( final3.getMonth( ) + parseInt(totalmonths) );
							
							console.log(" new departure_date:"+new Date(departure_date));
							
							//$("#quantity3").datepicker('setDate', new Date(departure_date));
							
							var newdate = new Date(departure_date);
							newdate.setDate(newdate.getDate() - 1)
							var nd = new Date(newdate);
							console.log("subtracted date is"+nd);
							console.log(new Date(nd));
							$("#quantity3").datepicker('setDate', new Date(nd));
							
							console.log(new Date(departure_date));
									
			              }
								
							function toDate(from) {
								console.log("From Date is :"+from);
								var splitted_date = from.split("-");
								var new_date = splitted_date[0]+"/"+splitted_date[1]+"/"+splitted_date[2];
								//return new Date(from[2], from[1] - 1, from[0]);
								return new_date;
					}
								
								
					}
					if(yr == 1)				// month selected
					{
						console.log("month selected");
									
						console.log("MONT"+mont);
						
						
						var quantity2=$("#quantity2").val();
						console.log("quantity2 inside if"+quantity2);
						
						var formatdate=toDate(quantity2);
						console.log("format inside onchange month date"+formatdate);
						
						
						var final4=new Date(formatdate);
											
						

						 console.log("INSIDE MOTH NEW EXPIRY DATE:"+final);
						 
						 
						 if($("#quantity2").val()!='')    //arrival checking
			              {
						 
							
	                      var departure_date = final4.setMonth( final4.getMonth( ) + parseInt(mont) );
							
							console.log(" new departure_date:"+new Date(departure_date));
							
							//$("#quantity3").datepicker('setDate', new Date(departure_date));
							
							var newdate = new Date(departure_date);
							newdate.setDate(newdate.getDate() - 1)
							var nd = new Date(newdate);
							console.log("subtracted date is"+nd);
							console.log(new Date(nd));
							$("#quantity3").datepicker('setDate', new Date(nd));
							
							
							console.log(new Date(departure_date));
									
								
								
							function toDate(from) {
								console.log("From Date is :"+from);
								var splitted_date = from.split("-");
								var new_date = splitted_date[0]+"/"+splitted_date[1]+"/"+splitted_date[2];
								//return new Date(from[2], from[1] - 1, from[0]);
								return new_date;
					}
			              }		
					}
						
				})
				
			})
			
		
		}
	
	
	
	
	/**********************************************************/
	

		//closing of if
	
})





/*document.getElementById("bt").onclick(function(){
	
	window.location.reload(false);
	
	
});
*/



   
/*jQuery(document).ready(function($){
	console.log("Ready of visa_no");
	
	//Autocomplete visa_number List
	$( "#in" ).autocomplete({
	      source: function( request, response ) {
	    	  console.log("search"+request);
	    	 console.log(request.term);
	        $.ajax({
	        	type: "post",
	      		  url: "/visa/visa_pass_no",
	      		  cache: false,    
	      		  data:'search_val=' + request.term,
	          success: function( data ) {
	        	  console.log("emty");
	        	  console.log("dataas"+data);
	            response( data );
	          }
	        });
	      },
	     
	    });
	
});
*/


jQuery(document).ready(function($){

	
	
	console.log("passport change function");
	//cutting starts
	
	$("#passportno").on('change', function(e){	//arrival date
		$('#pre_submit').attr('disabled','disabled');
		console.log("inside on pass change");
		var pass = $(this).val();
		console.log("pass"+pass);
		//alert("for active visa checking");
		
				//bancheck();
				// passcheck();
				 
				 
				 //AJAX FOR BAN CHECK STARTS
				 

					$.ajax({
						type:"POST",
						url:"/visa/visa/CheckingBanConditions",     /* check_passnumber    CheckPassNoandAppending*/
						data:{pass:pass},
						success:function(data){
							
//							alert("CheckingBanConditions")
								if(data.black=="yes"){
									
									 swal({
										  title: "Applicant Blacklisted!",
										 /* text: "You will not be able to recover this file!",*/
										  type: "info",
										  showCancelButton: false,
										  confirmButtonColor: "#DD6B55",
										  confirmButtonText: "Ok",
										  cancelButtonText: "No, cancel!",
										  closeOnConfirm: false,
										  closeOnCancel: false
										},
										function(isConfirm){
										  if (isConfirm) {
											  swal.close();
											  e.preventDefault();
											    window.location.href="/visa/visa/applynew";
											  
											
										  }
										});
									
									
									
									
								}else if(data.deport=="yes"){
									
									swal({
										  title: "Applicant Deported!",
										 /* text: "You will not be able to recover this file!",*/
										  type: "info",
										  showCancelButton: false,
										  confirmButtonColor: "#DD6B55",
										  confirmButtonText: "Ok",
										  cancelButtonText: "No, cancel!",
										  closeOnConfirm: false,
										  closeOnCancel: false
										},
										function(isConfirm){
										  if (isConfirm) {
											  swal.close();
											  e.preventDefault();
											    window.location.href="/visa/visa/applynew";
											  
											
										  }
										});
									
									
									
								}else if(data.ban=="yes"){
									
									
										swal({
											  title: "Applicant Travelbanned!",
											 /* text: "You will not be able to recover this file!",*/
											  type: "info",
											  showCancelButton: false,
											  confirmButtonColor: "#DD6B55",
											  confirmButtonText: "Ok",
											  cancelButtonText: "No, cancel!",
											  closeOnConfirm: false,
											  closeOnCancel: false
											},
											function(isConfirm){
											  if (isConfirm) {
												  swal.close();
												  e.preventDefault();
												    window.location.href="/visa/visa/applynew";
												  
												
											  }
											});
										
										
										
								}
								
								
								else{
									
									
								//ban check start
									
									$.ajax({
										type:"POST",
										url:"/visa/visa/CheckActiveVisa",      
										data:{pass:pass},
										success:function(data){
											
											
//											console.log("RETURNED DATA IS"+data.first_name);
//											 alert("mcmcmcmxmxmxxmxm:::"+JSON.stringify(data));
											if(data.length>0)
											{
												
												 for ( var i = 0, len=data.length; i < len; ++i) {
														
											         var user = data[i];
											         var is_expired=user.is_expired;
											        
											    	 var expiry = moment(user.expiry_date*1000).format('DD-MMM-YYYY');

											         
												 }
												
												
												 swal({
													  title: "Active Visa Exists!" +
													  		"\n "+ 
													  		"Expire On:"+expiry,
													//  text: "You will not be able to recover this file!",
													  type: "info",
													  showCancelButton: false,
													  confirmButtonColor: "#DD6B55",
													  confirmButtonText: "Ok",
													  cancelButtonText: "",
													  closeOnConfirm: false,
													  closeOnCancel: false
													},
												 
												
												  		
													function(isConfirm){
													  if (isConfirm) {
														  e.preventDefault();
														
														  window.location.href="/visa/visa/applynew";
														 
													  } 
													  
													  else {
														 
														  swal.close();
														  e.preventDefault();
														
														   window.location.href="/visa/visa/applynew";
														    
														    
													  }
													 
													  
													});
												
											
										}/*else{*/
											
											
							   
									
									//AJAX FOR GETTING PASSPORT DATA STARTS
											else{
												$.ajax({
													type:"POST",
													url:"/visa/visa/CheckingPassportInUse",     /* check_passnumber    CheckPassNoandAppending*/
													data:{pass:pass},
													success: function(data){
														  console.log("Eligible Response is :"+data);
													
														  if(data==true){
																 swal({
																	  title: "Passport is in another Visa Processing!",
																	 /* text: "You will not be able to recover this file!",*/
																	  type: "info",
																	  showCancelButton: true,
																	  confirmButtonColor: "#DD6B55",
																	  confirmButtonText: "Return to list",
																	  cancelButtonText: "Cancel!",
																	  closeOnConfirm: false,
																	  closeOnCancel: false
																	},
																	function(isConfirm){
																	  if (isConfirm) {
																		 
																		 swal.close();
																		 window.location.href="/visa/visa/listapplications";

																		
																	  } else {
																		 
																		  swal.close();
																		  e.preventDefault();
																		    //swal("Cancelled", "returnig :)", "error");
																		    window.location.href="/visa/visa/applynew";
																	  }
																	});
																
																
																
															}
														  else
															  
															  {
															  

																
																$.ajax({
																	type:"POST",
																	url:"/visa/visa/CheckPassNoandAppending",     /* check_passnumber    CheckPassNoandAppending*/
																	data:{pass:pass},
																	success:function(data){
																		
																		console.log("RETURNED DATA IS"+data.surname);
																		
																		if(data!='')
																		{
																			
																			 swal({
																				  title: "Passport Number Already Exists!",
																				 /* text: "You will not be able to recover this file!",*/
																				  type: "info",
																				  showCancelButton: true,
																				  confirmButtonColor: "#DD6B55",
																				  confirmButtonText: "Get Data",
																				  cancelButtonText: "No, cancel!",
																				  closeOnConfirm: false,
																				  closeOnCancel: false
																				},
																				function(isConfirm){
																				  if (isConfirm) {
																					  //e.preventDefault();
																					 // var id = $(this).attr('id');
																					 //alert("inside new"+data);
																					// swal.close();
																					  showpass(data);
																					  $('#pre_submit').removeAttr('disabled');
																					
																				  } else {
																					 
																					  swal.close();
																					  e.preventDefault();
																					    //swal("Cancelled", "returnig :)", "error");
																					    window.location.href="/visa/visa/applynew";
																				  }
																				});
																			
																		
																	}else{
																		$('#pre_submit').removeAttr('disabled');
																	}
																		
																	
																	}
																	
																	
																})
																
															
															  
															  }
														  
														  
														  
														  
															
															
															

														  
														  
														  
														  }
													
													
												})//last
			
												
											}

									
									//AJAX FOR GETTING PASSPORT DATA ENDS
									
								//}
								
						}
						
						
					})
				
				 
				//AJAX FOR BAN CHECK ENDS
				 
				 
				 
			}
				
			
			}
						
						
						
						
			
			
		})//first ajax
		
		
		
		
		
		
		function showpass(data)
				{
					console.log("inside show data"+data.first_name);
					// for ( var i = 0, len=data.length; i < len; ++i) {
					console.log("inside show data");
				       var user = data;
				         console.log("RETURNED DATA IS"+user.first_name);
				         var snam=user.sur_name;
				         console.log("first name:"+snam);
				         console.log("revid"+user.rev_id);
				         var fname=user.first_name;
				         var mname=user.middle_name;
				         var add=user.address;
				         console.log("address"+add);
				         var gndr=user.gender;
				         var nation=user.country_name;
				        // alert(nation);
				         var code=user.nationality;
				         var em=user.email;			
				        //alert(em);
				         var ph=user.phone;
				         var dob=user.dob;
				         var dob_new="";
				         if(dob !=null && dob !== undefined){
					     var dob_new = moment(new Date(dob)).format('DD-MMM-YYYY');
				         }
				         
                         var pass_issueddate=user.passport_issueddate;
                         var pass_expirydate=user.passport_expirydate;
                         var pass_issue="";
                         var pass_expiry="";
                          if(pass_issueddate != null && pass_issueddate !== undefined){
     				         pass_issue = moment(new Date(pass_issueddate)).format('DD-MMM-YYYY');
                          } 
                          if(pass_expirydate != null && pass_expirydate !== undefined){
     				          pass_expiry = moment(new Date(pass_expirydate)).format('DD-MMM-YYYY');

                          }
				        // alert("issue for"+pass_issue);
                        // alert("expiry for"+pass_expiry);

				         //alert(dob_new);
				         $("#emailid").val(em);				   
				         $("#quantity").val(ph);
				         $("#pass_issue_f").val(pass_issue);
				         $("#pass_expiry_f").val(pass_expiry);
				         $("#sname").val(user.sur_name);
				         $("#fname").val(user.first_name);
				         $("#mname").val(user.middle_name);
				         $("#addr").val(user.address);
				         $("#gendr").val(user.gender);
				         $("#nationality").val(nation);
				         $("#nationality_code").val(code);
				         $("#revid").val(user.rev_id);
				         $("#dob").val(dob_new);
				         
					// }
					 //swal('hide');
					 swal.close();
				
				
				}
					
	
					
					
function isVisainProcess(){
	//alert("inside function");
	var isVisaInProcess="";

	$.ajax({
		type:"POST",
		url:"/visa/visa/CheckingPassportInUse",     /* check_passnumber    CheckPassNoandAppending*/
		data:{pass:pass},
		success: function(response){
			  console.log("Eligible Response is :"+response);
			isVisaInProcess = response;
			 // console.log("Eligible Response after assign :"+eligible);
		
			  },
			  error: function(){      
			 //  alert('Error while request.. eligible check');
			  }
		
		
	})

	console.log("returning"+isVisaInProcess);
	return isVisaInProcess;
	
	
}					
					
//function calls

					
					
					
					
					
//ban function call strts
//var banresult=checkbanns(pass);				
//alert("ban function"+banresult.black)					


/*if(banresult.black=="yes"){
	
	 swal({
		  title: "Applicant Blacklisted!",
		  text: "You will not be able to recover this file!",
		  type: "info",
		  showCancelButton: false,
		  confirmButtonColor: "#DD6B55",
		  confirmButtonText: "Ok",
		  cancelButtonText: "No, cancel!",
		  closeOnConfirm: false,
		  closeOnCancel: false
		},
		function(isConfirm){
		  if (isConfirm) {
			  swal.close();
			  e.preventDefault();
			    window.location.href="/visa/visa/applynew";
			  
			
		  }
		});
	
	
	
	
}else if(banresult.deport=="yes"){
	
	swal({
		  title: "Applicant Deported!",
		  text: "You will not be able to recover this file!",
		  type: "info",
		  showCancelButton: false,
		  confirmButtonColor: "#DD6B55",
		  confirmButtonText: "Ok",
		  cancelButtonText: "No, cancel!",
		  closeOnConfirm: false,
		  closeOnCancel: false
		},
		function(isConfirm){
		  if (isConfirm) {
			  swal.close();
			  e.preventDefault();
			    window.location.href="/visa/visa/applynew";
			  
			
		  }
		});
	
	
	
}else if(banresult.ban=="yes"){
	
		swal({
			  title: "Applicant Travelbanned!",
			  text: "You will not be able to recover this file!",
			  type: "info",
			  showCancelButton: false,
			  confirmButtonColor: "#DD6B55",
			  confirmButtonText: "Ok",
			  cancelButtonText: "No, cancel!",
			  closeOnConfirm: false,
			  closeOnCancel: false
			},
			function(isConfirm){
			  if (isConfirm) {
				  swal.close();
				  e.preventDefault();
				    window.location.href="/visa/visa/applynew";
				  
				
			  }
			});
		
		
		
}

else{
	
	//alert("else");
	//var active=checkActive(pass);
	alert("active"+active);

	if(active.length>0)
	{
		 for ( var i = 0, len=active.length; i < len; ++i) {
				
	         var user = active[i];
	         var is_expired=user.is_expired;
	    	 var expiry = moment(new Date(user.expiry_date)).format('DD-MMM-YYYY');

	         
		 }
		
		
		 swal({
			  title: "Active Visa Exists new!" +
			  		"\n "+ 
			  		"Expire On:"+expiry,
			//  text: "You will not be able to recover this file!",
			  type: "info",
			  showCancelButton: false,
			  confirmButtonColor: "#DD6B55",
			  confirmButtonText: "Ok",
			  cancelButtonText: "",
			  closeOnConfirm: false,
			  closeOnCancel: false
			},
		 
		
		  		
			function(isConfirm){
			  if (isConfirm) {
				  e.preventDefault();
				
				  window.location.href="/visa/visa/applynew";
				 
			  } 
			  
			  else {
				 
				  swal.close();
				  e.preventDefault();
				
				   window.location.href="/visa/visa/applynew";
				    
				    
			  }
			 
			  
			});
		
	
}
	
	else{
		
		//alert("calling get data");
		//var data=getData(pass)
		 console.log("show data"+data);

		//alert("getdata"+data.first_name);
		
		if(data!='')
		{
			alert("inside if");
			 swal({
				  title: "Passport Number Already Exists!",
				  text: "You will not be able to recover this file!",
				  type: "info",
				  showCancelButton: true,
				  confirmButtonColor: "#DD6B55",
				  confirmButtonText: "Get Data",
				  cancelButtonText: "No, cancel!",
				  closeOnConfirm: false,
				  closeOnCancel: false
				},
				function(isConfirm){
				  if (isConfirm) {
					  //e.preventDefault();
					 // var id = $(this).attr('id');
					 //alert("inside new function"+data);
					// swal.close();
					  showpass(data);
					  
					 //alert("dataaaaa" +data.first_name);
					
						 //swal('hide');
						// swal.close();
					  
					  
					 // swal.close();
					  
					
				  } else {
					 
					  swal.close();
					  e.preventDefault();
					    //swal("Cancelled", "returnig :)", "error");
					    window.location.href="/visa/visa/applynew";
				  }
				});
			
		
	}

		
     

		
		
		
		
		
	}
	
	
	
	
}*/



//ban function call ends

					
//Defining functions
	
					
					
//ban checking function start					
function checkbanns(pass){
var bancondition="";
	$.ajax({
		type:"POST",
		url:"/visa/visa/CheckingBanConditions",     /* check_passnumber    CheckPassNoandAppending*/
		  async: false, 
		data:{pass:pass},
		  success: function(response){
			  //console.log("Eligible Response is :"+response);
			  bancondition = response;
			 // console.log("Eligible Response after assign :"+eligible);
		
			  },
			  error: function(){      
			 //  alert('Error while request.. eligible check');
			  }
	
	})
	return bancondition;
	
}

//ban checking ends

//active visa check function starts

function checkActive(pass){
    var active="";
	$.ajax({
		type:"POST",
		url:"/visa/visa/CheckActiveVisa",    
		  async: false, 
		data:{pass:pass},
		success:function(response){
			
		
			active=response;
			
			//console.log("RETURNED DATA IS"+data.first_name);
			
		}
		})
		
		return active;
	
	
}

//active visa check function ends

//getdata function call starts

function getData(pass){

var data="";
$.ajax({
	type:"POST",
	url:"/visa/visa/CheckPassNoandAppending",     /* check_passnumber    CheckPassNoandAppending*/
	  async: false, 
	data:{pass:pass},
	success:function(response){
		
		data=response;
		console.log("RETURNED DATA new"+data);
		
					
	
	}
	
	
})

return data;
}

//getdata function call ends
					
					
	

	})//onchange closing
	
	
	
	
	
	
	
	
	
	
})
	
	
	
	


jQuery(document).ready(function(){
		
	
	
		
		$("hide").click(function(){
			
			console.log("hiding");
			
			$("hide1").hide();
			
		
		
		})
		
		//
		
		
		var dep_date=$("#depdate").val();
		//alert("dep_date:"+dep_date);
		//var expdate=new Date(dep_date);
		//alert(expdate);
		//var depart_date=dep_date.format('dd-mmm-yyyy');
		//var depart_date=moment(new Date(dep_date)).format('DD-MMM-YYYY');
		//alert(depart_date);
		 //$("#quantity3").val(dep_date);
		 $("#quantity3").datepicker('setDate',dep_date);
		 //document.getElementById('quantity3').value = dep_date; 
		 
		
	})
	

	function notification(passNumber){
	
	$.ajax({
		type:"POST",
		url:"/visa/visa/CheckingBanConditions",     /* check_passnumber    CheckPassNoandAppending*/
		data:{pass:passNumber},
		success:function(data){
					
				if(data.black=="yes"){
					document.getElementById('notificationStatus').innerHTML="Applicant Blacklisted!";  
					
				}else if(data.deport=="yes"){
					document.getElementById('notificationStatus').innerHTML="Applicant Deported!";

					
				}else if(data.ban=="yes"){
					document.getElementById('notificationStatus').innerHTML="Applicant Travelbanned!";
		
				}
				else{
					document.getElementById('notificationStatus').innerHTML="Applicant Free To Travel!";
				}
}
		
})//first ajax
}


	
