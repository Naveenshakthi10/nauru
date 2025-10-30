

jQuery(document).ready(function($) {
	arr=[];
	var options = ""
	var start_year = 2016;
	var current_year = (new Date()).getFullYear();
	var end_year = current_year + 3;
	//alert((new Date()).getFullYear());
	for(i = start_year; i <= end_year; i++) arr.push(i);

	arr.forEach(function(entry) {
		if(entry == current_year){
			$(".year_select").append("<option value='"+ entry +"' selected='selected' >"+ entry +"</option>");
		}else{
			$(".year_select").append("<option value='"+ entry +"' >"+ entry +"</option>");
		}
	   
	});
	$(".year_select").change(function(){
		var id = $(this).attr('id');
		var id_val = id.split('-');
		var div_val = id_val[0];
		var year_value = $(this).val();
		$("#"+div_val+"").html('').append("");
		/*if(div_val == "high_chart_container"){
			high_chart_container(year_value);
		}
		if(div_val == "high_chart_container1"){
			high_chart_container1(year_value);
		}
		if(div_val == "container_pie_one"){
			container_pie_one(year_value);
		}*/
		high_chart_container(year_value);
		high_chart_container1(year_value);
		container_pie_one(year_value);
		container_classification_visit(year_value);
		container_classification_dep(year_value);
		container_classification_bus(year_value);
		
		
	})
	
/**
 * Included everything as a Function
 * with default year
 */	
	
	function high_chart_container(year){
		console.log("Year in Function is :"+year);
		 Highcharts.chart('high_chart_container', {
			    chart: {
			        type: 'column'
			    },
			    title: {
			        text: 'Average Visas with Visa Type'
			    },
			    subtitle: {
			        text: 'Source: Nauru Visa Immigration'
			    },
			    xAxis: {
			        categories: [
			            'Jan',
			            'Feb',
			            'Mar',
			            'Apr',
			            'May',
			            'Jun',
			            'Jul',
			            'Aug',
			            'Sep',
			            'Oct',
			            'Nov',
			            'Dec'
			        ],
			        crosshair: true
			    },
			    credits: {
			        enabled: true
			    },
			    yAxis: {
			        min: 0,
			        title: {
			            text: 'Visa(No)'
			        }
			    },
			    tooltip: {
			        headerFormat: '<span style="font-size:10px">{point.key}</span><table>',
			        pointFormat: '<tr><td style="color:{series.color};padding:0">{series.name}: </td>' +
			            '<td style="padding:0"><b>{point.y:.1f}</b></td></tr>',
			        footerFormat: '</table>',
			        shared: true,
			        useHTML: true
			    },
			    plotOptions: {
			        column: {
			            pointPadding: 0.2,
			            borderWidth: 0
			        }
			    },
			    series: [{
			        name: 'Business Visa',
			      data:getVisaByType("Business",year),
			        //data: [49.9, 71.5, 106.4, 129.2, 144.0, 176.0, 135.6, 148.5, 216.4, 194.1, 95.6, 54.4]

			    }, {
			        name: 'Dependent Visa',
			       data:getVisaByType("Depend",year),
			      // data: [83.6, 78.8, 98.5, 93.4, 106.0, 84.5, 105.0, 104.3, 91.2, 83.5, 106.6, 92.3]

			    }, {
			        name: 'Visiting Visa',
			        data:getVisaByType("Visit",year),
			       // data: [48.9, 38.8, 39.3, 41.4, 47.0, 48.3, 59.0, 59.6, 52.4, 65.2, 59.3, 51.2]

			    }, {
			        name: 'Residence Visa',
			        data:getVisaByType("Resi",year),
			       // data: [42.4, 33.2, 34.5, 39.7, 52.6, 75.5, 57.4, 60.4, 47.6, 39.1, 46.8, 51.1]

			    }, {
			    	name: "Special Purpose Visa",
			    	data:getVisaByType("speci",year),
			    	
			    }, {
			    	name: "Total",
			    	data:getTotalCount("all_visas",year)
			    	
			    }]
			});
		
	}
	
	
function high_chart_container1(year){
	 //The second one
	 Highcharts.chart('high_chart_container1', {
		    chart: {
		        type: 'column'
		    },
		    title: {
		        text: 'No of Visa Issued'
		    },
		    subtitle: {
		        text: 'Nauru Visa Immigration'
		    },
		    xAxis: {
		        categories: [
		            'Jan',
		            'Feb',
		            'Mar',
		            'Apr',
		            'May',
		            'Jun',
		            'Jul',
		            'Aug',
		            'Sep',
		            'Oct',
		            'Nov',
		            'Dec'
		        ],
		        crosshair: true
		    },
		    yAxis: {
		        min: 0,
		        title: {
		            text: 'Visa (No)'
		        }
		    },
		    tooltip: {
		        headerFormat: '<span style="font-size:10px">{point.key}</span><table>',
		        pointFormat: '<tr><td style="color:{series.color};padding:0">{series.name}: </td>' +
		            '<td style="padding:0"><b>{point.y:.1f} </b></td></tr>',
		        footerFormat: '</table>',
		        shared: true,
		        useHTML: true
		    },
		    plotOptions: {
		        column: {
		            pointPadding: 0.2,
		            borderWidth: 0
		        }
		    },
		    series: [{
		    	name: 'Issued',
		        //data: [49.9, 71.5, 106.4, 129.2, 144.0, 176.0, 135.6, 148.5, 216.4, 194.1, 95.6, 54.4]
		    	data : getVisaCount(year),

		    }, ]
		});
	 
	
		
}


function container_pie_one(year){
	
	//pie chart one
	 Highcharts.chart('container_pie_one', {
		    chart: {
		        plotBackgroundColor: null,
		        plotBorderWidth: null,
		        plotShadow: false,
		        type: 'pie'
		    },
		    title: {
		        text: 'Percentage of visa Issued per Type'
		    },
		    tooltip: {
		        pointFormat: '{series.name}: <b>{point.percentage:.1f}%</b>'
		    },
		    plotOptions: {
		        pie: {
		            allowPointSelect: true,
		            cursor: 'pointer',
		            dataLabels: {
		                enabled: true,
		                format: '<b>{point.name}</b>: {point.percentage:.1f} %',
		                style: {
		                    color: (Highcharts.theme && Highcharts.theme.contrastTextColor) || 'black'
		                }
		            }
		        }
		    },
		    series: [{
		        name: 'Types',
		        colorByPoint: true,
		        data: [{
		            name: 'Business',
		            y: getAveragebyType("business",year)
		        }, {
		            name: 'Dependent',
		            y: getAveragebyType("depend", year),
		            sliced: true,
		            selected: true
		        }, {
		            name: 'Visiting',
		            y: getAveragebyType("visit", year)
		        }, {
		            name: 'Residence',
		            y: getAveragebyType("resid", year)
		        },]
		    }]
		});
	 
	
	
}

function container_classification_bus(year){
	
	
	 Highcharts.chart('container_classification_bus', { 
		    chart: {
		        type: 'column'
		    },
		    title: {
		        text: 'Visa type (Business)'
		    },
		    subtitle: {
		        text: ''
		    },
		    xAxis: {
		        categories: [
		            'Jan',
		            'Feb',
		            'Mar',
		            'Apr',
		            'May',
		            'Jun',
		            'Jul',
		            'Aug',
		            'Sep',
		            'Oct',
		            'Nov',
		            'Dec'
		        ],
		        crosshair: true
		    },
		    yAxis: {
		        min: 0,
		        title: {
		            text: 'Visas (no)'
		        }
		    },
		    tooltip: {
		        headerFormat: '<span style="font-size:10px">{point.key}</span><table>',
		        pointFormat: '<tr><td style="color:{series.color};padding:0">{series.name}: </td>' +
		            '<td style="padding:0"><b>{point.y:.1f} </b></td></tr>',
		        footerFormat: '</table>',
		        shared: true,
		        useHTML: true
		    },
		    plotOptions: {
		        column: {
		            pointPadding: 0.2,
		            borderWidth: 0
		        }
		    },
		    series: [{
		        name: 'Education',
		        //data: [49.9, 71.5, 106.4, 129.2, 144.0, 176.0, 135.6, 148.5, 216.4, 194.1, 95.6, 54.4]
		        data: getVisaByclassi("Business","Educat",year)

		    }, {
		        name: 'Employment(Gov)',
		        //data: [83.6, 78.8, 98.5, 93.4, 106.0, 84.5, 105.0, 104.3, 91.2, 83.5, 106.6, 92.3]
		        data: getVisaByclassi("Business","gov",year)

		    },
		    {
		        name: 'Employment(RPC)',
		        //data: [83.6, 78.8, 98.5, 93.4, 106.0, 84.5, 105.0, 104.3, 91.2, 83.5, 106.6, 92.3]
		        data: getVisaByclassi("Business","rpc",year)

		    },
		    {
		        name: 'Diplomatic',
		        //data: [83.6, 78.8, 98.5, 93.4, 106.0, 84.5, 105.0, 104.3, 91.2, 83.5, 106.6, 92.3]
		        data: getVisaByclassi("Business","diplo",year)

		    },{
		        name: 'General',
		        //data: [48.9, 38.8, 39.3, 41.4, 47.0, 48.3, 59.0, 59.6, 52.4, 65.2, 59.3, 51.2]
		        data: getVisaByclassi("Business","General",year)

		    }, {
		        name: 'Media',
		        //data: [42.4, 33.2, 34.5, 39.7, 52.6, 75.5, 57.4, 60.4, 47.6, 39.1, 46.8, 51.1]
		        data: getVisaByclassi("Business","Media",year)
		    },
		    {
		        name: 'Religious Vocation',
		        //data: [42.4, 33.2, 34.5, 39.7, 52.6, 75.5, 57.4, 60.4, 47.6, 39.1, 46.8, 51.1]
		        data: getVisaByclassi("Business","Religious Vocation",year)

		    },
		    {
		    	name: 'Others(Domestic Duties)',
		        //data: [42.4, 33.2, 34.5, 39.7, 52.6, 75.5, 57.4, 60.4, 47.6, 39.1, 46.8, 51.1]
		        data: getVisaByclassi("Business","Others(Domestic Duties)",year)
		    	
		    },
		    {
		        name: 'Research',
		        //data: [42.4, 33.2, 34.5, 39.7, 52.6, 75.5, 57.4, 60.4, 47.6, 39.1, 46.8, 51.1]
		        data: getVisaByclassi("Business","Researc",year)

		    },
		    {
		        name: 'Total',
		        //data: [83.6, 78.8, 98.5, 93.4, 106.0, 84.5, 105.0, 104.3, 91.2, 83.5, 106.6, 92.3]
		        data : getTotalCount("busi_visas",year)

		    },
		    /*{
		        name: 'Others',
		        //data: [42.4, 33.2, 34.5, 39.7, 52.6, 75.5, 57.4, 60.4, 47.6, 39.1, 46.8, 51.1]
		        data : getVisaByclassi("Business","other",year)

		    },*/]
		});
	
}

function container_classification_dep(year){
	 //Classification Business
	 Highcharts.chart('container_classification_dep', {
		    chart: {
		        type: 'column'
		    },
		    title: {
		        text: 'Visa type (Dependent)'
		    },
		    subtitle: {
		        text: ''
		    },
		    xAxis: {
		        categories: [
		            'Jan',
		            'Feb',
		            'Mar',
		            'Apr',
		            'May',
		            'Jun',
		            'Jul',
		            'Aug',
		            'Sep',
		            'Oct',
		            'Nov',
		            'Dec'
		        ],
		        crosshair: true
		    },
		    yAxis: {
		        min: 0,
		        title: {
		            text: 'Visas (no)'
		        }
		    },
		    tooltip: {
		        headerFormat: '<span style="font-size:10px">{point.key}</span><table>',
		        pointFormat: '<tr><td style="color:{series.color};padding:0">{series.name}: </td>' +
		            '<td style="padding:0"><b>{point.y:.1f} </b></td></tr>',
		        footerFormat: '</table>',
		        shared: true,
		        useHTML: true
		    },
		    plotOptions: {
		        column: {
		            pointPadding: 0.2,
		            borderWidth: 0
		        }
		    },
		    series: [{
		        name: 'Dependent(Gov)',
		        //data: [49.9, 71.5, 106.4, 129.2, 144.0, 176.0, 135.6, 148.5, 216.4, 194.1, 95.6, 54.4]
		        data : getVisaByclassi("Depen","Dependent(Gov)",year)

		    }, {
		        name: 'Dependent(Others)',
		        //data: [83.6, 78.8, 98.5, 93.4, 106.0, 84.5, 105.0, 104.3, 91.2, 83.5, 106.6, 92.3]
		        data : getVisaByclassi("Depend","other",year)

		    }, {
		        name: 'Total',
		        //data: [83.6, 78.8, 98.5, 93.4, 106.0, 84.5, 105.0, 104.3, 91.2, 83.5, 106.6, 92.3]
		        data : getTotalCount("depend_visas",year)

		    },]
		});
	 
	
}

function container_classification_visit(year){
	//Classification Business
	 Highcharts.chart('container_classification_visit', {
		    chart: {
		        type: 'column'
		    },
		    title: {
		        text: 'Visa type (Visitors)'
		    },
		    subtitle: {
		        text: ''
		    },
		    xAxis: {
		        categories: [
		            'Jan',
		            'Feb',
		            'Mar',
		            'Apr',
		            'May',
		            'Jun',
		            'Jul',
		            'Aug',
		            'Sep',
		            'Oct',
		            'Nov',
		            'Dec'
		        ],
		        crosshair: true
		    },
		    yAxis: {
		        min: 0,
		        title: {
		            text: 'Visas (no)'
		        }
		    },
		    tooltip: {
		        headerFormat: '<span style="font-size:10px">{point.key}</span><table>',
		        pointFormat: '<tr><td style="color:{series.color};padding:0">{series.name}: </td>' +
		            '<td style="padding:0"><b>{point.y:.1f} </b></td></tr>',
		        footerFormat: '</table>',
		        shared: true,
		        useHTML: true
		    },
		    plotOptions: {
		        column: {
		            pointPadding: 0.2,
		            borderWidth: 0
		        }
		    },
		    series: [{
		        name: 'Visitors',
		        //data: [49.9, 71.5, 106.4, 129.2, 144.0, 176.0, 135.6, 148.5, 216.4, 194.1, 95.6, 54.4]
		        data : getVisaByclassi("Visit","visit",year)

		    },
		    {
		        name: 'Tourists',
		        //data: [49.9, 71.5, 106.4, 129.2, 144.0, 176.0, 135.6, 148.5, 216.4, 194.1, 95.6, 54.4]
		        data : getVisaByclassi("Visit","tour",year)

		    },
		    {
		        name: 'Visa Waiver',
		        //data: [49.9, 71.5, 106.4, 129.2, 144.0, 176.0, 135.6, 148.5, 216.4, 194.1, 95.6, 54.4]
		        data : getVisaByclassi("visit","Visa Waiver",year)

		    },
		    {
		        name: 'Total',
		        //data: [49.9, 71.5, 106.4, 129.2, 144.0, 176.0, 135.6, 148.5, 216.4, 194.1, 95.6, 54.4]
		        data : getTotalCount("visit_visas",year)

		    },]
		});
	 
	 
	
}


function container_passenger_list(year){
	//Classification Business
	 Highcharts.chart('container_passenger_list', {
		    chart: {
		        type: 'column'
		    },
		    title: {
		        text: 'Immigration Graph'
		    },
		    subtitle: {
		        text: ''
		    },
		    xAxis: {
		        categories: [
		            'Jan',
		            'Feb',
		            'Mar',
		            'Apr',
		            'May',
		            'Jun',
		            'Jul',
		            'Aug',
		            'Sep',
		            'Oct',
		            'Nov',
		            'Dec'
		        ],
		        crosshair: true
		    },
		    yAxis: {
		        min: 0,
		        title: {
		            text: 'Passengers (no)'
		        }
		    },
		    tooltip: {
		        headerFormat: '<span style="font-size:10px">{point.key}</span><table>',
		        pointFormat: '<tr><td style="color:{series.color};padding:0">{series.name}: </td>' +
		            '<td style="padding:0"><b>{point.y:.1f} </b></td></tr>',
		        footerFormat: '</table>',
		        shared: true,
		        useHTML: true
		    },
		    plotOptions: {
		        column: {
		            pointPadding: 0.2,
		            borderWidth: 0
		        }
		    },
		    series: [{
		        name: 'Incoming',
		        //data: [49.9, 71.5, 106.4, 129.2, 144.0, 176.0, 135.6, 148.5, 216.4, 194.1, 95.6, 54.4]
		        data : getPassenger(0, year)

		    },
		    {
		        name: 'Outgoing',
		        //data: [49.9, 71.5, 106.4, 129.2, 144.0, 176.0, 135.6, 148.5, 216.4, 194.1, 95.6, 54.4]
		        data : getPassenger(1, year)

		    },
		   ]
		});
	 
	 
	
}
	
	
	
	

	high_chart_container(current_year);
	high_chart_container1(current_year);
	container_pie_one(current_year);
	container_classification_visit(current_year);
	container_classification_dep(current_year);
	container_classification_bus(current_year);
	container_passenger_list(current_year);
	
	 function getAveragebyType(visa_type,year){
		 data = "";
		 $.ajax({
			  type: "post",
			  url: "/visa/dashboard/ajax/getaveragebytype",
			  cache: false,
			  async: false,
			  data:{"visa_type":visa_type,"year":year},
			  success: function(response){
				  console.log(response);
				 data = response;
				  return(response)
				  },
				  error: function(){      
				 //  alert('Error while request on BlackListed');
				  }
		})
		return data;
	 }
	 
	 function getPassenger(type, year){
		 data="";
		 $.ajax({
			  type: "post",
			  url: "/visa/dashboard/ajax/getpassenger",
			  cache: false,
			  async: false,
			  data:{"type":type,"year":year},
			  success: function(response){
				  console.log(response);
				 data = response;
				  return(response)
				  },
				  error: function(){      
				 //  alert('Error while request on BlackListed');
				  }
		})
		return data;
	 }
	 
	 function getVisaCount(year){
		 data = "";
		 $.ajax({
			  type: "post",
			  url: "/visa/dashboard/ajax/getvisaCount",
			  cache: false,
			  async: false,
			  data:{"year":year},
			  success: function(response){
				  console.log(response);
				 data = response;
				  return(response)
				  },
				  error: function(){      
				 //  alert('Error while request on BlackListed');
				  }
		})
		return data;
	 }
	 
	 function getVisaByType(visa_type,year){
		 console.log("visa type in getvisabytype"+visa_type);
		 data = "";
		 $.ajax({
			  type: "post",
			  url: "/visa/dashboard/ajax/getcountbytype",
			  cache: false,
			  async: false,
			  data:{"visa_type":visa_type,"year":year},
			  success: function(response){
				  console.log(response);
				 data = response;
				  return(response)
				  },
				  error: function(){      
				 //  alert('Error while request on BlackListed');
				  }
		})
		return data;
	 }
	 
	 
	 function getVisaByclassi(visa_type, classification, year){
		 console.log("visa type in getvisabytype"+visa_type);
		 data = "";
		 $.ajax({
			  type: "post",
			  url: "/visa/dashboard/ajax/getcountclassification",
			  cache: false,
			  async: false,
			  data:{"visa_type":visa_type,"classification":classification,"year":year},
			  success: function(response){
				  console.log(response);
				 data = response;
				  return(response)
				  },
				  error: function(){       	
				 //  alert('Error while request on BlackListed');
				  }
		})
		return data;
	 }
	 
	 function getTotalCount(graph_type, year){
		 console.log("Graph Type is :"+graph_type);
		 data = "";
		 $.ajax({
			 type: "post",
			 url: "/visa/dashboard/ajax/getTotal",
			 cache: false,
			  async: false,
			  data:{"graph_type":graph_type,"year":year},
			  success: function(response){
				  console.log(response);
				 data = response;
				  return(response)
				  },
				  error: function(){      
				 //  alert('Error while request on BlackListed');
				  }
		 })
		 return data;
	 }
	 
	 
	 console.log(getVisaByType("Business"));

	 
	 
	 
	 
	 //pie chart one
	 Highcharts.chart('container_pie_two', {
		    chart: {
		        plotBackgroundColor: null,
		        plotBorderWidth: null,
		        plotShadow: false,
		        type: 'pie'
		    },
		    title: {
		        text: 'Average Incoming/Outgoing Passengers'
		    },
		    tooltip: {
		        pointFormat: '{series.name}: <b>{point.percentage:.1f}%</b>'
		    },
		    plotOptions: {
		        pie: {
		            allowPointSelect: true,
		            cursor: 'pointer',
		            dataLabels: {
		                enabled: true,
		                format: '<b>{point.name}</b>: {point.percentage:.1f} %',
		                style: {
		                    color: (Highcharts.theme && Highcharts.theme.contrastTextColor) || 'black'
		                }
		            }
		        }
		    },
		    series: [{
		        name: 'Types',
		        colorByPoint: true,
		        data: [{
		            name: 'Incoming',
		            y: 300,
		        }, {
		            name: 'Outgoing',
		            y: 100,
		            sliced: false,
		            selected: true
		        }]
		    }]
		});
	 
	 
	 
	 
	
	 
	
	 
	 
 });
