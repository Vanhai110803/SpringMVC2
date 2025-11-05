<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<!-- Footer -->
<footer class="bg-gradient-to-r from-slate-900 to-slate-800 text-gray-300 mt-auto">
    <div class="max-w-7xl mx-auto px-4 sm:px-6 lg:px-8 py-8">
        <div class="grid grid-cols-1 md:grid-cols-3 gap-8">
            <!-- About Section -->
            <div>
                <h3 class="text-white font-bold text-lg mb-4">
                    <fmt:message key="footer.about.title"/>
                </h3>
                <p class="text-sm text-gray-400">
                    <fmt:message key="footer.about.description"/>
                </p>
            </div>

            <!-- Quick Links -->
            <div>
                <h3 class="text-white font-bold text-lg mb-4">
                    <fmt:message key="footer.links.title"/>
                </h3>
                <ul class="space-y-2 text-sm">
                    <li>
                        <a href="${pageContext.request.contextPath}/products?lang=${currentLang}" 
                           class="hover:text-emerald-400 transition-colors duration-200">
                            <fmt:message key="navbar.products"/>
                        </a>
                    </li>
                    <li>
                        <a href="${pageContext.request.contextPath}/about?lang=${currentLang}" 
                           class="hover:text-emerald-400 transition-colors duration-200">
                            <fmt:message key="navbar.about"/>
                        </a>
                    </li>
                    <li>
                        <a href="${pageContext.request.contextPath}/contact?lang=${currentLang}" 
                           class="hover:text-emerald-400 transition-colors duration-200">
                            <fmt:message key="navbar.contact"/>
                        </a>
                    </li>
                </ul>
            </div>

            <!-- Contact Info -->
            <div>
                <h3 class="text-white font-bold text-lg mb-4">
                    <fmt:message key="footer.contact.title"/>
                </h3>
                <ul class="space-y-2 text-sm">
                    <li class="flex items-center space-x-2">
                        <svg class="w-4 h-4 text-emerald-400" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                            <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M3 8l7.89 5.26a2 2 0 002.22 0L21 8M5 19h14a2 2 0 002-2V7a2 2 0 00-2-2H5a2 2 0 00-2 2v10a2 2 0 002 2z"/>
                        </svg>
                        <span>info@example.com</span>
                    </li>
                    <li class="flex items-center space-x-2">
                        <svg class="w-4 h-4 text-emerald-400" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                            <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M3 5a2 2 0 012-2h3.28a1 1 0 01.948.684l1.498 4.493a1 1 0 01-.502 1.21l-2.257 1.13a11.042 11.042 0 005.516 5.516l1.13-2.257a1 1 0 011.21-.502l4.493 1.498a1 1 0 01.684.949V19a2 2 0 01-2 2h-1C9.716 21 3 14.284 3 6V5z"/>
                        </svg>
                        <span>+84 123 456 789</span>
                    </li>
                </ul>
            </div>
        </div>

        <!-- Copyright -->
        <div class="border-t border-slate-700 mt-8 pt-6 text-center text-sm text-gray-400">
            <p>&copy; <%= java.time.Year.now().getValue() %> <fmt:message key="app.title"/>. <fmt:message key="footer.copyright"/></p>
        </div>
    </div>
</footer>
