<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://www.springframework.org/tags" prefix="spring" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt" %>
<!DOCTYPE html>
<html lang="${currentLang}">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title><fmt:message key="product.detail.title"/> - ${product.productName}</title>
    
    <!-- Tailwind CSS CDN -->
    <script src="https://cdn.tailwindcss.com"></script>
    
    <!-- Google Fonts -->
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
        <div class="max-w-5xl mx-auto px-4 sm:px-6 lg:px-8 py-8">
            
            <!-- Breadcrumb -->
            <nav class="mb-6">
                <ol class="flex items-center space-x-2 text-sm text-gray-600">
                    <li>
                        <a href="${pageContext.request.contextPath}/products?lang=${currentLang}" 
                           class="hover:text-emerald-600 transition-colors duration-200">
                            <fmt:message key="navbar.products"/>
                        </a>
                    </li>
                    <li>
                        <svg class="w-4 h-4" fill="currentColor" viewBox="0 0 20 20">
                            <path fill-rule="evenodd" d="M7.293 14.707a1 1 0 010-1.414L10.586 10 7.293 6.707a1 1 0 011.414-1.414l4 4a1 1 0 010 1.414l-4 4a1 1 0 01-1.414 0z" clip-rule="evenodd"/>
                        </svg>
                    </li>
                    <li class="font-semibold text-gray-900 truncate">
                        ${product.productName}
                    </li>
                </ol>
            </nav>

            <!-- Product Detail Card -->
            <div class="bg-white rounded-xl shadow-lg overflow-hidden">
                <div class="grid grid-cols-1 md:grid-cols-2 gap-0">
                    
                    <!-- Product Image -->
                    <div class="h-96 md:h-auto bg-gradient-to-br from-emerald-400 to-emerald-600 relative">
                        <div class="absolute inset-0 flex items-center justify-center">
                            <svg class="w-32 h-32 text-white opacity-50" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                                <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M20 7l-8-4-8 4m16 0l-8 4m8-4v10l-8 4m0-10L4 7m8 4v10M4 7v10l8 4"/>
                            </svg>
                        </div>
                        <!-- Product ID Badge -->
                        <div class="absolute top-6 left-6">
                            <span class="bg-white/90 backdrop-blur-sm text-gray-700 text-sm font-mono font-bold px-4 py-2 rounded-lg shadow-md">
                                ID: ${product.productId}
                            </span>
                        </div>
                    </div>

                    <!-- Product Information -->
                    <div class="p-8 md:p-10">
                        <!-- Category Badge -->
                        <div class="mb-4">
                            <span class="inline-flex items-center bg-emerald-100 text-emerald-700 text-sm font-semibold px-4 py-1.5 rounded-full">
                                <svg class="w-4 h-4 mr-2" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                                    <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M7 7h.01M7 3h5c.512 0 1.024.195 1.414.586l7 7a2 2 0 010 2.828l-7 7a2 2 0 01-2.828 0l-7-7A1.994 1.994 0 013 12V7a4 4 0 014-4z"/>
                                </svg>
                                ${product.categoryName}
                            </span>
                        </div>

                        <!-- Product Name -->
                        <h1 class="text-3xl md:text-4xl font-bold text-gray-900 mb-4">
                            ${product.productName}
                        </h1>

                        <!-- Price -->
                        <div class="mb-6 pb-6 border-b border-gray-200">
                            <p class="text-sm text-gray-500 uppercase tracking-wide mb-2">
                                <fmt:message key="product.price.label"/>
                            </p>
                            <p class="text-4xl font-bold text-emerald-600">
                                <fmt:formatNumber value="${product.price}" type="number" maxFractionDigits="2"/>
                                <span class="text-2xl"><fmt:message key="currency.symbol"/></span>
                            </p>
                        </div>

                        <!-- Description -->
                        <div class="mb-6">
                            <h2 class="text-lg font-semibold text-gray-900 mb-3">
                                <fmt:message key="product.description.label"/>
                            </h2>
                            <p class="text-gray-700 leading-relaxed">
                                ${product.productDescription}
                            </p>
                        </div>

                        <!-- Weight Info -->
                        <c:if test="${product.weight != null}">
                            <div class="flex items-center space-x-3 bg-gray-50 rounded-lg p-4 mb-6">
                                <svg class="w-6 h-6 text-emerald-600" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                                    <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M3 6l3 1m0 0l-3 9a5.002 5.002 0 006.001 0M6 7l3 9M6 7l6-2m6 2l3-1m-3 1l-3 9a5.002 5.002 0 006.001 0M18 7l3 9m-3-9l-6-2m0-2v2m0 16V5m0 16H9m3 0h3"/>
                                </svg>
                                <div>
                                    <p class="text-sm text-gray-600">
                                        <fmt:message key="product.weight.label"/>
                                    </p>
                                    <p class="text-lg font-semibold text-gray-900">
                                        <fmt:formatNumber value="${product.weight}" type="number" maxFractionDigits="2"/> kg
                                    </p>
                                </div>
                            </div>
                        </c:if>

                        <!-- Back Button -->
                        <a href="${pageContext.request.contextPath}/products?lang=${currentLang}" 
                           class="inline-flex items-center justify-center w-full bg-slate-800 hover:bg-slate-900 text-white font-semibold py-3 px-6 rounded-lg transition-colors duration-200">
                            <svg class="w-5 h-5 mr-2" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                                <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M10 19l-7-7m0 0l7-7m-7 7h18"/>
                            </svg>
                            <fmt:message key="back.to.list"/>
                        </a>
                    </div>
                </div>
            </div>

        </div>
    </main>

    <!-- Footer -->
    <jsp:include page="_footer.jsp"/>

</body>
</html>
