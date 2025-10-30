jQuery("document").ready(function($) {
	
//	---------- button click Date auto populate -renewapplication.html-- jeen-----------------
	
		$(".updateDateFunction").on('change', function() {
		var changeDate = $(".updateDateFunction").val();
		var userId = changeDate;

		$.ajax({
			url : '/application/datechange',
			type : "post",
			data : {
				currentDate : userId
			},
			success : function(data) {
				$("#valid_dates").val(data.status);
				console.log("dat---------" + data);
			}
		})
	});
//	----------------------------------------------------------------------
	//	$(this).attr('userId').hide();
	$(".userId").hide();

	$(".removeMisc").click(function(e) {
		//			var idd=$("#userId").attr('td');
		var userId = $(this).attr('miscId');
		swal({
			title : "Are you sure?",
			type : "warning",
			showCancelButton : true,
			confirmButtonColor : "red",
			confirmButtonText : "Yes",
			cancelButtonText : "No",
			closeOnConfirm : false,
			closeOnCancel : false
		}, function(isConfirm) {
			if (isConfirm) {
				$.ajax({
					url : '/misc/remove',
					type : "get",
					data : {
						miscId : userId
					},
					success : function(data) {
						console.log(data);
						if (data.status == "success") {
							swal({
								title : data.message,
								type : data.status,
								closeOnConfirm : false
							}, function(isConfirm) {
								if (isConfirm) {
									location.reload();
								}
							});
						} else {
							swal("Application Cancellation Failed")
						}
					}
				})
			} else {
				swal("User Not Removed", "", "success");
			}
		});
	});

	$(".removeClassification").click(function(e) {

		//			var idd=$("#userId").attr('td');

		var userId = $(this).attr('classficationId');

		swal({
			title : "Are you sure?",
			type : "warning",
			showCancelButton : true,
			confirmButtonColor : "red",
			confirmButtonText : "Yes",
			cancelButtonText : "No",
			closeOnConfirm : false,
			closeOnCancel : false
		}, function(isConfirm) {
			if (isConfirm) {
				$.ajax({
					url : '/classification/remove',
					type : "get",
					data : {
						classificationId : userId
					},
					success : function(data) {
						console.log(data);
						if (data.status == "success") {
							swal({
								title : data.message,

								type : data.status,
								closeOnConfirm : false
							}, function(isConfirm) {
								if (isConfirm) {

									location.reload();
								}
							});
						} else {
							swal("Application Cancellation Failed")
						}
					}
				})
			} else {
				swal("User Not Removed", "", "success");
			}
		});
	});

	$(".removeUser").click(function(e) {

		//		var idd=$("#userId").attr('td');

		var userId = $(this).attr('userId');

		swal({
			title : "Are you sure?",
			type : "warning",
			showCancelButton : true,
			confirmButtonColor : "red",
			confirmButtonText : "Yes",
			cancelButtonText : "No",
			closeOnConfirm : false,
			closeOnCancel : false
		}, function(isConfirm) {
			if (isConfirm) {
				$.ajax({
					url : '/user/remove',
					type : "get",
					data : {
						userId : userId
					},
					success : function(data) {
						console.log(data);
						if (data.status == "success") {
							swal({
								title : data.message,

								type : data.status,
								closeOnConfirm : false
							}, function(isConfirm) {
								if (isConfirm) {

									location.reload();
								}
							});
						} else {
							swal("Application Cancellation Failed")
						}
					}
				})
			} else {
				swal("User Not Removed", "", "success");
			}
		});
	});

});