<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
    <title>Index</title>
    <link rel="stylesheet" href="css/indexStyle.css">
</head>
<body>

    <c:if test="${not empty errorMessage}">
        <div class ="error-message">
            ${errorMessage}
        </div>
    </c:if>

    <div class="wrapper">
        <h3>Series Calculation</h3>
        <form action="series-servlet" method="GET">
            <div class="inputs-container">
                <div class="input-group">
                    <label>x:</label>
                    <input type="text" name="x" required>
                </div>
                <div class="input-group">
                    <label>n:</label>
                    <input type="text" name="n" required>
                </div>
                <div class="input-group">
                    <label>e1:</label>
                    <input type="text" name="e1" required>
                </div>
                <div class="input-group">
                    <label>e2:</label>
                    <input type="text" name="e2" required>
                </div>
            </div>
            <button type="submit">Calculate</button>
        </form>

        <h3>Function Tabulation</h3>
        <form action="tabulation-servlet" method="GET">
            <div class="inputs-container">
                <div class="input-group">
                    <label>a:</label>
                    <input type="text" name="a" required>
                </div>
                <div class="input-group">
                    <label>b:</label>
                    <input type="text" name="b" required>
                </div>
                <div class="input-group">
                    <label>h:</label>
                    <input type="text" name="h" required>
                </div>
            </div>
            <button type="submit">Tabulate</button>
        </form>
    </div>

</body>
</html>