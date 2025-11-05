<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt" %>
<!DOCTYPE html>
<html lang="${currentLang}">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title><fmt:message key="about.page.title"/> - <fmt:message key="app.title"/></title>
    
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
        <div class="max-w-6xl mx-auto px-4 sm:px-6 lg:px-8 py-12">
            
            <!-- Hero Section -->
            <div class="text-center mb-16">
                <h1 class="text-4xl md:text-5xl font-bold text-gray-900 mb-4">
                    <fmt:message key="about.hero.title"/>
                </h1>
                <p class="text-xl text-gray-600 max-w-3xl mx-auto">
                    <fmt:message key="about.hero.subtitle"/>
                </p>
            </div>

            <!-- Mission Section -->
            <div class="bg-white rounded-xl shadow-md p-8 md:p-12 mb-12">
                <div class="grid grid-cols-1 md:grid-cols-2 gap-12 items-center">
                    <div>
                        <div class="inline-flex items-center justify-center w-16 h-16 bg-emerald-100 rounded-full mb-6">
                            <svg class="w-8 h-8 text-emerald-600" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                                <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M13 10V3L4 14h7v7l9-11h-7z"/>
                            </svg>
                        </div>
                        <h2 class="text-3xl font-bold text-gray-900 mb-4">
                            <fmt:message key="about.mission.title"/>
                        </h2>
                        <p class="text-gray-700 leading-relaxed mb-4">
                            <fmt:message key="about.mission.description1"/>
                        </p>
                        <p class="text-gray-700 leading-relaxed">
                            <fmt:message key="about.mission.description2"/>
                        </p>
                    </div>
                    <div class="h-80 bg-gradient-to-br from-emerald-400 to-emerald-600 rounded-xl flex items-center justify-center">
                        <svg class="w-40 h-40 text-white opacity-50" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                            <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M3.055 11H5a2 2 0 012 2v1a2 2 0 002 2 2 2 0 012 2v2.945M8 3.935V5.5A2.5 2.5 0 0010.5 8h.5a2 2 0 012 2 2 2 0 104 0 2 2 0 012-2h1.064M15 20.488V18a2 2 0 012-2h3.064M21 12a9 9 0 11-18 0 9 9 0 0118 0z"/>
                        </svg>
                    </div>
                </div>
            </div>

            <!-- Features Grid -->
            <div class="mb-16">
                <h2 class="text-3xl font-bold text-gray-900 text-center mb-12">
                    <fmt:message key="about.features.title"/>
                </h2>
                <div class="grid grid-cols-1 md:grid-cols-3 gap-8">
                    
                    <!-- Feature 1 -->
                    <div class="bg-white rounded-xl shadow-md p-8 text-center hover:shadow-xl transition-shadow duration-300">
                        <div class="inline-flex items-center justify-center w-16 h-16 bg-blue-100 rounded-full mb-6">
                            <svg class="w-8 h-8 text-blue-600" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                                <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M3 15a4 4 0 004 4h9a5 5 0 10-.1-9.999 5.002 5.002 0 10-9.78 2.096A4.001 4.001 0 003 15z"/>
                            </svg>
                        </div>
                        <h3 class="text-xl font-bold text-gray-900 mb-3">
                            <fmt:message key="about.feature1.title"/>
                        </h3>
                        <p class="text-gray-600">
                            <fmt:message key="about.feature1.description"/>
                        </p>
                    </div>

                    <!-- Feature 2 -->
                    <div class="bg-white rounded-xl shadow-md p-8 text-center hover:shadow-xl transition-shadow duration-300">
                        <div class="inline-flex items-center justify-center w-16 h-16 bg-purple-100 rounded-full mb-6">
                            <svg class="w-8 h-8 text-purple-600" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                                <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M3 5h12M9 3v2m1.048 9.5A18.022 18.022 0 016.412 9m6.088 9h7M11 21l5-10 5 10M12.751 5C11.783 10.77 8.07 15.61 3 18.129"/>
                            </svg>
                        </div>
                        <h3 class="text-xl font-bold text-gray-900 mb-3">
                            <fmt:message key="about.feature2.title"/>
                        </h3>
                        <p class="text-gray-600">
                            <fmt:message key="about.feature2.description"/>
                        </p>
                    </div>

                    <!-- Feature 3 -->
                    <div class="bg-white rounded-xl shadow-md p-8 text-center hover:shadow-xl transition-shadow duration-300">
                        <div class="inline-flex items-center justify-center w-16 h-16 bg-orange-100 rounded-full mb-6">
                            <svg class="w-8 h-8 text-orange-600" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                                <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M12 18h.01M8 21h8a2 2 0 002-2V5a2 2 0 00-2-2H8a2 2 0 00-2 2v14a2 2 0 002 2z"/>
                            </svg>
                        </div>
                        <h3 class="text-xl font-bold text-gray-900 mb-3">
                            <fmt:message key="about.feature3.title"/>
                        </h3>
                        <p class="text-gray-600">
                            <fmt:message key="about.feature3.description"/>
                        </p>
                    </div>

                </div>
            </div>

            <!-- Tech Stack -->
            <div class="bg-gradient-to-r from-slate-900 to-slate-800 rounded-xl shadow-xl p-8 md:p-12 text-white">
                <h2 class="text-3xl font-bold text-center mb-8">
                    <fmt:message key="about.tech.title"/>
                </h2>
                <div class="grid grid-cols-2 md:grid-cols-4 gap-6">
                    
                    <div class="text-center">
                        <div class="bg-white/10 backdrop-blur-sm rounded-lg p-6 mb-3 hover:bg-white/20 transition-colors duration-200">
                            <p class="text-2xl font-bold">Spring MVC</p>
                        </div>
                        <p class="text-sm text-gray-400"><fmt:message key="about.tech.framework"/></p>
                    </div>

                    <div class="text-center">
                        <div class="bg-white/10 backdrop-blur-sm rounded-lg p-6 mb-3 hover:bg-white/20 transition-colors duration-200">
                            <p class="text-2xl font-bold">JSP/JSTL</p>
                        </div>
                        <p class="text-sm text-gray-400"><fmt:message key="about.tech.view"/></p>
                    </div>

                    <div class="text-center">
                        <div class="bg-white/10 backdrop-blur-sm rounded-lg p-6 mb-3 hover:bg-white/20 transition-colors duration-200">
                            <p class="text-2xl font-bold">i18n</p>
                        </div>
                        <p class="text-sm text-gray-400"><fmt:message key="about.tech.multilang"/></p>
                    </div>

                    <div class="text-center">
                        <div class="bg-white/10 backdrop-blur-sm rounded-lg p-6 mb-3 hover:bg-white/20 transition-colors duration-200">
                            <p class="text-2xl font-bold">Tailwind</p>
                        </div>
                        <p class="text-sm text-gray-400"><fmt:message key="about.tech.ui"/></p>
                    </div>

                </div>
            </div>

            <!-- CTA Section -->
            <div class="text-center mt-16">
                <h2 class="text-2xl font-bold text-gray-900 mb-4">
                    <fmt:message key="about.cta.title"/>
                </h2>
                <p class="text-gray-600 mb-8 max-w-2xl mx-auto">
                    <fmt:message key="about.cta.description"/>
                </p>
                <div class="flex flex-col sm:flex-row gap-4 justify-center">
                    <a href="${pageContext.request.contextPath}/products?lang=${currentLang}" 
                       class="inline-flex items-center justify-center px-8 py-3 bg-emerald-600 hover:bg-emerald-700 text-white font-semibold rounded-lg transition-colors duration-200">
                        <fmt:message key="about.cta.browse"/>
                        <svg class="w-5 h-5 ml-2" fill="none" stroke="currentColor" viewBox="0 0 24 24">
                            <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M14 5l7 7m0 0l-7 7m7-7H3"/>
                        </svg>
                    </a>
                    <a href="${pageContext.request.contextPath}/contact?lang=${currentLang}" 
                       class="inline-flex items-center justify-center px-8 py-3 bg-slate-800 hover:bg-slate-900 text-white font-semibold rounded-lg transition-colors duration-200">
                        <fmt:message key="about.cta.contact"/>
                    </a>
                </div>
            </div>

        </div>
    </main>

    <!-- Footer -->
    <jsp:include page="_footer.jsp"/>

</body>
</html>
