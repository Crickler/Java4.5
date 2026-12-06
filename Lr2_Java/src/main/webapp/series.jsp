<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <Title>Series</Title>
    <link rel="stylesheet" href="css/SeriesStyle.css">
</head>
<body>

    <h2>Results</h2>

    <p><b>Input parameters:</b> x = ${x}, n = ${n}, e1 = ${e1}, e2 = ${e2}</p>

    <table>
        <tr>
            <th></th>
            <th>e1</th>
            <th>e2</th>
        </tr>
        <tr>
            <td>Steps(n)</td>
            <td>${count1}</td>
            <td>${count2}</td>
        </tr>
        <tr>
            <td>Sum of n steps</td>
            <td>${sumN1}</td>
            <td>${sumN2}</td>
        </tr>
        <tr>
            <td>Sum with precision</td>
            <td>${sumE1}</td>
            <td>${sumE2}</td>
        </tr>
        <tr>
            <td>Exact value f(x)</td>
            <td>${exact1}</td>
            <td>${exact2}</td>
        </tr>
    </table>

    <br>
    <a href='index.jsp'>Back to Main Page</a>

</body>
</html>