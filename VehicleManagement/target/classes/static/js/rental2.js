jQuery("document").ready(function($){
	
	$(".removeVehicle").click(function(e){
		
		var idOwn=$("#vehicleIdNo").val();
	    var id_value =$(this).attr('vehicleidno');
//		 $("#rentalfield").remove();
		    $(this).parent('div').remove();
		    x--;
		
//		swal({
//			  title: "Are you sure?",
//			  type: "warning",
//			  showCancelButton: true,
//			  confirmButtonColor: "red",
//			  confirmButtonText: "Yes",
//			  cancelButtonText: "No",
//			  closeOnConfirm: false,
//			  closeOnCancel: false
//			},
////			
//			function(isConfirm) {
//			  if (isConfirm) {
//				  swal({
//					  var idOwn=$("#vehicleIdNo").val();
//					    var id_value =$(this).attr('id'); 
//						 $("#rentalfield").remove();
//						    $(this).parent('div').remove();
//						 closeOnConfirm: false
//							},
//					 			  });
//			  else {
//				    swal("Vehicle Not removed","", "success");
//				  }
//			});
//	});
//	
//	
//	
	
   });
	
	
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
	 $("#save_add").hide();
	$("#add_vehicle2").click(function(e){
		e.preventDefault();

		 $("#save_add").show();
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
//		     ===========================================================  
//		       		'<a class="addVehicleOwn" id="add_ve'+idx+'">'+ 
//	      			 '<img id="'+idx+'" src="/images/activelogo.png" class="img-thumbnail" alt="" width="30" height="30" style="max-width: inherit;">'+
//		       		   '</a>'+
//		     ==================================================================
		       		   
		       		   '</div>'+  
		       
		       
		      
			  '</div>';
	          
		   
		   $("#appendVehicle2").append(inputField1);
		    var main = document.getElementById( 'appendVehicle2' );
		    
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
	
	
	
//	
	
	$("#update_vehicle,#update_vehicle1").click(function(e){
	
		$(".errorlabel").empty();
		$(".rentalplateno").css("border",'');
		
//		================================
		
		
//		==================================
		
		var owner=$("#ownname").val();
		
		var middleName=$("#middleName").val();
		var lastName=$("#lastName").val()
		
		var business=$("#businessname").val();
		var blood =$("#blood").val();
		var gender=$("#gender").val();
		var address=$("#addr").val();
		var phn=$("#quantity").val();
		var license=$("#license").val();
		var startdate=$("#startDateGenerateCert").val();
		var enddate=$("#valid_date").val();
		var total_fee=$("#total_fee").val();
		var type=$("#typee").val();
		
		
		var receiptNo=$("#receiptNo").val();
		
		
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
		
		var registerAnyPrivate_Vehicle=$("#registerAnyPrivate_Vehicle").val();
		
		
		var vehicle_reg_no=$("#vehicle_reg_no").val();
		var currentPermit_approveAppName=$("#currentPermit_approveAppName").val();

		//		==========================================================================
		
		var application_status=$("#application_status").val();
	   
		var appVetted_remarks=$("#appVetted_remarks").val();
	    var fee_paid=$("#fee_paid").val();
	    var decision=$("#decision").val();
	    var decision_remarks=$("#decision_remarks").val();
		
//		================================================================================
		
		
		
		
		var nauru_citizen=$("input[name='nauruCitizen']:checked").val();
		var nauru_citizen=parseInt(nauru_citizen);
		
		var invoiceletter='';
		var invoicenum="";
		var invoice;
		var rental;
		var url="/invoice/rental/custominvoice";
		var payment=[];
		var data;
		
		var error=0;
//		
//		if(owner==''){
//			$("#owwerr").append("Please fill this field");
//			error=1;
//		}
//		if(business==''){
//			$("#businessnameerr").append("Please fill this field");
//			error=1;
//		}
//		if(gender==''){
//			$("#genderr").append("Please select an option");
//			error=1;
//		}
//		
////			if(blood==''){
////			$("#bloodrr").append("Please select an option");
////			error=1;
////		}
//		if(address==''){
//			$("#adrerr").append("Please fill this field");
//			error=1;
//		}
//		if(phn==''){
//			$("#phnerr").append("Please fill this field");
//			error=1;
//		}
//		if(enddate==''){
//			$("#valid_err").append("Please fill this field");
//			error=1;
//		}
//		if(startdate==''){
//			$("#regdaterr").append("Please fill this field");
//			error=1;
//		}
//		if(license==''){
//			$("#licenseerr").append("Please fill this field");
//			error=1;
//		}
////		=======================================================================
//		if(name_bussiness_transfer==''){
//			$("#bussinessError").append("Please fill this field");
//			error=1;
//		}
//		
//		if(current_owner_transfer==''){
//			$("#transferError").append("Please fill this field");
//			error=1;
//		}
//		
//		if(license_no_transfer==''){
//			$("#licenseError").append("Please fill this field");
//			error=1;
//		}
//		
//		if(cessation_date_transfer==''){
//			$("#cssationError").append("Please fill this field");
//			error=1;
//		}
//		
//		if(reason_cessation_transfer==''){
//			$("#cssationReasonError").append("Please fill this field");
//			error=1;
//		}
//		
//		if(permit_period_transfer==''){
//			$("#periodTransferError").append("Please fill this field");
//			error=1;
//		}
//		
//		if(type_changes_permit==''){
//			$("#changeError").append("Please fill this field");
//			error=1;
//		}
//		
//		if(reasonError==''){
//			$("#changeError").append("Please fill this field");
//			error=1;
//		}
//		if(details_permit==''){
//			$("#detailsError").append("Please fill this field");
//			error=1;
//		}
//		=======================================================================
		$(".rentalplateno").each(function(j){
			if($(this).val()==''){
				$(this).css('border',"1px solid red");
				error=1;
			}			
		});
		
//		if(x==0){
//			swal("Please Add a Vehicle")
//		}
		
//		================================================
		var idOwn=$("#rentalid").val();
		var idOwner=$("#ownersId").val();
		var lname=$("#lname").val();
		var midName=$("#midName").val();
		var idInvoice=$("#invoicesId").val();
		
		
		var idNum = parseInt(idOwn); 
		var idOwner=parseInt(idOwner); 
		var idInvoice=Number(idInvoice);
//		==============================================
		
		var renewIds=$("#renewds").val();
		
		if(renewIds=='')
			{
			
			renewIds=null;
			}
		
		
		if(error==0){
			
			payment.push({'description':"Rental Permit",'fees':total_fee,'quantity':1,'subtotal':total_fee});
			
			var idss=$(".rentalvid").map(function(i){
				return $(this).val();
			});
			var idssVehicleNew=$(".vehicleIdNew").map(function(i){
				return $(this).val();
			});
			
			
			if($(this).attr('id')=="update_vehicle")
				{
				
				cessation_date_transfer=startdate;
				}
			
			 var ownerDetails={id:idOwner,'name':owner,'middleName':midName,'lastName':lname,'phoneNumber':phn,'gender':gender,'address':address,'bloodGroup':blood,
 					'name_bussiness_transfer':name_bussiness_transfer,'current_owner_transfer':current_owner_transfer,'license_no_transfer':license_no_transfer,'cessation_date_transfer':cessation_date_transfer,
 					'reason_cessation_transfer':reason_cessation_transfer,'permit_period_transfer':permit_period_transfer,'type_changes_permit':type_changes_permit ,'reason_permit':reason_permit ,'details_permit':details_permit};

 invoice={invoiceNum:invoicenum,receiptNum:receiptNo,totalAmount:total_fee,invoiceLetter:invoiceletter,ownerDetails:ownerDetails,customPaymentInfo:payment,startDate:startdate};  
	data=invoice;
	console.log("Script Dataaaa::::::::::::::::"+JSON.stringify(data));
	
	if($(this).attr('id')=="update_vehicle"){ //for submitting the rentalinfo
		invoiceletter=$(".invoice_template_append").html();
		invoicenum = $("#invno").html();
	    invoice={id:idInvoice,receiptNum:receiptNo,invoiceNum:invoicenum,totalAmount:total_fee,invoiceLetter:invoiceletter,ownerDetails:ownerDetails,customPaymentInfo:payment};  

	    rental={id:idNum,invoice:invoice,renewIds:renewIds,ownerId:ownerDetails,startDate:startdate,enddate:enddate,licenceNumber:license,businessName:business,type:type,nauruCitizen:nauru_citizen,registerAnyPrivate_Vehicle:registerAnyPrivate_Vehicle,vehicle_reg_no:vehicle_reg_no,currentPermit_approveAppName:currentPermit_approveAppName,application_status:application_status,appVetted_remarks:appVetted_remarks,fee_paid:fee_paid,decision:decision,decision_remarks:decision_remarks};
	    
	    console.log("Console:::"+JSON.stringify(rental))
		url="/application/new/vehicleUpdate?ids="+idss.get();
		console.log("1st ="+url);
		data=rental;
			}
			console.log('haii'+JSON.stringify(data));
			
			$.ajax({
				url: url,
	            type: "post",
	            cache: false, 
	            contentType: 'application/json',
	            data:JSON.stringify(data),
	            success: function (data) {
	             console.log(data);
		             if(data.status=="1"){
//		            	 swal("Success");
		            	swal({title:"Success",type: "success"}); 
		            	 closeOnConfirm: false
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
	
	
	
	
	
	
	$("#appendVehicle2").on("click",".remove_item", function(e){ //user click on remove text
		e.preventDefault();
	    var id_value =$(this).attr('id'); 
	    console.log("LLLLLLLLLLLLL"+id_value);
	    $("#rentalfield_"+id_value).remove();
	    $(this).parent('div').remove();
	    x--;
	  
	});
//	$(".removeVehicle").on("click", function(e){ //user click on remove text
//		e.preventDefault();
//		var idOwn=$("#vehicleIdNo").val();
//	    var id_value =$(this).attr('id'); 
//		 $("#rentalfield").remove();
//		    $(this).parent('div').remove();
//		    x--;
////		    if(x==0){
////			$("#hint").hide();
////			}
//		  
//		});
	
	
	
	$("#gen_rentalcertEdit").click(function(e){
		var id=$("#rentalid").val();
		
		$.ajax({
			url:'/application/rental/generateEdit2/'+id,
			type: "post",
			
			success: function (data) {
				
				if(data.status=="1"){
					
			       $("#rental_cert").html(data.certificate);
			       $("#rentalModal").show();
				}else{
					swal("Failed");
				}
			
			}
			
		});
	});
	
	
	
});

function completefield(plateno,idval){
	{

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
}

