<html>
<body>
<h2 style="color: red; text-align: center">Employee Add Form</h2>
<form method="post" action="/add" modelAttribute="employee">
    <table style="margin-left: auto;margin-right: auto">
        <tr>
            <td>Employee Number</td>
            <td><input type="text" name="eno"/></td>
        </tr>
        <tr>
            <td>Employee Name</td>
            <td><input type="text" name="ename"/></td>
        </tr>
        <tr>
            <td>Employee Salary</td>
            <td><input type="text" name="esal"/></td>
        </tr>
        <tr>
            <td>Employee Address</td>
            <td><input type="text" name="eaddr"/></td>
        </tr>
        <tr>
            <td><input type="submit" value="ADD"/></td>
        </tr>
    </table>
</form>
</body>
</html>