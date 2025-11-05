<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<jsp:include page="_header.jsp"/>
<div class="container">
  <h2>403 - Không có quyền truy cập</h2>
  <p>Bạn không có quyền truy cập vào tài nguyên này.</p>
  <a href="${pageContext.request.contextPath}/login">Đăng nhập</a>
</div>
<jsp:include page="_footer.jsp"/>
