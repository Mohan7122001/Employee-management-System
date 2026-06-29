<html>
<body>
<h1 style="color: red;text-align: center">Employee Edit Form</h1>
<form action="/update" method="post" modelAttribute="employee">
    <table style="margin-left: auto;margin-right: auto">
        <tr>
            <td>Employee Number : </td>
            <td><input type="text" name="eno" value='${employee.eno}' readonly="readonly"></td>
        </tr>
        <tr>
            <td>Employee Name : </td>
            <td><input type="text" name="ename" value='${employee.ename}'></td>
        </tr>
        <tr>
            <td>Employee salary : </td>
            <td><input type="text" name="esal" value='${employee.esal}'></td>
        </tr>
        <tr>
            <td>Employee Address : </td>
            <td><input type="text" name="eaddr" value='${employee.eaddr}'></td>
        </tr>
        <tr>
            <td><input type="submit" value="UPDATE"></td>
        </tr>

    </table>

</form>
</body>
</html>