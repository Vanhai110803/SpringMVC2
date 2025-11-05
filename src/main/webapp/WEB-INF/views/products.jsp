<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://www.springframework.org/tags" prefix="spring" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt" %>
<!DOCTYPE html>
<html lang="${currentLang}">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title><fmt:message key="app.title"/> - <fmt:message key="navbar.products"/></title>
    
    <!-- Tailwind CSS CDN -->
    <script src="https://cdn.tailwindcss.com"></script>
    
    <!-- Google Fonts -->
    <link rel="preconnect" href="https://fonts.googleapis.com">
    <link rel="preconnect" href="https://fonts.gstatic.com" crossorigin>
    <link href="https://fonts.googleapis.com/css2?family=Inter:wght@300;400;500;600;700&display=swap" rel="stylesheet">
    
    <style>
        body {
            font-family: 'Inter', sans-serif;
        }
    </style>
</head>
<body class="bg-gray-50 min-h-screen flex flex-col">
    
    <!-- Header -->
    <jsp:include page="_header.jsp"/>

    <!-- Main Content -->
    <main class="flex-grow">
        <div class="max-w-7xl mx-auto px-4 sm:px-6 lg:px-8 py-8">
            
            <!-- Page Header -->
            <div class="mb-8">
                <h1 class="text-3xl font-bold text-gray-900 mb-2">
                    <fmt:message key="product.list.header"/>
                </h1>
                <p class="text-gray-600">
                    <fmt:message key="product.list.subtitle"/>
                </p>
            </div>

            <!-- Products Grid -->
            <c:choose>
                <c:when test="${not empty products}">
                    <div class="grid grid-cols-1 md:grid-cols-2 lg:grid-cols-3 gap-6">
                        <c:forEach items="${products}" var="product">
                            <!-- Product Card -->
                            <div class="bg-white rounded-xl shadow-md hover:shadow-xl transition-shadow duration-300 overflow-hidden group">
                                <!-- Product Image Placeholder -->
                                <div class="h-48 bg-gradient-to-br from-emerald-400 to-emerald-600 relative overflow-hidden">
                                    <div class="absolute inset-0 flex items-center justify-center">
                                        <svg class="w-20 h-20 text-white opacity-50" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                                            <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M20 7l-8-4-8 4m16 0l-8 4m8-4v10l-8 4m0-10L4 7m8 4v10M4 7v10l8 4"/>
                                        </svg>
                                    </div>
                                    <!-- Category Badge -->
                                    <div class="absolute top-4 right-4">
                                        <span class="bg-white/90 backdrop-blur-sm text-emerald-700 text-xs font-semibold px-3 py-1 rounded-full">
                                            ${product.categoryName}
                                        </span>
                                    </div>
                                </div>

                                <!-- Product Info -->
                                <div class="p-6">
                                    <h3 class="text-lg font-bold text-gray-900 mb-2 line-clamp-1">
                                        ${product.productName}
                                    </h3>
                                    <p class="text-gray-600 text-sm mb-4 line-clamp-2 h-10">
                                        ${product.productDescription}
                                    </p>

                                    <!-- Price & Weight -->
                                    <div class="flex justify-between items-center mb-4">
                                        <div>
                                            <p class="text-xs text-gray-500 uppercase tracking-wide">
                                                <fmt:message key="product.price.label"/>
                                            </p>
                                            <p class="text-2xl font-bold text-emerald-600">
                                                <fmt:formatNumber value="${product.price}" type="number" maxFractionDigits="2"/>
                                                <span class="text-lg"><fmt:message key="currency.symbol"/></span>
                                            </p>
                                        </div>
                                        <c:if test="${product.weight != null}">
                                            <div class="text-right">
                                                <p class="text-xs text-gray-500 uppercase tracking-wide">
                                                    <fmt:message key="product.weight.label"/>
                                                </p>
                                                <p class="text-sm font-semibold text-gray-700">
                                                    <fmt:formatNumber value="${product.weight}" type="number" maxFractionDigits="2"/> kg
                                                </p>
                                            </div>
                                        </c:if>
                                    </div>

                                    <!-- Action Button -->
                                    <c:url value="/products/detail/${product.productId}" var="detailUrl">
                                        <c:param name="lang" value="${currentLang}"/>
                                    </c:url>
                                    <a href="${detailUrl}" 
                                       class="block w-full bg-emerald-600 hover:bg-emerald-700 text-white text-center font-semibold py-3 rounded-lg transition-colors duration-200 group-hover:shadow-md">
                                        <fmt:message key="view.detail"/>
                                    </a>
                                </div>
                            </div>
                        </c:forEach>
                    </div>
                </c:when>
                <c:otherwise>
                    <!-- Empty State -->
                    <div class="text-center py-16">
                        <svg class="w-24 h-24 mx-auto text-gray-400 mb-4" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                            <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M20 13V6a2 2 0 00-2-2H6a2 2 0 00-2 2v7m16 0v5a2 2 0 01-2 2H6a2 2 0 01-2-2v-5m16 0h-2.586a1 1 0 00-.707.293l-2.414 2.414a1 1 0 01-.707.293h-3.172a1 1 0 01-.707-.293l-2.414-2.414A1 1 0 006.586 13H4"/>
                        </svg>
                        <h3 class="text-xl font-semibold text-gray-700 mb-2">
                            <fmt:message key="no.products"/>
                        </h3>
                        <p class="text-gray-500">
                            <fmt:message key="no.products.message"/>
                        </p>
                    </div>
                </c:otherwise>
            </c:choose>

        </div>
    </main>

    <!-- Footer -->
    <jsp:include page="_footer.jsp"/>

</body>
</html>