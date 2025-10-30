package com.nauru.visa.interceptors;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.springframework.web.servlet.HandlerInterceptor;
import org.springframework.web.servlet.ModelAndView;

import com.nauru.visa.models.Users;

public class SessionHandlers implements HandlerInterceptor {

	@Override
	public void afterCompletion(HttpServletRequest arg0, HttpServletResponse arg1, Object arg2, Exception arg3)
			throws Exception {
		// TODO Auto-generated method stub
		//System.out.println("In After Completion");
		
	}

	@Override
	public void postHandle(HttpServletRequest arg0, HttpServletResponse arg1, Object arg2, ModelAndView arg3)
			throws Exception {
		// TODO Auto-generated method stub
		//System.out.println("In Post Handle");
		
	}

	@Override
	public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object arg2) throws Exception {
		// TODO Auto-generated method stub
		String uri = request.getServletPath();
		if(uri.contains("/resources") ||
				uri.contains("/restsample") ||
				uri.contains("onarrival/update") ||
				uri.contains("/initiate/forgetpassword")||
				uri.contains("/reset/password/") ||
				uri.contains("api") ||
				uri.contains("/upload/document")
				){
		return true;
		}
		if( !uri.endsWith("login")){
		Users user = (Users) request.getSession().getAttribute("LOGGEDIN_USER");
		if(user == null){
		response.sendRedirect("/visa/login");
		return false;
		}
		}
		return true;
		}

}
