<%@ page import="org.springframework.validation.BindingResult, org.springframework.validation.ObjectError" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Validation Failed</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            background-color: #fef2f2;
            text-align: center;
            margin-top: 80px;
        }
        .error-box {
            display: inline-block;
            background: #fff;
            border: 1px solid #f5c6cb;
            padding: 30px;
            border-radius: 10px;
            box-shadow: 0 4px 10px rgba(0,0,0,0.1);
        }
        h2 { color: #d9534f; }
        ul { text-align: left; color: #a94442; }
        a { text-decoration: none; color: #a94442; font-weight: bold; }
    </style>
</head>
<body>
    <div class="error-box">
        <h2>❌ Validation Failed</h2>
        <p>Please fix the following issues:</p>
        <ul>
            <%
                BindingResult bindingResult = (BindingResult) request.getAttribute("org.springframework.validation.BindingResult.food");
                if (bindingResult != null) {
                    for (ObjectError error : bindingResult.getAllErrors()) {
                        out.println("<li>" + error.getDefaultMessage() + "</li>");
                    }
                } else {
                    out.println("<li>No validation errors found.</li>");
                }
            %>
        </ul>
        <a href="register">🔙 Back to Registration</a>
    </div>
</body>
</html>
