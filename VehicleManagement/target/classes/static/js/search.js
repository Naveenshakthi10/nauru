//$("document").ready(function(){
var type=null;
if($("#reType").val()=="registration"){
	type=$("#selecttype").val();
}
else if($("#reType").val()=="rental"){
	type=$("#selecttype").val()+"_rental";
}


var ress=function (request, response) {
    $.ajax({
    	url: '/utilities/get/vehicle/plateNumber',
        type: "GET",
        data: {key: request.term,searchwith:$("#reType").val()=="rental"? $("#selecttype").val()+"_rental": $("#selecttype").val()},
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

$('#inn').autocomplete({
	source:ress,
	minLength: 2,
    select: function (event, ui) {
    this.value = ui.item.value;
//    completefield(ui.item.value,$(this).attr('id').split('_')[1]);
     event.preventDefault();
}
	

});



//$("#inn").autocomplete({
//		
//	    source: function (request, response) {
//	    	//alert(request.term);
//	    	//alert(type);
//	         $.ajax({
//	             url: '/utilities/get/vehicle/plateNumber',
//	             type: "GET",
//	             data: {key: request.term,searchwith:$("#reType").val()=="rental"? $("#selecttype").val()+"_rental": $("#selecttype").val()},
//                 // dataType: "json",
//	             success: function (data) {
//	                 response($.map(data, function (el) {
//	                	 
//	                     return {
//	                    	
//	                    		 label: el,
//		                         value: el
//							 
//	                     };
//	                 }));
//	             }
//	         });
//	    },minLength: 2,
//	    select: function (event, ui) {
//	        this.value = ui.item.value;
//	       // alert(ui.item.value);
//	       // console.log()
//			// $('#stuName').val(ui.item.value);
//			// $('#admNo').val(ui.item.adm);
//	         event.preventDefault();
//	         //checkParent(ui.item.adm);
//	        
//	        
//	    }
//	});
//});
	
	
//	$("#in2").autocomplete({
//		
//	    source: function (request, response) {
//	    	//alert(request.term);
//	         $.ajax({
//	             url: '/utilities/get/vehicle/plateNumber',
//	             type: "GET",
//	             data: {plateNumber: request.term},
//                 // dataType: "json",
//	             success: function (data) {
//	                 response($.map(data, function (el) {
//	                     return {
//	                         label: el.plateNumber,
//	                         value: el.plateNumber
//							 
//	                     };
//	                 }));
//	             }
//	         });
//	    },minLength: 2,
//	    select: function (event, ui) {
//	        this.value = ui.item.label;
//	       // alert(ui.item.value);
//	       // console.log()
//			// $('#stuName').val(ui.item.value);
//			// $('#admNo').val(ui.item.adm);
//	         event.preventDefault();
//	         //checkParent(ui.item.adm);
//	        
//	        
//	    }
//	});