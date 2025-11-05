<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt" %>

<!-- Fixed Top Navigation -->
<nav class="bg-gradient-to-r from-slate-900 to-slate-800 shadow-lg fixed top-0 w-full z-50">
    <div class="max-w-7xl mx-auto px-4 sm:px-6 lg:px-8">
        <div class="flex justify-between items-center h-16">
            <!-- Logo & Brand -->
            <div class="flex items-center space-x-3">
                <svg class="w-8 h-8 text-emerald-400" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                    <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M3 3h2l.4 2M7 13h10l4-8H5.4M7 13L5.4 5M7 13l-2.293 2.293c-.63.63-.184 1.707.707 1.707H17m0 0a2 2 0 100 4 2 2 0 000-4zm-8 2a2 2 0 11-4 0 2 2 0 014 0z"/>
                </svg>
                <a href="${pageContext.request.contextPath}/products" class="text-white text-xl font-bold tracking-wide">
                    <fmt:message key="app.title"/>
                </a>
            </div>

            <!-- Desktop Menu -->
            <div class="hidden md:flex items-center space-x-8">
                <a href="${pageContext.request.contextPath}/products?lang=${currentLang}" 
                   class="text-gray-300 hover:text-emerald-400 transition-colors duration-200 font-medium">
                    <fmt:message key="navbar.products"/>
                </a>
                <a href="${pageContext.request.contextPath}/about?lang=${currentLang}" 
                   class="text-gray-300 hover:text-emerald-400 transition-colors duration-200 font-medium">
                    <fmt:message key="navbar.about"/>
                </a>
                <a href="${pageContext.request.contextPath}/contact?lang=${currentLang}" 
                   class="text-gray-300 hover:text-emerald-400 transition-colors duration-200 font-medium">
                    <fmt:message key="navbar.contact"/>
                </a>
                
                <!-- Language Selector -->
                <div class="relative group">
                    <button class="flex items-center space-x-2 text-gray-300 hover:text-emerald-400 transition-colors duration-200 font-medium">
                        <svg class="w-5 h-5" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                            <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M3 5h12M9 3v2m1.048 9.5A18.022 18.022 0 016.412 9m6.088 9h7M11 21l5-10 5 10M12.751 5C11.783 10.77 8.07 15.61 3 18.129"/>
                        </svg>
                        <span class="uppercase text-sm font-semibold">${currentLang}</span>
                        <svg class="w-4 h-4" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                            <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M19 9l-7 7-7-7"/>
                        </svg>
                    </button>
                    
                    <!-- Dropdown -->
                    <div class="absolute right-0 mt-2 w-32 bg-white rounded-lg shadow-xl opacity-0 invisible group-hover:opacity-100 group-hover:visible transition-all duration-200">
                        <c:forEach items="${languages}" var="lang">
                            <a href="?lang=${lang.languageId}" 
                               class="block px-4 py-2 text-sm text-gray-700 hover:bg-emerald-50 hover:text-emerald-600 ${currentLang == lang.languageId ? 'bg-emerald-100 text-emerald-700 font-semibold' : ''} first:rounded-t-lg last:rounded-b-lg transition-colors duration-150">
                                ${lang.language}
                            </a>
                        </c:forEach>
                    </div>
                </div>
            </div>

            <!-- Mobile Menu Button -->
            <div class="md:hidden">
                <button id="mobile-menu-btn" class="text-gray-300 hover:text-white">
                    <svg class="w-6 h-6" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                        <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M4 6h16M4 12h16M4 18h16"/>
                    </svg>
                </button>
            </div>
        </div>
    </div>

    <!-- Mobile Menu -->
    <div id="mobile-menu" class="hidden md:hidden bg-slate-800 border-t border-slate-700">
        <div class="px-2 pt-2 pb-3 space-y-1">
            <a href="${pageContext.request.contextPath}/products?lang=${currentLang}" 
               class="block px-3 py-2 text-gray-300 hover:bg-slate-700 hover:text-emerald-400 rounded-md transition-colors duration-200">
                <fmt:message key="navbar.products"/>
            </a>
            <a href="${pageContext.request.contextPath}/about?lang=${currentLang}" 
               class="block px-3 py-2 text-gray-300 hover:bg-slate-700 hover:text-emerald-400 rounded-md transition-colors duration-200">
                <fmt:message key="navbar.about"/>
            </a>
            <a href="${pageContext.request.contextPath}/contact?lang=${currentLang}" 
               class="block px-3 py-2 text-gray-300 hover:bg-slate-700 hover:text-emerald-400 rounded-md transition-colors duration-200">
                <fmt:message key="navbar.contact"/>
            </a>
            
            <!-- Mobile Language Selector -->
            <div class="px-3 py-2">
                <p class="text-gray-400 text-xs uppercase mb-2"><fmt:message key="navbar.language"/></p>
                <c:forEach items="${languages}" var="lang">
                    <a href="?lang=${lang.languageId}" 
                       class="block py-1 text-sm ${currentLang == lang.languageId ? 'text-emerald-400 font-semibold' : 'text-gray-300'}">
                        ${lang.language}
                    </a>
                </c:forEach>
            </div>
        </div>
    </div>
</nav>

<!-- Spacer for fixed navbar -->
<div class="h-16"></div>

<script>
    // Mobile menu toggle
    document.getElementById('mobile-menu-btn')?.addEventListener('click', function() {
        const menu = document.getElementById('mobile-menu');
        menu.classList.toggle('hidden');
    });
</script>
