package com.mvc.controller;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

import com.mvc.bo.UserBO;
import com.mvc.exceptions.EmailIdAlreadyExistException;
import com.mvc.exceptions.RegistrationException;
import com.mvc.model.User;

/**
 * Servlet implementation class UserController
 */
@WebServlet("/UserController")
public class UserController extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public UserController() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		response.getWriter().append("Served at: ").append(request.getContextPath());
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String username=request.getParameter("username");
		String emailId=request.getParameter("emailId");
		String password=request.getParameter("password");
		User user=new User();
		user.setEmailId(emailId);
		user.setPassword(password);
		user.setUserName(username);
		System.out.println(user);
		UserBO userBo=new UserBO();
		RequestDispatcher dispatcher;
		try {
			if(userBo.registerUser(user)) {
				dispatcher=request.getRequestDispatcher("success.jsp");
				request.setAttribute("user", user);
			}else {
				dispatcher=request.getRequestDispatcher("registration.jsp");
				request.setAttribute("errMsg","Registration failure..");
			}
			dispatcher.forward(request, response);
		} catch (EmailIdAlreadyExistException | RegistrationException e) {
			dispatcher=request.getRequestDispatcher("registration.jsp");
			request.setAttribute("errMsg", e.getMessage());
			dispatcher.forward(request, response);
		}
	}

}
