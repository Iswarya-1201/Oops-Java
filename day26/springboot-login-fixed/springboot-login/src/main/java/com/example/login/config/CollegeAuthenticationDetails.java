package com.example.login.config;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.security.web.authentication.WebAuthenticationDetails;

public class CollegeAuthenticationDetails extends WebAuthenticationDetails {
    private final String collegeName;

    public CollegeAuthenticationDetails(HttpServletRequest request) {
        super(request);
        this.collegeName = request.getParameter("collegeName");
    }

    public String getCollegeName() {
        return collegeName;
    }
}
