    <%@ page contentType="text/html;charset=UTF-8" language="java" %>
<jsp:include page="_header.jsp"/>
<div class="container">
  <h2>Đăng nhập (demo)</h2>
  <form method="post" action="${pageContext.request.contextPath}/login">
    <label>Tài khoản:</label>
    <input type="text" name="username" required/>
    <label>Mật khẩu:</label>
    <input type="password" name="password" required/>
    <button type="submit">Đăng nhập</button>
  </form>
  <p>Tip: nhập <b>admin</b> để có quyền ADMIN.</p>
</div>
<jsp:include page="_footer.jsp"/>
