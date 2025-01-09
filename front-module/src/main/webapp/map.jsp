<%@ page import="com.geomarvel.entities.Position" %>
<%@ page import="java.util.List" %>
<%@ page contentType="text/html" pageEncoding="UTF-8" %>
<%
    List<Position> positions = (List<Position>) request.getAttribute("positions");
%>
<!DOCTYPE html>
<html>
<head>
    <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
    <title>GeoMarvel</title>
    <link rel="icon" href="media/favicon.png" type="image/png">
    <link rel="stylesheet" href="style/bootstrap.min.css">
    <link rel="stylesheet" href="style/ol.css" type="text/css">
    <link rel="stylesheet" href="style/main.css" type="text/css">
    <script src="script/jquery-1.11.3.min.js"></script>
    <script src="script/bootstrap.min.js"></script>
    <script src="script/ol.js"></script>
    <script src="script/main.js"></script>
    <script type="text/javascript">
        $(function () {
            var myMap = init();

            <% for (Position p : positions) { %>
            addPoint(myMap, <%= p.getLatitude() %>, <%= p.getLongitude() %>, <%= p.getUserId() %>);
            <% } %>

            finalize(myMap);
        });
    </script>
</head>
<body>
<div class="container-fluid">
    <div class="row-fluid">
        <div class="span12">
            <div id="MyMap" class="map">
                <div id="popup"></div>
            </div>
        </div>
    </div>
</div>
</body>
</html>
