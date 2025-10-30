jQuery(document).ready(function($) {
	
/*****************************************************************************/	
	 $(".delete_passenger").click(function(e){
		 
			var p_id = $(this).attr('data-id');
			//alert("spnsr id:"+sp_id);
			 swal({
				  title: "Delete Passenger",
				  type: "info",
				  showCancelButton: true,
				  confirmButtonColor: "#DD6B55",
				  confirmButtonText: "Yes",
				  cancelButtonText: "No",
				  closeOnConfirm: false,
				  closeOnCancel: false
				},
				function(isConfirm){
					  if (isConfirm) {
						  $.ajax({
								type:"GET",
								url:"/visa/arrival/passenger/delete",
								data: {id:p_id},
								success: function(data)
								{
									console.log("activated"+data);
									//alert("activated"+data);
								}
							})
							 swal("Deleted!", "", "success");
							//window.location.href = "/visa/admin/list/deactivated";
						  location.reload();
					  }
					  else {
						  swal.close();
						   location.reload();
							//window.location.href = "/visa/admin/list/deactivated";
					  }
		 })
	
	 })
	
	
//Direct immigration excel validation	
	
	$("#upload").click(function(e) { // bCheck is a input type button
    var fileName = $("#upld_value").val();

 if(fileName == null || fileName == undefined || fileName == '')
	 {
	 e.preventDefault();
	 var reson="Please select file"
			$("#err").empty().append(reson);
	 }

});
/********************Deleteion in sponsor**********************/
	 $(".delete_sponsor").click(function(e){
		 
			var sp_id = $(this).attr('data-id');
			//alert("spnsr id:"+sp_id);
			 swal({
				  title: "Delete Sponsor",
				  type: "info",
				  showCancelButton: true,
				  confirmButtonColor: "#DD6B55",
				  confirmButtonText: "Yes",
				  cancelButtonText: "No",
				  closeOnConfirm: false,
				  closeOnCancel: false
				},
				function(isConfirm){
					  if (isConfirm) {
						  $.ajax({
								type:"GET",
								url:"/visa/admin/addsponsor/delete",
								data: {id:sp_id},
								success: function(data)
								{
									console.log("activated"+data);
									//alert("activated"+data);
								}
							})
							 swal("Deleted!", "", "success");
							//window.location.href = "/visa/admin/list/deactivated";
						  location.reload();
					  }
					  else {
						  swal.close();
						   location.reload();
							//window.location.href = "/visa/admin/list/deactivated";
					  }
		 })
	 })
/********************User Deletion****************************/
	 $(".delete_user").click(function(e){
		 
			var u_id = $(this).attr('data-id');
			//alert("spnsr id:"+u_id);
			 swal({
				  title: "Delete User",
				  type: "info",
				  showCancelButton: true,
				  confirmButtonColor: "#DD6B55",
				  confirmButtonText: "Yes",
				  cancelButtonText: "No",
				  closeOnConfirm: false,
				  closeOnCancel: false
				},
				function(isConfirm){
					  if (isConfirm) {
						  $.ajax({
								type:"GET",
								url:"/visa/admin/users/delete",
								data: {id:u_id},
								success: function(data)
								{
									console.log("activated"+data);
									//alert("activated"+data);
								}
							})
							 swal("Deleted!", "", "success");
							//window.location.href = "/visa/admin/list/deactivated";
						  location.reload();
						 // swal.close();
					  }
					  else {
						  swal.close();
						   location.reload();
							//window.location.href = "/visa/admin/list/deactivated";
					  }
		 })
	
	 })
/********************Deletion of flight details***********************/	
	 $(".delete_flight").click(function(e){
		 
			var f_id = $(this).attr('data-id');
			//alert("spnsr id:"+f_id);
			 swal({
				  title: "Do you want to delete?",
				  type: "info",
				  showCancelButton: true,
				  confirmButtonColor: "#DD6B55",
				  confirmButtonText: "Yes",
				  cancelButtonText: "No",
				  closeOnConfirm: false,
				  closeOnCancel: false
				},
				function(isConfirm){
					  if (isConfirm) {
						  $.ajax({
								type:"GET",
								url:"/visa/admin/flight/delete",
								data: {id:f_id},
								success: function(data)
								{
									console.log("activated"+data);
									//alert("activated"+data);
								}
							})
							 swal("Deleted!", "", "success");
							//window.location.href = "/visa/admin/list/deactivated";
						  location.reload();
						  //swal.close();
					  }
					  else {
						  swal.close();
						   location.reload();
							//window.location.href = "/visa/admin/list/deactivated";
					  }
		 })
	 })
/********************Deletion of visatypes***********************/	
	 $(".delete_visatype").click(function(e){
		 
			var vt_id = $(this).attr('data-id');
			//alert("spnsr id:"+vt_id);
			 swal({
				  title: "Do you want to delete?",
				  type: "info",
				  showCancelButton: true,
				  confirmButtonColor: "#DD6B55",
				  confirmButtonText: "Yes",
				  cancelButtonText: "No",
				  closeOnConfirm: false,
				  closeOnCancel: false
				},
				function(isConfirm){
					  if (isConfirm) {
						  $.ajax({
								type:"GET",
								url:"/visa/admin/visatypes/delete",
								data: {id:vt_id},
								success: function(data)
								{
									console.log("activated"+data);
									//alert("activated"+data);
								}
							})
							 swal("Deleted!", "", "success");
							//window.location.href = "/visa/admin/list/deactivated";
						  location.reload();
						  //swal.close();
					  }
					  else {
						  swal.close();
						   location.reload();
							//window.location.href = "/visa/admin/list/deactivated";
					  }
		 })
	 })
/********************Deactivation of visa********************/
	
	 $(".logo_deactivate").click(function(e){
		 
			var visa_number = $(this).attr('data-id');
			 swal({
				  title: "Deactivate Visa",
				  type: "info",
				  showCancelButton: true,
				  confirmButtonColor: "#DD6B55",
				  confirmButtonText: "Yes",
				  cancelButtonText: "No",
				  closeOnConfirm: false,
				  closeOnCancel: false
				},
				function(isConfirm){
					  if (isConfirm) {
						  $.ajax({
								type:"POST",
								url:"/visa/admin/deactivate/visa/submit",
								data: { visa_number:visa_number},
								success: function(data)
								{
									console.log("activated"+data);
									 location.reload();
								}
							})
							 swal("Deactivated!", "", "success");
							//window.location.href = "/visa/admin/list/deactivated";
					  }
					  else {
						  swal.close();
						   location.reload();
							//window.location.href = "/visa/admin/list/deactivated";
					  }
		 })
	 })
	 
	 $(".logo_click").click(function(e){
			var id = $(this).attr('data-id');
			 swal({
				  title: "Activate Visa",
				  type: "info",
				  showCancelButton: true,
				  confirmButtonColor: "#DD6B55",
				  confirmButtonText: "Yes",
				  cancelButtonText: "No",
				  closeOnConfirm: false,
				  closeOnCancel: false
				},
				function(isConfirm){
					  if (isConfirm) {
						  $.ajax({
								type:"POST",
								url:"/visa/admin/activate/visa",
								data: { visa_id: id },
								success: function(data)
								{
									console.log("activated"+data);
								}
							})
							 swal("Activated!", "", "success");
							window.location.href = "/visa/admin/list/deactivated";
					  }
					  else {
						  swal.close();
						  // window.location.href="/visa/visa/applynew";
						   //location.reload();
							window.location.href = "/visa/admin/list/deactivated";
					  }
		 })
	 })
	// visa number auto-populate
	$( "#deactivate_visanum" ).autocomplete({
	      source: function( request, response ) {
	        $.ajax({
	        	type: "post",
	      		  url: "/visa/admin/visanumber",
	      		  cache: false,    
	      		  data:'search_val=' + request.term,
	          success: function( data ) {
	        	  response( data );
	          }
	        });
	      },
	 });
	 
	 $( ".auto_visa" ).autocomplete({
	      source: function( request, response ) {
	        $.ajax({
	        	type: "post",
	      		  url: "/visa/admin/visanumber",
	      		  cache: false,    
	      		  data:'search_val=' + request.term,
	          success: function( data ) {
	        	  response( data );
	          }
	        });
	      },
	 });
	 
	 
	 /*************Renewal deactivation*************/
	 $("#filter_submit").click(function(e){
		var status= $("#filter_status").val();
		 var officer=$("#filter_officer").val();
		 if(status=='' || officer ==''){
			 $("#botherror").show();
		 }else{
			 $("#botherror").hide();
		 }
		 if(status !='' && officer !=''){
			 var url="/visa/visa/searchResult/listapplications/"+status+"/"+officer; 
	   		 window.location.href = url;
		 }
	 })
	var visa_no=$('#in').val();
	var visaid=$('#search_visaid').val();
	var passid=$('#search_passid').val();
	//6 month notification for reevidence page
	  $(".passvalidation_rev").change(function(event) {
		  $("#in").val(visa_no);
		//alert("new expiry change function");
		var pass_issueddate=$("#pass_issue").val();
		var pass_expirydate=$("#pass_expiry").val();
		//alert(pass_expirydate);
		var today=new Date();
		//var pass_issueddate=today;
		
		if(pass_expirydate !=''){
			//alert(new Date());
			//alert(today);
		$.ajax({
			type:"post",
			url:"/visa/visa/MonthDifference",
			cache:false,
			data:{ param1: pass_issueddate, param2: pass_expirydate},
			success:function(data){
				//alert("return"+data); param1: pass_issueddate,
				console.log(data);
				if(data<6){
					 swal({
						  title: "Passport Validity Less Than 6 Months" +
						  		"\n "+ 
						  		"Expire Within "+data+" Months",
						  type: "info",
						  showCancelButton: true,
						  confirmButtonColor: "#DD6B55",
						  confirmButtonText: "Proceed",
						  cancelButtonText: "Cancel",
						  closeOnConfirm: false,
						  closeOnCancel: false
						},
						function(isConfirm){
							  if (isConfirm) {
								  event.preventDefault();
								  swal.close();
							  } 
							  else {
								  swal.close();
								  // window.location.href="/visa/visa/applynew";
								   //location.reload();
									window.location.href = "/visa/visa/search_back/"+visa_no+"?visaid="+visaid+"&passid="+passid;
							  }
				});
		     }
	         }
		});
		}
	})
	
	//6 month validation for direct immigration entry
	  $(".passvalidation_directimmi").change(function(event) {
		  
		var pass_issueddate=$("#pass_issue").val();
		var pass_expirydate=$("#pass_expiry").val();
		//alert(pass_expirydate);
		var today=new Date();
		//var pass_issueddate=today;
		if(pass_expirydate !=''){
			//alert(new Date());
			//alert(today);
		$.ajax({
			type:"post",
			url:"/visa/visa/MonthDifference",
			cache:false,
			data:{ param1: pass_issueddate, param2: pass_expirydate},
			success:function(data){
				//alert("return"+data); param1: pass_issueddate,
				console.log(data);
				if(data<6){
					 swal({
						  title: "Passport Validity Less Than 6 Months" +
						  		"\n "+ 
						  		"Expire Within "+data+" Months",
						  type: "info",
						  showCancelButton: true,
						  confirmButtonColor: "#DD6B55",
						  confirmButtonText: "Proceed",
						  cancelButtonText: "Cancel",
						  closeOnConfirm: false,
						  closeOnCancel: false
						},
						function(isConfirm){
							  if (isConfirm) {
								  event.preventDefault();
								  swal.close();
							  } 
							  else {
								  swal.close();
								  window.location.href="/visa/arrival/directimmigration";

							  }
				});
		     }
	         }
		});
		}
	})

	//6 month validation for direct visa entry

	  $(".validation_directentry").change(function(event) {
		  
		var pass_issueddate=$("#pass_issue").val();
		var pass_expirydate=$("#pass_expiry").val();
		//alert(pass_expirydate);
		var today=new Date();
		//var pass_issueddate=today;

		if(pass_expirydate !=''){
			//alert(new Date());
			//alert(today);
		$.ajax({
			type:"post",
			url:"/visa/visa/MonthDifference",
			cache:false,
			data:{ param1: pass_issueddate, param2: pass_expirydate},
			success:function(data){
				//alert("return"+data); param1: pass_issueddate,
				console.log(data);
				if(data<6){
					 swal({
						  title: "Passport Validity Less Than 6 Months" +
						  		"\n "+ 
						  		"Expire Within "+data+" Months",
						  type: "info",
						  showCancelButton: true,
						  confirmButtonColor: "#DD6B55",
						  confirmButtonText: "Proceed",
						  cancelButtonText: "Cancel",
						  closeOnConfirm: false,
						  closeOnCancel: false
						},
						function(isConfirm){
							  if (isConfirm) {
								  event.preventDefault();
								  swal.close();
							  } 
							  else {
								  swal.close();
								  window.location.href="/visa/visa/visaentry";
							  }
				});
		     }
	         }
		});
		}
	})
	
	$(".datepicker_expi").datepicker({
		changeMonth: true,
        changeYear: true,
        dateFormat: 'dd-M-yy',
        clickInput:true,
        minDate: 0,
	});
	//alert("type"+type1);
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
							  // $("#flight_date").html("");
							// $('#flight_num').find('option').remove();
							// $("#flight_num").append("<option value='"+flightnum+"' >'"+flightnum+"'</form:option> ");
			  $.each(response, function(index, key) {
				//  $("#flight_num").append("<option value='"+ key.flight_no +"' >"+ key.flight_no +"</form:option>");
				 console.log(key.flight_no );
			  })
			  },
			  error: function(){      
			  // alert('Error while request..');
			  }
	})
//if end
	//get flight list incoming
	$("#type_pass").on('change', function(e){	//arrival date
		console.log("inside on pass change");
		var type1 = $(this).val();
										// alert("type"+type1);
										//alert("incoming");
	  var type="hello";
        if(type1==1){
       $.ajax({
			  type: "post",
			  url: "/visa/visa/getFlightListIncoming",
			  cache: false,
			  cache: false, 
			  data:{"visa_type":type},
			  success: function(response){
				  console.log("urekaa"+response);
				  //$("#flight_date").html("");
				  $('#flight_num').find('option').remove();
					 $("#flight_num").append("<option value='' >Select Flight No.</form:option> ");
				  $.each(response, function(index, key) {
					  $("#flight_num").append("<option value='"+ key.flight_no +"' >"+ key.flight_no +"</form:option>");
					 console.log(key.flight_no );
				  })
				  },
				  error: function(){      
				  // alert('Error while request..');
				  }
		})
	}//if end
        
        if(type1==2){
        	
            $.ajax({
     			  type: "post",
     			  url: "/visa/visa/getFlightListOutgoing",
     			  cache: false,
     			  cache: false, 
     			  data:{"visa_type":type},
     			  success: function(response){
     				  console.log("urekaa"+response);
     				  //$("#flight_date").html("");
     				  $('#flight_num').find('option').remove();
     					 $("#flight_num").append("<option value='' >Select Flight No.</form:option> ");
     				  $.each(response, function(index, key) {
     					  $("#flight_num").append("<option value='"+ key.flight_no +"' >"+ key.flight_no +"</form:option>");
     					 console.log(key.flight_no );
     				  })
     				  },
     				  error: function(){      
     				  // alert('Error while request..');
     				  }
     		})
     	}
	 })
	//direct immigration validation
$("#direct_submit").click(function(e){
		
		var passno=$("#arrival_passportno").val();
		//var visanum=$("#visa_num").val();
		var sname=$("#sname").val();
		var fname=$("#fname").val();
		var dob=$("#dob").val();
		var gendr=$("#gendr").val();
		var statuss=$("#statuss").val();
		var type_pass=$("#type_pass").val();
		var flight_num=$("#flight_num").val();
		var officer=$("#officer").val();
		var remarks=$("#remarks").val();
		var nationality = $("#nationality").val();
		var countryname = $("#countryname").val();
		var pass_issueddate=$("#pass_issue").val();
		var pass_expirydate=$("#pass_expiry").val();
		if(pass_issueddate ==''){
			e.preventDefault();
			$("#pass_issue_error").show();
		}else{
			$("#pass_issue_error").hide();
		}
		//pass_expiry_date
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
					if(pass_issueddate == pass_expirydate ||new Date(date1).getTime()< new Date(date2).getTime() || pass_expirydate == date){	
			e.preventDefault();
				$("#pass_expiry_invalid_error").show();
			}else{
				$("#pass_expiry_invalid_error").hide();
			}
		}
		
		var today=new Date();
		var date = moment(new Date(today)).format('DD-MMM-YYYY');
		var date2 = moment(new Date(pass_issueddate)).format('DD-MMM-YYYY');
		var date1 = moment(new Date(pass_expirydate)).format('DD-MMM-YYYY');
		
		if(pass_issueddate !='' && pass_expirydate !=''){
			//alert("inside not null");
			//if(pass_issueddate == pass_expirydate || date1 < date2 || pass_expirydate == date){
				if(pass_issueddate == pass_expirydate ||new Date(date1).getTime()< new Date(date2).getTime() || pass_expirydate == date){	

				e.preventDefault();
				$("#pass_expiry_invalid_error").show();
			}else{
				$("#pass_expiry_invalid_error").hide();

			}
		}
		
		if(passno ==''){
			e.preventDefault();
			 $("#pass_error").show();
		 }else{
				$("#pass_error").hide();
			}
		/*if(visanum ==''){
			e.preventDefault();
			 $("#visa_error").show();
		 }else{
				$("#visa_error").hide();
			}*/
		
		if(sname ==''){
			e.preventDefault();
			 $("#sname_error").show();
		 }else{
				$("#sname_error").hide();
			}
		
		if(fname ==''){
			e.preventDefault();
			 $("#fname_error").show();
		 }else{
				$("#fname_error").hide();
			}
		
		if(dob ==''){
			e.preventDefault();
			 $("#dob_error").show();
		 }else{
				$("#dob_error").hide();
			}
		
		if(gendr =='no'){
			e.preventDefault();
			 $("#gendr_error").show();
		 }else{
				$("#gendr_error").hide();
			}
		
		if(statuss =='select'){
			e.preventDefault();
			 $("#statuss_error").show();
		 }else{
				$("#statuss_error").hide();
			}
		if(type_pass ==''){
			e.preventDefault();
			 $("#type_pass_error").show();
		 }else{
				$("#type_pass_error").hide();
			}
		
		if(flight_num ==''){
			e.preventDefault();
			 $("#flight_num_error").show();
		 }else{
				$("#flight_num_error").hide();
			}
		
		if(flight_num ==''){
			e.preventDefault();
			 $("#flight_num_error").show();
		 }else{
				$("#flight_num_error").hide();
			}
		
		
        if(nationality=='' || countryname==''){
			 
			 e.preventDefault();
			 $("#countrycode_error").hide();
			 $("#nation_name_error").hide();
			 $("#botherror").show();
		 }
			 else{
				 $("#countrycode_error").hide();
				 $("#nation_name_error").hide();
				 $("#botherror").hide(); 
				 
			 }
	})
	
	
	$( "#countryname").autocomplete({
		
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
		            $("#nationality").val(data.country_code);
		          }
		        });
	      },
	     
	    });
	
	
	
	/*$( "#countryname" ).change(function(){
		alert("chnged");
		if (!$(this).val()) {
			$('input#nationality').val('');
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
	            $("#nationality").val(data.country_code);
	          }
	        });
			
		}
	
	})*/
	
	
	$("#quantity11").keypress(function(e)  {   
		//if the letter is not digit then display error and don't type anything    
		if (e.which != 8 && e.which != 0 &&(e.which>=97 || e.which<=122 || e.which>=65 || e.which<=90))
		{        //display error message            
			return false;    
		} 
		});
	
	$("#quantity12").keypress(function(e)  {   
		//if the letter is not digit then display error and don't type anything    
		if (e.which != 8 && e.which != 0 &&(e.which>=97 || e.which<=122 || e.which>=65 || e.which<=90))
		{        //display error message            
			return false;    
		} 
		});
	
	$("#deport_lettterissued_date").keypress(function(e)  {   
		//if the letter is not digit then display error and don't type anything    
		if (e.which != 8 && e.which != 0 &&(e.which>=97 || e.which<=122 || e.which>=65 || e.which<=90))
		{        //display error message            
			return false;    
		} 
		});
	
	$("#deportation_date").keypress(function(e)  {   
		//if the letter is not digit then display error and don't type anything    
		if (e.which != 8 && e.which != 0 &&(e.which>=97 || e.which<=122 || e.which>=65 || e.which<=90))
		{        //display error message            
			return false;    
		} 
		});
	
	$("#travelban_request").keypress(function(e)  {   
		//if the letter is not digit then display error and don't type anything    
		if (e.which != 8 && e.which != 0 &&(e.which>=97 || e.which<=122 || e.which>=65 || e.which<=90))
		{        //display error message            
			return false;    
		} 
		});
	
	$("#travel_banneddate").keypress(function(e)  {   
		//if the letter is not digit then display error and don't type anything    
		if (e.which != 8 && e.which != 0 &&(e.which>=97 || e.which<=122 || e.which>=65 || e.which<=90))
		{        //display error message            
			return false;    
		} 
		});
	
	$("#removal_date").keypress(function(e)  {   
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
	
	//country filter

	$( ".input-sm" ).autocomplete({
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
	      }
	});
	
	/*$("#edit_user").on("click",function(e){
		alert("clicked");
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
		
	})
	*/
	
	$("#search_button_con").on("click",function(e){
		var param=$(".input-sm").val();
		//alert("param"+param);
		if(param ==''){
			e.preventDefault();
			 $("#search_error").show();
		 }else{
				$("#search_error").hide();
				window.location.href="/visa/admin/getCountrylist/"+param;
			}
	})
	$("#all").on("click",function(){
		//alert("all");
		window.location.href="/visa/admin/allcountries";
	})
	//ADD COUNTRY VALIDATION

	$("#country_code").on('change', function(e){	//arrival date
		console.log("inside on pass change");
		var pass = $(this).val();
		console.log("pass"+pass);
		//alert("for code checking");
		$.ajax({
			type:"POST",
			url:"/visa/admin/CheckCountryCodeExists",      
			data:{country_code:pass},
			success:function(data){
				//alert(data);
				console.log("RETURNED DATA IS"+data);
				
				if(data){
					 swal({
						  title: "Country Code Already Exists!",
						//  text: "You will not be able to recover this file!",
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
							  e.preventDefault();
							
							  window.location.href="/visa/admin/countries/add/country";
						  } 
						});
			}else{
			}
			}
		});
	});
				
			
	
	
	$("#country_name").on('change', function(e){	//arrival date
		console.log("inside on pass change");
		var pass = $(this).val();
		console.log("pass"+pass);
		//alert("for active visa checking");
		$.ajax({
			type:"POST",
			url:"/visa/admin/CheckCountryNameExists",      
			data:{country_name:pass},
			success:function(data){
				//alert(data);
				console.log("RETURNED DATA IS"+data);
				
				if(data){
					
					
					 swal({
						  title: "Country Name Already Exists!",
						//  text: "You will not be able to recover this file!",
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
							  e.preventDefault();
							  window.location.href="/visa/admin/countries/add/country";
						  } 
						});
			}else{
			}
			}
		});
	});
				
	//removing black listing
	
	
	        $("#chkPassport").click(function () {
	        	
	            if ($(this).is(":checked")) {
	                $("#dvPassport").show();
	                $("#normal").hide();
	                $("#update_blacklist").hide();
	            } else {
	                $("#dvPassport").hide();
	                $("#update_blacklist").show();
	                $("#normal").show();
	            }
	        });
	   
	$("#remove_black").click(function(e){
		
		//alert("clicked");
        var check = document.getElementById("chkPassport").checked;
       // alert(check)
        if(check==true){
        	var passnumm=$("#bk_passport_num").val();
   		 var coun_try=$("#countryname").val();
   		 var nationa_lity=$("#nationality").val();
   		 var sur_name=$("#surname").val();
   		 var first_name=$("#firstName").val();
   		 var middl_name=$("#middleName").val();
   		 var for_removal=$("#for_removal").val();
   		 var reason=$("#reason").val();
   		 
   		 if(passnumm ==''){
			 e.preventDefault();
		 $("#passport_num_error").show();
		 }else{
				$("#passport_num_error").hide();
			}
   		 if(coun_try ==''){
			 e.preventDefault();
		 $("#nation_name_error").show();
		 }else{
				$("#nation_name_error").hide();
			}
   		 if(sur_name ==''){
			 e.preventDefault();
		 $("#name_error").show();
		 }else{
				$("#name_error").hide();
			}
   		 if(first_name ==''){
			 e.preventDefault();
		 $("#first_name_error").show();
		 }else{
				$("#first_name_error").hide();
			}
   		 if(for_removal ==''){
			 e.preventDefault();
		 $("#date_error").show();
		 }else{
				$("#date_error").hide();
			}
   		 if(reason ==''){
			 e.preventDefault();
		 $("#reason_error").show();
		 }else{
				$("#reason_error").hide();
			}
   		
        	//alert("inside check");
        	 var removal_date = $("#removal_date").val();
    		 if(removal_date ==''){
    			 e.preventDefault();
    		 $("#removedate_error").show();
    		 }else{
    				$("#removedate_error").hide();
    			}
    		 var removal_reason = $("#removal_reason").val();
    		 if(removal_reason ==''){
    			 e.preventDefault();
    		 $("#removal_reason_error").show();
    		 }else{
    				$("#removal_reason_error").hide();
    			}
        	
        }
		/*var id = $(this).attr('data-id');
		var black=true;
		var file= $("#removal_file").val();
		alert("file"+file);
		var oMyForm = new FormData();
		  oMyForm.append("file", file);
		 
        $.ajax({
    		type: "post",
     		url: "/visa/admin/blacklisted/edit/preview/submit/"+id,
     		 data: oMyForm,
     	    dataType: 'text',
     	    processData: false,
     	    contentType: false,
     		success: function( data ) {
     			 console.log(data);
     			 alert("data"+data);
     			 $("#countryname").val(data.country_name);
     			 $("#nationality").val(data.nationality);
     			 $("#surname").val(data.sur_name);
     			 $("#firstName").val(data.first_name);
     			 $("#middleName").val(data.middle_name);
     	    }
    	})
        */
        

	})
	
	/********************Director signature and designation*********************/
	$('#role_div').hide();
	
	$("#roles").on('change',function(e){
		var role_value = $(this).val();
		//alert("role:"+role_value);
		
		if(role_value == 5)
			{
			//alert(role_value);
			$('#role_div').show();
			//$('#role_di').show();
			}
		else
			{
			$('#role_div').hide();
			//$('#role_di').hide();
			}
	})
	
	$( window ).load(function() {
  // Run code
		//alert("started");
		var rval=$("#roles").val();
		if(rval == 5)
		{
		//alert(role_value);
		$('#role_div').show();
		}
	else
		{
		$('#role_div').hide();
		}
		
		
		
		/*$("#roles").on('change',function(e){
			var role_value = $(this).val();
			//alert("role:"+role_value);
			
			if(role_value == 5)
				{
				//alert(role_value);
				$('#role_di').show();
				}
			else
				{
				$('#role_di').hide();
				}
		})
		*/
});
	
	
	
	/******************Add User Validation*******************/
	var _URL = window.URL || window.webkitURL;
				$("#director_signature").change(function (e) {
				    var file, img;
				   var filename=$("#director_signature").val();
				   if ((/\.(png|jpeg|jpg|bmp)$/i).test(filename)){
		            	//alert('Invalid file format'); 
		                 	//swal("Invalid file format!")
		                 	//e.preventDefault();
		                 	//return false;
		                 	 if ((file = this.files[0])) {
		 				    	//alert(filename);
		 				        img = new Image();
		 				        img.onload = function () {
		 				        	
		 				          //  alert(this.width + " " + this.height);
		 				            if(this.width != 100 || this.height != 100){
		 				            	swal({
		 									  title: "Please upload an image of size 100 x 100 px",
		 									  type: "info",
		 									  showCancelButton: false,
		 									  confirmButtonColor: "#DD6B55",
		 									  confirmButtonText: "Ok",
		 									  cancelButtonText: "",
		 									  closeOnConfirm: false,
		 									  closeOnCancel: false	  
		 				            	})
		 				            	 //if ((/\.(gif|mp4|mp3|flv|avi|wmv|mov|movie|pdf|doc|docx)$/i).test(file)) {      
		 				                 	
		 				            	$("#director_signature").val('');
		 								}
		 				        };
		 				        img.src = _URL.createObjectURL(file);
		 				    }
		                 	}
				   else
					   {
					   swal("Invalid file format!")
					   $("#director_signature").val('');
	                 	e.preventDefault();
	                 	return true; 
					   }
				});
	$("#create_user").click(function(e)
			{
				var uname=$('#name').val();
				if(uname=='')
					{
					e.preventDefault();
					$('#uname_error').show();
					}
				else
					{
					$('#uname_error').hide();
					}
				var mail=$('#emailid').val();
				if(!ValidateEmail(mail)){
					e.preventDefault();
					$('#email_error').show();
					}
				else
				{
				$('#email_error').hide();
				}
				var pass=$('#pswd').val();
				if(pass==''){
					e.preventDefault();
					$('#pass_error').show();
				}
				else
				{
				$('#pass_error').hide();
				}
				
				
				var role_value=$('#roles').val();
				//alert("role in validation:"+role_value);
				var sig=$("#director_signature").val();
				//alert(sig);
				var desi=$('#designation').val();
				//alert("desi:"+desi);
				if(role_value == 5)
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
							
			})
	
	/*$(document).ready(function(){
 var imgWidth = $('#director_signature').width();
 var imgHeight = $('#director_signature').height();
 if(imgWidth > 100 || imgHeight > 100){
 alert('Your image is too big, it must be less than 200x400');
}
});*/
	 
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
	/*function ValidateSize(file) {
        var FileSize = file.files[0].size / 1024 / 1024; // in MB
        if (FileSize > 2) {
            alert('File size exceeds 2 MB');
           // $(file).val(''); //for clearing with Jquery
        } else {

        }
    }*/
	
	//black validation
	 $("#save").click(function(e){
		 //alert("clicked");
		 
		 var travelban_request = $("#travelban_request").val();
		/* if(travelban_request ==''){
			 e.preventDefault();
		 $("#travelban_requestdate_error").show();
		 }else{
				$("#travelban_requestdate_error").hide();
			}*/
		 
		 var dob_ddate = $("#quantity12").val();
		/* if(dob_ddate ==''){
			 e.preventDefault();
		 $("#black_dob_error").show();
		 }else{
				$("#black_dob_error").hide();
			}*/
		 
		 //black listed date
		 var blacklisted_ddate = $("#quantity11").val();
		 if(blacklisted_ddate ==''){
			 e.preventDefault();
		 $("#black_date_error").show();
		 }else{
				$("#black_date_error").hide();
			}
		 
		 
		 var travel_banneddate = $("#travel_banneddate").val();
		 if(travel_banneddate ==''){
			 e.preventDefault();
		 $("#travelbanneddate_error").show();
		 }else{
				$("#travelbanneddate_error").hide();
			}
		 
		 
		 
		 var deport_lettterissued_date = $("#deport_lettterissued_date").val();
		/* if(deport_lettterissued_date ==''){
			 e.preventDefault();
		 $("#letter_date_error").show();
		 }else{
				$("#letter_date_error").hide();
			}*/
		 
		 
		 var deportation_date = $("#deportation_date").val();
		 if(deportation_date ==''){
			 e.preventDefault();
		 $("#deportation_date_error").show();
		 }else{
				$("#deportation_date_error").hide();
			}
		 
		 var pass = $("#bk_passport_num").val();
		 if(pass ==''){e.preventDefault();
		 $("#passport_num_error").show();
		 }else{
				$("#passport_num_error").hide();
			}
		 
		 var nationality = $("#nationality").val();
		/* alert("nati"+nationality);
		 if(nationality == '')
		 {
			 e.preventDefault();
			 $("#countrycode_error").show();
			 }else{
					$("#countrycode_error").hide();
				}*/
		 var countryname = $("#countryname").val();
		/* if(countryname == '')
		 {
			 e.preventDefault();
			 $("#nation_name_error").show();
			 }else{
					$("#nation_name_error").hide();
				}*/
		 
		 if(nationality=='' || countryname==''){
			 
			 e.preventDefault();
			 $("#countrycode_error").hide();
			 $("#nation_name_error").hide();
			 $("#botherror").show();
		 }
			 else{
				 $("#countrycode_error").hide();
				 $("#nation_name_error").hide();
				 $("#botherror").hide(); 
				 
			 }
			 
			 
		 
		 var surname = $("#surname").val();
		/* if(surname == '')
		 {
			 e.preventDefault();
			 $("#name_error").show();
			 }else{
					$("#name_error").hide();
				}*/
		 
		 var firstName = $("#firstName").val();
		 /*if(firstName == '')
		 {
			 e.preventDefault();
			 $("#first_name_error").show();
			 }else{
					$("#first_name_error").hide();
				}*/
		
		 
		 var reason = $("#reason").val();
		 if(reason == '')
		 {
			 e.preventDefault();
			 $("#reason_error").show();
			 }else{
					$("#reason_error").hide();
				}
		 
		 
		 
		
	 })
	 
	
	
	
	$( "#bk_passport_num" ).autocomplete({
	      source: function( request, response ) {
	        $.ajax({
	        	type: "post",
	      		  url: "/visa/admin/passportnumber",
	      		  cache: false,    
	      		  data:'search_val=' + request.term,
	          success: function( data ) {
	        	  response( data );
	          }
	        });
	      },
	 });



$("#bk_passport_num").change(function(){
	 var value = $(this).val();
	 console.log(value);
		var id = $(this).attr('data-id');
		//alert("data id"+id);
	 
		$.ajax({
			type:"POST",
			url:"/visa/visa/CheckingBanConditions",     /* check_passnumber    CheckPassNoandAppending*/
			data:{pass:value},
			success:function(data){
				
				if(id=="black"){
					if(data.black=="yes"){
						
						 swal({
							  title: "Passport Already Blacklisted!",
							 /* text: "You will not be able to recover this file!",*/
							  type: "info",
							  showCancelButton: false,
							  confirmButtonColor: "#DD6B55",
							  confirmButtonText: "Cancel",
							  cancelButtonText: "No, cancel!",
							  closeOnConfirm: false,
							  closeOnCancel: false
							},
							function(isConfirm){
							  if (isConfirm) {
								  swal.close();
								    window.location.href="/visa/admin/blacklisted";
							  }
							});
						
						
						
					}else{
						check(value);
						}	
					}else if(id=="deport"){
						if(data.deport=="yes"){

						swal({
							  title: "Passport Already Deported!",
							 /* text: "You will not be able to recover this file!",*/
							  type: "info",
							  showCancelButton: false,
							  confirmButtonColor: "#DD6B55",
							  confirmButtonText: "Cancel",
							  cancelButtonText: "No, cancel!",
							  closeOnConfirm: false,
							  closeOnCancel: false
							},
							function(isConfirm){
							  if (isConfirm) {
								  swal.close();
								    window.location.href="/visa/admin/deported";
								  
								
							  }
							});
						
						}else{
							check(value);
							}	
						
					}else if(id=="ban"){
						
						if(data.ban=="yes"){
						
							swal({
								  title: "Passport Already Travelbanned!",
								 /* text: "You will not be able to recover this file!",*/
								  type: "info",
								  showCancelButton: false,
								  confirmButtonColor: "#DD6B55",
								  confirmButtonText: "Cancel",
								  cancelButtonText: "No, cancel!",
								  closeOnConfirm: false,
								  closeOnCancel: false
								},
								function(isConfirm){
								  if (isConfirm) {
									  swal.close();
									    window.location.href="/visa/admin/travelbaned";
									  
									
								  }
								});
							
						}else{
							check(value);
						}	
							
					}
					
	}
});
			
});

function check(value){
$.ajax({
	type: "post",
		url: "/visa/admin/getpassportdetails",
		cache: false,
		data:{passportNumber : value},
		success: function( data ) {
			 console.log(data);
			 $("#countryname").val(data.country_name);
			 $("#nationality").val(data.nationality);
			 $("#surname").val(data.sur_name);
			 $("#firstName").val(data.first_name);
			 $("#middleName").val(data.middle_name);
			 $("#gendr").val(data.gender);
			 $("#quantity12").val(moment(new Date(data.dob)).format('DD-MMM-YYYY'));
	    }
})

}

//6 month notification
  $("#pass_expiry_f").change(function(event) {
	//alert("Work change function");
	var pass_issueddate=$("#pass_issue_f").val();
	var pass_expirydate=$("#pass_expiry_f").val();
	//alert(pass_expirydate);
	var today=new Date();
	//var pass_issueddate=today;

	
	if(pass_expirydate !=''){
		//alert(new Date());
		//alert(today);
	$.ajax({
		type:"post",
		url:"/visa/visa/MonthDifference",
		cache:false,
		data:{ param1: pass_issueddate, param2: pass_expirydate},
		success:function(data){
			//alert("return"+data); param1: pass_issueddate,
			console.log(data);
			if(data<6){
				 swal({
					  title: "Passport Validity Less Than 6 Months" +
					  		"\n "+ 
					  		"Expire Within "+data+" Months",
					  type: "info",
					  showCancelButton: true,
					  confirmButtonColor: "#DD6B55",
					  confirmButtonText: "Proceed",
					  cancelButtonText: "Cancel",
					  closeOnConfirm: false,
					  closeOnCancel: false
					},
					function(isConfirm){
						  if (isConfirm) {
							  event.preventDefault();
							  swal.close();
						  } 
						  else {
							  swal.close();
							   window.location.href="/visa/visa/applynew";
						  }
			});
		
		
	     }
	
	
         }
	});
	
	}

})




$("#passenger_document").click(function(event){
	event.preventDefault();
	var documentName = $("#ban_document").val();
	var extension = documentName.split('.').pop();
	if(extension == 'png' || extension == 'jpg' || extension == 'jpeg'){
		/*$("#passenger_document_append").html("").append("<img " +
				" src='/visa/resources/images/'"+documentName+"' alt='No Image Found'/>");*/
		
		//		$("#passenger_document_append").html("").append('<img src="http://203.98.227.242/visa/resources/images/'+documentName+'" alt="No Image Found" width="800" height="400">');

		$("#passenger_document_append").html("").append('<img src="/visa/resources/images/'+documentName+'" alt="No Image Found" width="800" height="400">');
		 
	}
	if(extension == 'pdf'){
		$("#passenger_document_append").html("").append("<object width='800' height='450' data='/visa/resources/images/"+documentName+"'></object> ");
	}
	if(extension == 'doc' || extension =='docx' || extension == 'odt'){
		$("#passenger_document_append").html("").append('<a href="/visa/resources/images/'+documentName+'"><img src="visa/resources/images/download3.png" class="img-thumbnail" alt="" width="800" height="450"></a>');
	}
})


/******************************Blacklist Documents*********************************/

$("#blacklist_view_document").click(function(event){
	event.preventDefault();
	var documentName = $("#blacklist_view_doc").val();
	var extension = documentName.split('.').pop();
	if(extension == 'png' || extension == 'jpg' || extension == 'jpeg'){
		/*$("#passenger_document_append").html("").append("<img " +
				" src='/visa/resources/images/'"+documentName+"' alt='No Image Found'/>");*/
		
		$("#blacklist_view_document_append").html("").append('<img src="/visa/resources/images/'+documentName+'" alt="No Image Found" width="800" height="450">');
		 
	}
	if(extension == 'pdf'){
		$("#blacklist_view_document_append").html("").append("<object width='800' height='450' data='/visa/resources/images/"+documentName+"'></object> ");
	}
	if(extension == 'doc' || extension =='docx' || extension == 'odt'){
		$("#blacklist_view_document_append").html("").append('<a href="/visa/resources/images/'+documentName+'"><img src="/visa/resources/images/download3.png" class="img-thumbnail" alt="" width="800" height="450"></a>');
	}
})

		/************Removal Documents**********/

$("#blacklist_document").click(function(event){
	event.preventDefault();
	var documentName = $("#blacklist_doc").val();
	//alert("value:"+documentName);
	var extension = documentName.split('.').pop();
	if(extension == 'png' || extension == 'jpg' || extension == 'jpeg'){
		/*$("#passenger_document_append").html("").append("<img " +
				" src='/visa/resources/images/'"+documentName+"' alt='No Image Found'/>");*/
		
		$("#blacklist_document_append").html("").append('<img  src="/visa/resources/images/'+documentName+'" alt="No Image Found" width="800" height="450" >');
		 
	}
	if(extension == 'pdf'){
		$("#blacklist_document_append").html("").append("<object width='800' height='450' data='/visa/resources/images/"+documentName+"'></object> ");
	}
	if(extension == 'doc' || extension =='docx' || extension == 'odt'){
		$("#blacklist_document_append").html("").append('<a href="/visa/resources/images/'+documentName+'"><img src="/visa/resources/images/download3.png" class="img-thumbnail" alt="" width="800" height="450"></a>');
	}
})



/************************************Deport Documents*****************************************/

$("#deport_view_document").click(function(event){
	event.preventDefault();
	var documentName = $("#deport_view_doc").val();
	//alert("value:"+documentName);
	var extension = documentName.split('.').pop();
	if(extension == 'png' || extension == 'jpg' || extension == 'jpeg'){
		/*$("#passenger_document_append").html("").append("<img " +
				" src='/visa/resources/images/'"+documentName+"' alt='No Image Found'/>");*/
		
		$("#deport_view_document_append").html("").append('<img src="/visa/resources/images/'+documentName+'" alt="No Image Found"  width="800" height="450">');
		 
	}
	if(extension == 'pdf'){
		$("#deport_view_document_append").html("").append("<object width='800' height='450' data='/visa/resources/images/"+documentName+"'></object> ");
	}
	if(extension == 'doc' || extension =='docx' || extension == 'odt'){
		$("#deport_view_document_append").html("").append('<a href="/visa/resources/images/'+documentName+'"><img src="/visa/resources/images/download3.png" class="img-thumbnail" alt="" height="450" width="800" ></a>');/*style="max-width: inherit;"*/
	}
})

				/************Removal Documents**********/

$("#deport_document").click(function(event){
	event.preventDefault();
	var documentName = $("#deport_doc").val();
	//alert("value:"+documentName);
	var extension = documentName.split('.').pop();
	if(extension == 'png' || extension == 'jpg' || extension == 'jpeg'){
		/*$("#passenger_document_append").html("").append("<img " +
				" src='/visa/resources/images/'"+documentName+"' alt='No Image Found'/>");*/
		
		$("#deport_document_append").html("").append('<img src="/visa/resources/images/'+documentName+'" alt="No Image Found" width="800" height="450">');
		 
	}
	if(extension == 'pdf'){
		$("#deport_document_append").html("").append("<object width='800' height='450' data='/visa/resources/images/"+documentName+"'></object> ");
	}
	if(extension == 'doc' || extension =='docx' || extension == 'odt'){
		$("#deport_document_append").html("").append('<a href="/visa/resources/images/'+documentName+'"><img src="/visa/resources/images/download3.png" class="img-thumbnail" alt="" width="800" height="450"></a>');
	}
})


/***************************TravelBan Documents********************************/

$("#travelban_view_document").click(function(event){
	event.preventDefault();
	var documentName = $("#travelban_view_doc").val();
	//alert("value:"+documentName);
	var extension = documentName.split('.').pop();
	if(extension == 'png' || extension == 'jpg' || extension == 'jpeg'){
		/*$("#passenger_document_append").html("").append("<img " +
				" src='/visa/resources/images/'"+documentName+"' alt='No Image Found'/>");*/
		
		$("#travelban_view_document_append").html("").append('<img src="/visa/resources/images/'+documentName+'" alt="No Image Found" width="800" height="450">');
		 
	}
	if(extension == 'pdf'){
		$("#travelban_view_document_append").html("").append("<object width='800' height='450' data='/visa/resources/images/"+documentName+"'></object> ");
	}
	if(extension == 'doc' || extension =='docx' || extension == 'odt'){
		$("#travelban_view_document_append").html("").append('<a href="/visa/resources/images/'+documentName+'"><img src="/visa/resources/images/download3.png" class="img-thumbnail" alt="" width="800" height="450"></a>');
	}
})


				/************Removal Documents**********/

$("#travelban_document").click(function(event){
	event.preventDefault();
	var documentName = $("#travelban_doc").val();
	//alert("value:"+documentName);
	var extension = documentName.split('.').pop();
	if(extension == 'png' || extension == 'jpg' || extension == 'jpeg'){
		/*$("#passenger_document_append").html("").append("<img " +
				" src='/visa/resources/images/'"+documentName+"' alt='No Image Found'/>");*/
		
		$("#travelban_document_append").html("").append('<img src="/visa/resources/images/'+documentName+'" alt="No Image Found" width="800" height="450">');
		 
	}
	if(extension == 'pdf'){
		$("#travelban_document_append").html("").append("<object width='800' height='450' data='/visa/resources/images/"+documentName+"'></object> ");
	}
	if(extension == 'doc' || extension =='docx' || extension == 'odt'){
		$("#travelban_document_append").html("").append('<a href="/visa/resources/images/'+documentName+'"><img src="/visa/resources/images/download3.png" class="img-thumbnail" alt="" width="800" height="450"></a>');
	}
})

 

//Hide danger on load
$("#search_error").hide();
//search_error
//Validation Search Box while Submitting for Search
$("#searchBtn").click(function(event){
	//Get two values
	var searchValue = $("#table_filter").val();
	var filterBy  = $("#filterBy").val();
	console.log("Search Value is :"+searchValue);
	console.log("Filter By is :"+filterBy);
	if(searchValue.length ==0){
		//alert("search value cannot be Empty");
		$("#search_error").show();
		event.preventDefault();
	}
	if(filterBy == "none" || filterBy == "None"){
		//alert("Please choose any value for Filter")
		$("#search_error").show();
		event.preventDefault();
	}
	
})

//arrival edit
$("#edit_arrival").click(function(e){
	//e.preventDefault();
	var type_value=$('#type_pass_pre').val();
	//alert("type value:"+type_value);
	var type_pass=type_value;
	var flightnum=$('#flight_num').val();
	//alert("flight num:"+flightnum);
	
	if(type_value=='Incomming') 
		  {
		 // alert("inside new ;")
		 
		  var type="hello";
	   $.ajax({
			  type: "post",
			  url: "/visa/visa/getFlightListIncoming",
			  cache: false,
			  cache: false, 
			  data:{"visa_type":type},
			  success: function(response){
				  console.log("urekaa"+response);
				

				// alert("inside ajax"+flightnum);
				 
				  
				  //$("#flight_date").html("");
				  $('#flight_num').find('option').remove();
					 $('#flight_num').append("<option value='hellooo' >helloooo</form:option> ");
					  
				  
				  
				  /*$.each(response, function(index, key) {
					 
					//  $("#flight_num").append("<option value='"+ key.flight_no +"' >"+ key.flight_no +"</form:option>");
					 console.log(key.flight_no );
					  
				  })*/
				 
				  },
				  error: function(){      
				  // alert('Error while request..');
				  }
		})
		  }
	  
	  if(type_value=='Outgoing') 
	  {
	  
	 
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
			  $('#flight_num').find('option').remove();
				 $("#flight_num").append("<option value='' >Select Flight No.</form:option> ");
				  
			  
			  
			  $.each(response, function(index, key) {
				 
				  $("#flight_num").append("<option value='"+ key.flight_no +"' >"+ key.flight_no +"</form:option>");
				 console.log(key.flight_no );
				  
			  })
			 
			  },
			  error: function(){      
			  // alert('Error while request..');
			  }
	})
	  }
	goBack();
})

function goBack() {
  window.history.back(-1)
}



 });

jQuery(document).ready(function($){
	var viewdate=$("#viewpassengerdate").val();
	//alert(viewdate);
	if(viewdate!= null)
		{
		
		
	var date= viewdate.split(' ')[0];
	//alert(date);
	var from = date.split("-");
	 var f = new Date(from[0], from[1]-1, from[2]);
	var date_string = f.getDate() + "-" + f.toString().split(" ")[1] + "-" + f.getFullYear();
	//$("#viewdatevalue").datepicker_view('setDate',date_string);
	//alert(date_string);
	$("#viewdatevalue").val(date_string);
		}
});
