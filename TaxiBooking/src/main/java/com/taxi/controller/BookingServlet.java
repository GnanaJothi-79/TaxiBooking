package com.taxi.controller;

import com.taxi.model.Booking;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.io.IOException;

public class BookingServlet extends HttpServlet {

    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        String pickup = req.getParameter("pickup");
        String drop = req.getParameter("drop");
        String date = req.getParameter("date");

        Booking booking = new Booking(pickup, drop, date);

        HttpSession session = req.getSession();
        session.setAttribute("booking", booking);

        res.sendRedirect("jsp/success.jsp");
    }
}