package com.vehicle.controller;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.vehicle.dao.VehicleDAO;
import com.vehicle.model.Vehicle;

public class VehicleServlet extends HttpServlet {

    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        System.out.println("Servlet Started");

        String action = req.getParameter("action");

        VehicleDAO dao = new VehicleDAO();

        if ("add".equals(action)) {

            String vehicleNumber = req.getParameter("vehicleNumber");
            String ownerName = req.getParameter("ownerName");
            String brandName = req.getParameter("brandName");
            String model = req.getParameter("model");
            String insuranceType = req.getParameter("insuranceType");
            String fuelType = req.getParameter("fuelType");

            Vehicle v = new Vehicle(vehicleNumber, ownerName, brandName, model, insuranceType, fuelType);

            try {
                dao.addVehicle(v);

                res.sendRedirect(req.getContextPath() + "/addSuccess.html");

            } catch (Exception e) {
                e.printStackTrace();
            }

        }

        else if ("search".equals(action)) {

            String vehicleNumber = req.getParameter("vehicleNumber");

            try {

                String ownerName = dao.searchVehicle(vehicleNumber);

                res.setContentType("text/html");
                PrintWriter out = res.getWriter();

                out.println("<!DOCTYPE html>");
                out.println("<html>");
                out.println("<head>");
                out.println("<title>Search Result</title>");
                out.println("</head>");
                out.println("<body style='font-family:Arial;text-align:center;margin-top:100px;'>");

                if(ownerName != null){

                    out.println("<h2 style='color:green;'>Vehicle Found Successfully</h2>");
                    out.println("<h3>Owner Name : " + ownerName + "</h3>");

                } else {

                    out.println("<h2 style='color:red;'>Vehicle Not Found</h2>");
                    out.println("<h3>No vehicle exists with this Vehicle Number.</h3>");

                }

                out.println("<br><br>");
                out.println("<a href='searchVehicle.html'>Search Again</a>");
                out.println("<br><br>");
                out.println("<a href='dashboard.html'>Go to Dashboard</a>");
                out.println("</body>");
                out.println("</html>");

            } catch (Exception e) {
                e.printStackTrace();
            }

        }

        else if ("update".equals(action)) {

            String ownerName = req.getParameter("ownerName");
            String vehicleNumber = req.getParameter("vehicleNumber");

            try {

                dao.updateVehicle(vehicleNumber, ownerName);

                res.sendRedirect(req.getContextPath() + "/updateSuccess.html");

            } catch (Exception e) {
                e.printStackTrace();
            }

        }

        else if ("delete".equals(action)) {

            String vehicleNumber = req.getParameter("vehicleNumber");

            try {

                dao.deleteVehicle(vehicleNumber);

                res.sendRedirect(req.getContextPath() + "/deleteSuccess.html");

            } catch (Exception e) {
                e.printStackTrace();
            }

        }
    }
}