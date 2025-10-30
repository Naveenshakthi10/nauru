$("document").ready(function(){
	$("#invoiceRemoveRemark").val("");
	
	
	
	var ress=function (request, response) {
		
		var name=$("#customReportName").val();
//		alert("Ale--"+name);
        $.ajax({
            url: '/utilities/searchCustomerName',
            type: "GET",
            data: {username: name,type:"owner"},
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
   
	$('.customerReport').autocomplete({
		source:ress,
    	minLength: 2,
	    select: function (event, ui) {
        this.value = ui.item.value;
//        completefield(ui.item.value,$(this).attr('id').split('_')[1]);
         event.preventDefault();
    }
		
	
	});
	
//	==================================================================================================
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
   
	$('.regVehicleRent').autocomplete({
		source:ress,
    	minLength: 2,
	    select: function (event, ui) {
        this.value = ui.item.value;
//        completefield(ui.item.value,$(this).attr('id').split('_')[1]);
         event.preventDefault();
    }
		
	
	});
//	===============================================================================================
	
	var ress=function (request, response) {
        $.ajax({
            url: '/ownerNameInvoice',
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
   
	$('.searchValueInvoice').autocomplete({
		source:ress,
    	minLength: 2,
	    select: function (event, ui) {
        this.value = ui.item.value;
//        completefield(ui.item.value,$(this).attr('id').split('_')[1]);
         event.preventDefault();
    }
		
	
	});
	
	
	
	
	$("#invoiceCancel,.cancellinvoice").click(function(e){
		var idd;
		$(".errorlabel").empty();
		var error=0;
		if($(this).attr('id')=="invoiceCancel")
		{
		
		 idd=$(this).attr('any');
		 $("#cancelId").val(idd);
		
		$("#closeInvoice").show();
		
		}else{
			
			var cancelIdGet=$("#cancelId").val();
			var invoiceRemoveRemark=$("#invoiceRemoveRemark").val();
			 
			
			if(invoiceRemoveRemark=='')
				{
				
				$("#invoiceRemoveRemarkError").append("Please fill this field");
				error=1;
				}
			
//			var plateno=$(this).attr('plateno');
			
			
//			var error=0;
			
			
			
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
//				th:href="@{'/invoice/cancelInvoice/'+${invoice.id}}"
				url:'/invoice/cancelInvoices',
				type: "get",
				data:{id:cancelIdGet,invoiceRemoveRemark:invoiceRemoveRemark},
				success: function (data) {
//					swal("Application Cancelled ")
					
					if(data.status=="success"){
						 swal({
							 title:	data.message,
				 
							 type:	data.status ,
							 closeOnConfirm: false
								},
						 function(isConfirm){
							if(isConfirm){
							
//								window.location.href='/application/list/rentalapplications';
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
	
	
$("#closeIt").click(function(e){
		$("#closeInvoice").hide();
//		document.getElementById('closeInvoice').style.display='block'
		location.reload();
	});
	
});

