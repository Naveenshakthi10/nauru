jQuery("document").ready(function($){
	
	  $("#radioCheck input:radio").click(function() {

		    
		    if ($(this).val() == '1') {
		    	$("#vehicle_reg_no").val("")
		    	$("#hiddenVehicle").show();
//		        $(".disable").removeAttr("disabled");
		            }
		    else if ($(this).val() == '0') {
//		        $(".form-control-disable").attr("disabled", "disabled");  
//		    	$("#vehicle_reg_no").val("Didn't select currently registered as a private vehicle");
		    	$("#vehicle_reg_no").val("");
		    	$("#hiddenVehicle").hide();
		    	$("#currentPermit_approveAppName").val("");
//		    	$(".disable").attr('disabled', true);
		    	
		    	 $(".wrap").css('opacity', '.2'); 
		            }
		    
		   });
//		  $("input:radio:first").prop("checked", true).trigger("click");
		  


//$("input[type=radio]:radio").click(function () {
//    if ($(this).val() == 'yes') {
//        $(".form-control-disable").removeAttr("disabled");
//            }
//    else if ($(this).val() == 'no') {
//        $(".form-control-disable").attr("disabled", "disabled");       
//            }
//});     
	  
	
	
//	------------------------------------------------------------------------------------------
	
//	var ph=$(this).closest('tr').find('.list_status').attr('id');
//	
//	var num = $(this).val();
//
//	
//	var id = $(this).attr('id');
//	
//	var $row = $(this).closest("tr"); // Find the row
//	
//	var s1 = $row.find(".v1").text();
//	
	
//	---------------------------------------------------------------------------------------------
	
	
	
	$('.validdate').datepicker({ format: 'dd-M-yyyy', showOn: 'none' });
	$('#reggdate').datepicker('setDate', new Date());

	//$('#reggdate').datepicker('remove');
	
	var ress=function (request, response) {
        $.ajax({
            url: '/utilities/get/latest/plateNumber',
            type: "GET",
            data: {key: request.term},
            success: function (data) {
                response($.map(data, function (el) {
               	 
                    return {         	
                   		 label: el,
	                     value: el						 
                    };
                }));
            }
        });
   };
  
 
	
	//var max_fields      = 6;
	var x =($("#arraySize").val() !== undefined ? $("#arraySize").val():0);
/*	var temp= [99,9,8,7,6,5,4,3,2,1];
if($("#arraySize").val() !== 'undefined'){
	for(i=0;i<x;i++){
		temp.pop()
	}
}   console.log("AAAAAAAAAaaaaa"+x)
   console.log(temp)*/
	$("#add_vehicle").click(function(e){
		e.preventDefault();

		 
		//  if(x < max_fields){
			 var idx= ++x; //text box increment            
//	          var idx=temp.pop();
//	          if(idx==99){
//	          	idx=10;
//	          }
	       
	      
	          var indx = x-1;
	          var inputField1 ='<div class="form-group rentalfield" id="rentalfield_'+idx+'">'+  
		    	'<input type="hidden"  value="" id="app_'+idx+'" class="rentalvid form-control" autofocus="autofocus"/ >'+

			    '<div class="col-sm-2 col-xs-9 ">'+
		    	'<input type="text" placeholder="Plate No" value="" id="plateno_'+idx+'" class="rentalplateno form-control" autofocus="autofocus"/ >'+
			    '</div>'+

			    '<div class="col-sm-3 col-xs-9 nation_name">'+
			    	'<input type="text" placeholder="Owner Name" id="rentalowner_'+idx+'" class="rentalowner form-control" readonly/ >'+
			    '</div>'+
			    '<div class="col-sm-2 col-xs-3 nation_code">'+
		    	'<input type="text" placeholder="Vehicle Make" id="rentalmake_'+idx+'" class="rentalmake form-control" readonly/ >'+
			    '</div>'+

			    
			    '<div class="col-sm-2 col-xs-1 nation_code" >'+
		    	'<input type="text" placeholder="Vehicle Model" id="rentalmodel_'+idx+'" class="rentalmodel form-control" readonly/ >'+

		       '</div>'+
		       '<div class="col-sm-2 col-xs-1" ">'+
		    	'<input type="text" placeholder="Engine Size" id="rentalcapacity_'+idx+'" class="rentalcapacity form-control" readonly/ >'+

	       '</div>'+ 
			    '<div class="col-sm-1 col-xs-1" id="remove_div_'+idx+'">'+
		             '<a class="remove_item" href="#" id="'+idx+'">'+ 
	        			 '<img id="'+idx+'" src="/images/remove.png" class="img-thumbnail" alt="" width="30" height="30" style="max-width: inherit;">'+
		       		   '</a>'+
		       '</div>'+  
		      
			  '</div>';
		   
		   $("#appendVehicle").append(inputField1);
		    var main = document.getElementById( 'appendVehicle' );
	        [].map.call( main.children, Object ).sort( function ( a, b ) {
	        	//console.log("qwerf");
	            return +a.id.match( /\d+/ ) - +b.id.match( /\d+/ );
	        }).forEach( function ( elem ) {
	            main.appendChild( elem );
	        });
	        
	        $(".rentalplateno").autocomplete({
	        	source:ress,
	        	minLength: 2,
	    	    select: function (event, ui) {
		        this.value = ui.item.value;
		        completefield(ui.item.value,$(this).attr('id').split('_')[1]);
		         event.preventDefault();
		        
		        
		        
		    }
	        });
	        //}
		  }
	);
	
	$("#appendVehicle").on("click",".remove_item", function(e){ //user click on remove text
		e.preventDefault();
		
	    var id_value =$(this).attr('id'); 
	    
	    console.log("id--ssssss---"+id_value);
/*	    
	    if(id_value==10){
	    	$("#rentalfield_"+id_value).remove();
	     
	    	id_value=99;
	    }
	    
	    temp.push(id_value);
	    temp.sort();
	    temp.reverse();*/
	    
	    $("#rentalfield_"+id_value).remove();
	    $(this).parent('div').remove();
	    x--;
//	    if(x==0){
//		$("#hint").hide();
//		}
	  
	});
	
	 $(document).on('change','.rentalplateno',function(e){
		
		 var plateno=$(this).val();
		 var idval=$(this).attr('id').split('_')[1];
		 var error=0;
		
		 $(".rentalplateno").each(function(j){
			 if(plateno==$(this).val() && $(this).attr('id')!='plateno_'+idval){
				
				 swal("Duplicate Plate Number");
				
			 	 $("#plateno_"+idval).val("");
           	     $("#app_"+idval).val("");
  	             $("#rentalowner_"+idval).val("");
  	             $("#rentalmake_"+idval).val("");
  	             $("#rentalmodel_"+idval).val("");
  	             $("#rentalcapacity_"+idval).val("");
				error=1;
				 
			 }
		 });
		 if(error==0){
	     $.ajax({
	            url: '/utilities/get/latest/vehicle',
	            type: "GET",
	            data: {plate:plateno},
	            success: function (data) {
	            console.log(data);
	             //alert(data[0][0])
	             if(data.length<1){
	            	 swal("Plate Number Not Exists");
	            	 $("#plateno_"+idval).val("");
	            	  $("#app_"+idval).val("");
	   	             $("#rentalowner_"+idval).val("");
	   	             $("#rentalmake_"+idval).val("");
	   	             $("#rentalmodel_"+idval).val("");
	   	             $("#rentalcapacity_"+idval).val("");
	             }else{
	             $("#app_"+idval).val(data[0][0]);
	             $("#rentalowner_"+idval).val(data[0][1]);
	             $("#rentalmake_"+idval).val(data[0][2]);
	             $("#rentalmodel_"+idval).val(data[0][3]);
	             $("#rentalcapacity_"+idval).val(data[0][4]);
	             }
	            }
	        });
		 }
	 });
	


	$("#rental_submit,#submit_rental,#rental_submit_renew,#submit_rental_renew").click(function(e){
		$(".errorlabel").empty();
		$(".rentalplateno").css("border",'');
		var owner=$("#ownname").val();
		var middleName=$("#middleName").val();
		var lastName=$("#lastName").val()
		var business=$("#businessname").val();
		var blood =$("#blood").val();
		var gender=$("#gender").val();
		var address=$("#addr").val();
		var phn=$("#quantity").val();
		var license=$("#license").val();
		var startdate=$("#reggdate").val();
		var enddate=$("#valid_date").val();
		var total_fee=$("#total_fee").val();
		var type=$("#typee").val();
		
		
		
		
		var filename = $("#userSignature").val();
//        datax = new FormData();
//        datax.append( 'file', $( '#userSignature' )[0].files[0] );
//         
//        var valuefile=datax;

		
		
//		==========================================================================
		var name_bussiness_transfer=$("#name_bussiness_transfer").val();
		var current_owner_transfer=$("#current_owner_transfer").val();
		var license_no_transfer=$("#license_no_transfer").val();
		var cessation_date_transfer=$("#cessation_date_transfer").val();
		var reason_cessation_transfer=$("#reason_cessation_transfer").val();
		var permit_period_transfer=$("#permit_period_transfer").val();
		var type_changes_permit=$("#type_changes_permit").val();
		var reason_permit=$("#reason_permit").val();
		var details_permit=$("#details_permit").val();
//		==========================================================================
		
		var registerAnyPrivate_Vehicle=$("input[name='registerAnyPrivate_Vehicle']:checked").val();
		
		var vehicle_reg_no=$("#vehicle_reg_no").val();
		var currentPermit_approveAppName=$("#currentPermit_approveAppName").val();

		//		==========================================================================
		
		var application_status=$("input[name='application_status']:checked").val();
	   
		var appVetted_remarks=$("#appVetted_remarks").val();
	    var fee_paid=$("input[name='fee_paid']:checked").val();
	    var decision=$("input[name='decision']:checked").val();
	    var decision_remarks=$("#decision_remarks").val();
		
//		================================================================================
		
		
		var nauru_citizen=$("input[name='nauruCitizen']:checked").val();
		
		var invoiceletter='';
		var invoicenum="";
		var invoice;
		var rental;
		var url="/invoice/generate/custominvoice";
		var payment=[];
		var data;
		var rentalSignature;
		
		var error=0;
//		===========for file
		if(owner==''){
			$("#owwerr").append("Please fill this field");
			error=1;
		}
		if(business==''){
			$("#businessnameerr").append("Please fill this field");
			error=1;
		}
		if(gender==''){
			$("#genderr").append("Please select an option");
			error=1;
		}
		
//			if(blood==''){
//			$("#bloodrr").append("Please select an option");
//			error=1;
//		}
		if(address==''){
			$("#adrerr").append("Please fill this field");
			error=1;
		}
		if(phn==''){
			$("#phnerr").append("Please fill this field");
			error=1;
		}
		if(enddate==''){
			$("#valid_err").append("Please fill this field");
			error=1;
		}
		if(startdate==''){
			$("#regdaterr").append("Please fill this field");
			error=1;
		}
		
		if(registerAnyPrivate_Vehicle==1)
			{
			if(vehicle_reg_no== '')
				{
				$("#vehicle_reg_no_Errorr").append("Please fill this field");
				error=1;
				
				}
			}
		
//		if(license==''){
//			$("#licenseerr").append("Please fill this field");
//			error=1;
//		}
		
//		=======================================================================
		
//		if(registerAnyPrivate_Vehicle=="1")
//			{
//			
//			$("#vehicle_reg_no_Errorr").append("Please fill this field");
//			error=1;
//			}
//		else
//			{
//			}
		
//		=======================================================================
//		if(name_bussiness_transfer==''){
//			$("#bussinessError").append("Please fill this field");
//			error=1;
//		}
		
//		if(current_owner_transfer==''){
//			$("#transferError").append("Please fill this field");
//			error=1;
//		}
		
//		if(license_no_transfer==''){
//			$("#licenseError").append("Please fill this field");
//			error=1;
//		}
		
//		if(cessation_date_transfer==''){
//			$("#cssationError").append("Please fill this field");
//			error=1;
//		}
		
//		if(reason_cessation_transfer==''){
//			$("#cssationReasonError").append("Please fill this field");
//			error=1;
//		}
		
//		if(permit_period_transfer==''){
//			$("#periodTransferError").append("Please fill this field");
//			error=1;
//		}
		
//		if(type_changes_permit==''){
//			$("#changeError").append("Please fill this field");
//			error=1;
//		}
//		
//		if(reason_permit==''){
//			$("#reasonError").append("Please fill this field");
//			error=1;
//		}
//		if(details_permit==''){
//			$("#detailsError").append("Please fill this field");
//			error=1;
//		}
//		
//		if(currentPermit_approveAppName==''){
//			$("#currentPermit_approveAppName_Errorr").append("Please fill this field");
//			error=1;
//		}
//		if(appVetted_remarks==''){
//			$("#appVetted_remarksError").append("Please fill this field");
//			error=1;
//		}
		
//		if(decision_remarks==''){
//			$("#decision_remarksError").append("Please fill this field");
//			error=1;
//		}
		
		
//		==============  for file=========================================================
	/*	var userSignature=$("#userSignature").val();
		var logoImg = $('input[name="file"]').get(0).files[0];
		var postData = JSON.stringify(datax);
		var	 datax = new FormData();
		
		datax.append('file', logoImg);
		datax.append('phnNo',phn);*/
//		=============================================================	
		$(".rentalplateno").each(function(j){
			if($(this).val()==''){
				$(this).css('border',"1px solid red");
				error=1;
			}			
		});
		
		if(x==0){
			swal("Please Add a Vehicle")
		}
	
		if(error==0){
			
			payment.push({'description':"Rental Permit",'fees':total_fee,'quantity':1,'subtotal':total_fee});
			console.log(payment);
			var idss=$(".rentalvid").map(function(i){
				return $(this).val();
			});
	        
//			var rentalInfo={'name_bussiness_transfer':name_bussiness_transfer,'current_owner_transfer':current_owner_transfer,'license_no_transfer':license_no_transfer,'cessation_date_transfer':cessation_date_transfer,'reason_cessation_transfer':reason_cessation_transfer,'permit_period_transfer':permit_period_transfer,'type_changes_permit':type_changes_permit ,'reason_permit':reason_permit ,'details_permit':details_permit}
		    var ownerDetails={'name':owner,'middleName':middleName,'lastName':lastName,'phoneNumber':phn,'gender':gender,'address':address,'bloodGroup':blood,
		    					'name_bussiness_transfer':name_bussiness_transfer,'current_owner_transfer':current_owner_transfer,'license_no_transfer':license_no_transfer,'cessation_date_transfer':cessation_date_transfer,
		    					'reason_cessation_transfer':reason_cessation_transfer,'permit_period_transfer':permit_period_transfer,'type_changes_permit':type_changes_permit ,'reason_permit':reason_permit ,'details_permit':details_permit};

		   
		    invoice={invoiceNum:invoicenum,totalAmount:total_fee,invoiceLetter:invoiceletter,ownerDetails:ownerDetails,customPaymentInfo:payment};  
			data=invoice;
			
			
			if($(this).attr('id')=="rental_submitXX"){ //dummy 
			
				
				$.ajax({
				    url: "/application/userFileUpload",
		            type: "post",
		            cache: false, 
		            enctype: 'multipart/form-data',
			        contentType:false,
			        processData: false,
			        data:datax,
		            success: function (data) {
		            	rentalSignature=data.SignatureName;
		            	
		            	$("#userSignatureData").val(rentalSignature);
		            	
		            }
		        });
				
				
			}
			else if($(this).attr('id')=="submit_rental"){ //for submitting the rentalinfo
				
				var rentalSignature=$("#userSignatureData").val();
				
				invoiceletter=$(".invoice_template_append").html();
				invoicenum = $("#invno").html();
			    invoice={invoiceNum:invoicenum,totalAmount:total_fee,invoiceLetter:invoiceletter,ownerDetails:ownerDetails,customPaymentInfo:payment};  

			    
			    
			    rental={invoice:invoice,ownerId:ownerDetails,startDate:startdate,enddate:enddate,registerAnyPrivate_Vehicle:registerAnyPrivate_Vehicle,vehicle_reg_no:vehicle_reg_no,currentPermit_approveAppName:currentPermit_approveAppName,userSignature:rentalSignature,application_status:application_status,appVetted_remarks:appVetted_remarks,fee_paid:fee_paid,decision:decision,decision_remarks:decision_remarks,licenceNumber:license,businessName:business,type:type,nauruCitizen:nauru_citizen};

				url="/application/new/rentalpermit?ids="+idss.get();
				console.log("1st ="+url);
				data=rental;
				
//				
				
			}
			else if($(this).attr('id')=="submit_rental_renew"){
				
				fee_paid=$("#fee_paid").val();
				application_status=$("#application_status").val();
				var rentalnum=$("#rentalnum").val();
				var previd=$("#previd").val();
				invoiceletter=$(".invoice_template_append").html();
				invoicenum = $("#invno").html();
			    invoice={invoiceNum:invoicenum,totalAmount:total_fee,invoiceLetter:invoiceletter,ownerDetails:ownerDetails,customPaymentInfo:payment};  

			    rental={invoice:invoice,ownerId:ownerDetails,startDate:startdate,enddate:enddate,licenceNumber:license,businessName:business,type:type,nauruCitizen:nauru_citizen,rentalNumber:rentalnum,appVetted_remarks:appVetted_remarks,application_status:application_status};

				url="/renewApplication/renewal/rentalpermit?previd="+previd+"&ids="+idss.get();
				console.log("2nd"+url);
				data=rental;
			}
			$.ajax({
				    url: url,
		            type: "post",
		            cache: false, 
		            contentType: 'application/json',
			        data:JSON.stringify(data),
		            success: function (data) {
		             if(data.status=="1"){
		            	swal({title:"Success",type: "success"}); 
		            	window.location.href='/application/list/rentalapplications';
		             }else if(data.status=="0"){
		            	 swal(data.message);
		             }
		             else{
		         	$(".invoice_template_append").html(data["invoice_table"]);
					$("#rentalInvoice").modal("show");  
		             //alert(data[0][0])
		             }
		            }
		        });
		
		
		}
		
	});
	

	$("#gen_rentalcert").click(function(e) {
		
			var id = $("#rentalid").val();
			
			$(".errorlabel").empty();
			var error=1;
			
			var superVerify = $("#superVerify").val();
			var managerApprove = $("#managerApprove").val();
			
			var decision_remarks = $("#decision_remarks").val();
			if(managerApprove==1 || superVerify==1){
			 if(decision_remarks== '')
				 {
				 $("#decision_remarksError").append("Please fill this field");
				 error=0;
				 }
			}
			
			 
			 if(error==1){
				 var data={managerApprove:managerApprove,superVerify:superVerify,decision_remarks:decision_remarks}
						$.ajax({
							url : '/application/rental/generate/' + id,
							type : "post",
							data: data,

							success : function(data) {

								if (data.status == "1") {

									$("#rental_cert").html(data.certificate);
									$("#rentalModal").show();
								} else if(data.status=="2") {
									
									window.location.href='/application/list/rentalapplications';
									
								}else{
									
								
									swal("Failed");
								}

							}

						});
			 }
					});
	
	
	
	$("#submit_rentalCert").click(function(e){
		e.preventDefault();
		var cert=$("#rental_cert").html();
		
		var id=$("#rentalid").val();
		
		var superVerify = $("#superVerify").val();
		var managerApprove = $("#managerApprove").val();
		var decision_remarks = $("#decision_remarks").val();
		
//		var data={superVerify:superVerify,managerApprove:managerApprove}

		
		
		$.ajax({
			url:'/application/rental/save/certificate',
			type: "post",
			cache: false,   
			data:{certificate:cert,id:id,superVerify:superVerify,managerApprove:managerApprove,decision_remarks:decision_remarks},
			success: function (data) {
				if(data.status=="1"){
					
			       swal("Success");
	               window.location.href='/application/list/rentalapplications';

				}
				else if(data.status=="2")
				{
					swal("Rejected");
					window.location.href='/application/list/rentalapplications';
				}
				else
				{
					swal("Failed");	
				}
			}
			
		});
		
	});
	
	
	$("#closeItRental").click(function(e){
		$("#closeRentalList").hide();
//		document.getElementById('closeInvoice').style.display='block'
		location.reload();
	});
	
	
	
	$("#rentalRegister,.cancellrentalapp").click(function(e){
	
		$(".errorlabel").empty();
		var error=0;
		if($(this).attr('id')=="rentalRegister"){
			
			var idd=$(this).attr('appId');
			var plateno=$(this).attr('rentalno');
			
			$("#cancelId").val(idd);
			 $("#platenumber").val(plateno);
			
			 $("#closeRentalList").show();
		}else{
			var cancelIdGet=$("#cancelId").val();
			var platenumber=$("#platenumber").val();
			var rentalRemoveRemark=$("#rentalRemoveRemark").val();
		if(rentalRemoveRemark=='')
			{
			$("#retalRemoveRemarkError").append("Please fill this field");
			error=1;
			}
		if(error==0){
		
		swal({
			  title: "Are you sure?",
			  type: "warning",
			  showCancelButton: true,
			  confirmButtonColor: "red",
			  confirmButtonText: "Yes",
			  cancelButtonText: "No",
			  closeOnConfirm: false,
			  closeOnCancel: false
			},
			function(isConfirm) {
			  if (isConfirm) {
		$.ajax({
			url:'/application/rental/setinactive',
			type: "get",
			data:{appid:cancelIdGet,rentalno:platenumber,rentalRemoveRemark:rentalRemoveRemark	},
			success: function (data) {
				console.log(data);
				if(data.status=="success"){
				 swal({
					 title:	data.message,
		 
					 type:	data.status ,
					 closeOnConfirm: false
						},
				 function(isConfirm){
					if(isConfirm){
					
//						window.location.href='/application/list/rentalapplications';
						location.reload();
					} 
				 });
				}else{
					swal("Application Cancellation Failed")
				}
			}
		})
			  }
			  else {
				    swal("Application is Active","", "success");
				  }
			});
	}
		}
	});
	
	
/*	***********for rental report*********      */	
	$(".date_field").prop('disabled',true);
//	$(".day_type").prop('disabled',true);
//	
//	$(document).on('change','.options',function(e){
//		if($(this).attr('id')=="datewise"){
//			console.log("in day mode");
//			$(".day_type").prop('disabled',false);
//		}
//		else{
//			$(".day_type").prop('disabled',true);
//			$(".date_field").prop('disabled',true);
//		}
//		
//	});
	$(document).on('change','.day_type',function(e){
		alert("d");
						if ($(this).attr('id') == "monthly") {
							console.log("in monthly mode");
							$(".date_field").prop('disabled', false);
							$("#fromdate").focus();
						} else {
							$(".date_field").prop('disabled', true);
							$(".date_field").val('');
						}
	});


	
	
});

function completefield(plateno,idval){
	{

		     $.ajax({
			url : '/utilities/get/latest/vehicle',
			type : "GET",
			data : {
				plate : plateno
			},
			success : function(data) {
				console.log(data);
				//alert(data[0][0])
				if (data.length < 1) {
					swal("Plate Number Not Exists");
					$("#plateno_" + idval).val("");
					$("#app_" + idval).val("");
					$("#rentalowner_" + idval).val("");
					$("#rentalmake_" + idval).val("");
					$("#rentalmodel_" + idval).val("");
					$("#rentalcapacity_" + idval).val("");
				} else {
					$("#app_" + idval).val(data[0][0]);
					$("#rentalowner_" + idval).val(data[0][1]);
					$("#rentalmake_" + idval).val(data[0][2]);
					$("#rentalmodel_" + idval).val(data[0][3]);
					$("#rentalcapacity_" + idval).val(data[0][4]);
				}
			}
	        });
	 }
}