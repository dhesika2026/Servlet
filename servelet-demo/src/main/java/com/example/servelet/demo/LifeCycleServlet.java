package com.example.servelet.demo;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.web.client.HttpServerErrorException;

import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/LifeCycle")
public class LifeCycleServlet extends HttpServlet {

    //init
    public void init(){
        System.out.println("Servlet in initizalize!");
    }
    //Service
    public void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException{
        PrintWriter output=response.getWriter();
        output.println("doGet service caller");
        System.out.println("Service caller");
    }
    //destroy
    public void destroy() {
        System.out.println("Servlet destoyes");
    }
}
