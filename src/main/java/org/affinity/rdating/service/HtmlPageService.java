/*
  Copyright 2025, Upvote Dating. All rights reserved.
*/
package org.affinity.rdating.service;

import org.springframework.stereotype.Service;

@Service
public class HtmlPageService {

  public String getWelcomeScreenHtml(String redirectUrl) {
    StringBuilder sb = new StringBuilder();
    sb.append("<!DOCTYPE html>\n");
    sb.append("<html lang=\"en\">\n");
    sb.append("<head>\n");
    sb.append("    <meta charset=\"UTF-8\">\n");
    sb.append("    <meta name=\"viewport\" content=\"width=device-width, initial-scale=1.0\">\n");
    sb.append("    <title>Upvote Dating</title>\n");
    sb.append("    <style>\n");
    sb.append(
        "        body { margin: 0; padding: 0; background: linear-gradient(135deg, #667eea 0%, #764ba2 100%); height: 100vh; display: flex; justify-content: center; align-items: center; overflow: hidden; }\n");
    sb.append(
        "        .container { position: relative; width: 100%; height: 100%; display: flex; justify-content: center; align-items: center; }\n");
    sb.append(
        "        .phone { width: 70px; height: 140px; background: #2c2c2c; border-radius: 25px; position: absolute; display: flex; justify-content: center; align-items: center; box-shadow: 0 8px 25px rgba(0,0,0,0.4); border: 1px solid #1a1a1a; }\n");
    sb.append(
        "        .phone::before { content: ''; width: 54px; height: 108px; background: #fff; border: 1px solid #ddd; border-radius: 20px; position: relative; box-shadow: inset 0 0 10px rgba(0,0,0,0.1); }\n");
    sb.append(
        "        .phone::after { content: ''; width: 8px; height: 8px; background: #333; border-radius: 50%; position: absolute; top: 15px; z-index: 2; }\n");
    sb.append("        .phone-left { left: -100px; animation: moveLeft 3s ease-in-out 1; }\n");
    sb.append("        .phone-right { right: -100px; animation: moveRight 3s ease-in-out 1; }\n");
    sb.append(
        "        .heart { position: absolute; font-size: 60px; color: #0066ff; opacity: 0; animation: heartBeat 3s ease-in-out 1; z-index: 10; }\n");
    sb.append(
        "        .welcome-text { position: absolute; font-size: 28px; color: #0066ff; opacity: 0; animation: heartBeat 3s ease-in-out 1; z-index: 10; font-family: Arial, sans-serif; font-weight: bold; text-shadow: 2px 2px 4px rgba(0,0,0,0.3); top: calc(50% + 40px); }\n");
    sb.append(
        "        @keyframes moveLeft { 0% { left: -100px; } 40% { left: calc(50% - 50px); } 60% { left: calc(50% - 50px); } 100% { left: -100px; } }\n");
    sb.append(
        "        @keyframes moveRight { 0% { right: -100px; } 40% { right: calc(50% - 50px); } 60% { right: calc(50% - 50px); } 100% { right: -100px; } }\n");
    sb.append(
        "        @keyframes heartBeat { 0% { opacity: 0; transform: scale(0); } 40% { opacity: 1; transform: scale(1.2); } 50% { opacity: 1; transform: scale(1); } 60% { opacity: 1; transform: scale(1.2); } 70% { opacity: 1; transform: scale(1); } 100% { opacity: 0; transform: scale(0); } }\n");
    sb.append(
        "        .title { position: absolute; top: 50px; color: white; font-family: Arial, sans-serif; font-size: 24px; text-align: center; text-shadow: 2px 2px 4px rgba(0,0,0,0.5); }\n");
    sb.append("    </style>\n");
    sb.append("</head>\n");
    sb.append("<body>\n");
    sb.append("    <div class=\"container\">\n");
    sb.append("        <div class=\"phone phone-left\"></div>\n");
    sb.append("        <div class=\"phone phone-right\"></div>\n");
    sb.append("        <div class=\"welcome-text\">Welcome to Upvote Dating</div>\n");
    sb.append("        <div class=\"heart\">💙</div>\n");
    sb.append("    </div>\n");
    sb.append("    <script>\n");
    sb.append("        setTimeout(function() {\n");
    sb.append("            window.location.href = '").append(redirectUrl).append("';\n");
    sb.append("        }, 3000);\n");
    sb.append("    </script>\n");
    sb.append("</body>\n");
    sb.append("</html>\n");
    return sb.toString();
  }

  public String getWelcomeScreenHtml2(String redirectUrl) {
    String sb =
        "<!DOCTYPE html>\n"
            + "<html lang=\"en\">\n"
            + "<head>\n"
            + "    <meta charset=\"UTF-8\">\n"
            + "    <meta name=\"viewport\" content=\"width=device-width, initial-scale=1.0\">\n"
            + "    <title>Phone Dating Animation</title>\n"
            + "    <style>\n"
            + "        body {\n            margin: 0;\n            padding: 0;\n            background: linear-gradient(135deg, rgba(255, 255, 255, 0.8), rgba(255, 255, 255, 0.6)), url('red-arrow-banner.png');\n            background-size: cover;\n            background-position: center;\n            background-repeat: no-repeat;\n            height: 100vh;\n            display: flex;\n            justify-content: center;\n            align-items: center;\n            overflow: hidden;\n        }\n\n        .container {\n            position: relative;\n            width: 100%;\n            height: 100%;\n            display: flex;\n            justify-content: center;\n            align-items: center;\n        }\n\n        .phone {\n            width: 70px;\n            height: 140px;\n            background: #2c2c2c;\n            border-radius: 25px;\n            position: absolute;\n            display: flex;\n            justify-content: center;\n            align-items: center;\n            box-shadow: 0 8px 25px rgba(0,0,0,0.4);\n            border: 1px solid #1a1a1a;\n        }\n\n        .phone::before {\n            content: '';\n            width: 54px;\n            height: 108px;\n            background: #fff;\n            border: 1px solid #ddd;\n            border-radius: 20px;\n            position: relative;\n            box-shadow: inset 0 0 10px rgba(0,0,0,0.1);\n        }\n\n        .phone::after {\n            content: '';\n            width: 8px;\n            height: 8px;\n            background: #333;\n            border-radius: 50%;\n            position: absolute;\n            top: 15px;\n            z-index: 2;\n        }\n\n        .phone-left {\n            left: -100px;\n            animation: moveLeft 3s ease-in-out 1;\n        }\n\n        .phone-right {\n            right: -100px;\n            animation: moveRight 3s ease-in-out 1;\n        }\n\n        .heart {\n            position: absolute;\n            font-size: 60px;\n            color: #ff0000;\n            opacity: 0;\n            animation: heartBeat 3s ease-in-out 1;\n            z-index: 10;\n        }\n\n        .welcome-text {\n            position: absolute;\n            font-size: 28px;\n            color: #ff1900;\n            opacity: 0;\n            animation: heartBeat 3s ease-in-out 1;\n            z-index: 10;\n            font-family: Arial, sans-serif;\n            font-weight: bold;\n            text-shadow: 2px 2px 4px rgba(0,0,0,0.3);\n            top: calc(50% + 40px);\n        }\n\n        @keyframes moveLeft {\n            0% { left: -100px; }\n            40% { left: calc(50% - 50px); }\n            60% { left: calc(50% - 50px); }\n            100% { left: -100px; }\n        }\n\n        @keyframes moveRight {\n            0% { right: -100px; }\n            40% { right: calc(50% - 50px); }\n            60% { right: calc(50% - 50px); }\n            100% { right: -100px; }\n        }\n\n        @keyframes heartBeat {\n            0% { opacity: 0; transform: scale(0); }\n            40% { opacity: 1; transform: scale(1.2); }\n            50% { opacity: 1; transform: scale(1); }\n            60% { opacity: 1; transform: scale(1.2); }\n            70% { opacity: 1; transform: scale(1); }\n            100% { opacity: 0; transform: scale(0); }\n        }\n\n        .title {\n            position: absolute;\n            top: 50px;\n            color: white;\n            font-family: Arial, sans-serif;\n            font-size: 24px;\n            text-align: center;\n            text-shadow: 2px 2px 4px rgba(0,0,0,0.5);\n        }\n\n        /* Mobile Responsive Styles */\n        @media (max-width: 768px) {\n            .phone {\n                width: 50px;\n                height: 100px;\n                border-radius: 20px;\n            }\n\n            .phone::before {\n                width: 38px;\n                height: 76px;\n                border-radius: 15px;\n            }\n\n            .phone::after {\n                width: 6px;\n                height: 6px;\n                top: 12px;\n            }\n\n            .heart {\n                font-size: 40px;\n            }\n\n            .welcome-text {\n                font-size: 20px;\n                top: calc(50% + 30px);\n            }\n\n            .title {\n                font-size: 18px;\n                top: 30px;\n            }\n\n            /* Adjust phone positions for mobile */\n            .phone-left {\n                left: -60px;\n            }\n\n            .phone-right {\n                right: -60px;\n            }\n\n            @keyframes moveLeft {\n                0% { left: -60px; }\n                40% { left: calc(50% - 35px); }\n                60% { left: calc(50% - 35px); }\n                100% { left: -60px; }\n            }\n\n            @keyframes moveRight {\n                0% { right: -60px; }\n                40% { right: calc(50% - 35px); }\n                60% { right: calc(50% - 35px); }\n                100% { right: -60px; }\n            }\n        }\n\n        /* Small mobile devices */\n        @media (max-width: 480px) {\n            .phone {\n                width: 40px;\n                height: 80px;\n                border-radius: 15px;\n            }\n\n            .phone::before {\n                width: 30px;\n                height: 60px;\n                border-radius: 12px;\n            }\n\n            .phone::after {\n                width: 5px;\n                height: 5px;\n                top: 10px;\n            }\n\n            .heart {\n                font-size: 32px;\n            }\n\n            .welcome-text {\n                font-size: 16px;\n                top: calc(50% + 25px);\n            }\n\n            .title {\n                font-size: 16px;\n                top: 20px;\n            }\n\n            /* Adjust phone positions for small mobile */\n            .phone-left {\n                left: -50px;\n            }\n\n            .phone-right {\n                right: -50px;\n            }\n\n            @keyframes moveLeft {\n                0% { left: -50px; }\n                40% { left: calc(50% - 30px); }\n                60% { left: calc(50% - 30px); }\n                100% { left: -50px; }\n            }\n\n            @keyframes moveRight {\n                0% { right: -50px; }\n                40% { right: calc(50% - 30px); }\n                60% { right: calc(50% - 30px); }\n                100% { right: -50px; }\n            }\n        }\n"
            + "    </style>\n"
            + "</head>\n"
            + "<body>\n"
            + "<div class=\"container\">\n"
            + "    <div class=\"phone phone-left\"></div>\n"
            + "    <div class=\"phone phone-right\"></div>\n"
            + "    <div class=\"welcome-text\">Welcome to RDating</div>\n"
            + "    <div class=\"heart\">❤️</div>\n"
            + "</div>\n"
            + "<script>\n"
            + "    setTimeout(function() {\n"
            + "        window.location.href = '"
            + redirectUrl
            + "';\n"
            + "    }, 3000);\n"
            + "</script>\n"
            + "</body>\n"
            + "</html>\n";
    return sb;
  }
}
